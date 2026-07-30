package com.example.data.repository

import com.example.data.local.BookmarkEntity
import com.example.data.local.SearchHistoryEntity
import com.example.data.local.SillokDao
import com.example.data.model.CuratedDatabase
import com.example.data.model.JoseonEra
import com.example.data.model.KingCatalog
import com.example.data.model.SillokArticle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit
import java.util.regex.Pattern

class SillokRepository(private val dao: SillokDao) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .build()

    val searchHistory: Flow<List<SearchHistoryEntity>> = dao.getAllSearchHistory()
    val bookmarks: Flow<List<BookmarkEntity>> = dao.getAllBookmarks()

    suspend fun addSearchHistory(query: String) {
        if (query.isBlank()) return
        withContext(Dispatchers.IO) {
            dao.insertSearchHistory(SearchHistoryEntity(query = query.trim()))
        }
    }

    suspend fun deleteSearchHistory(id: Int) {
        withContext(Dispatchers.IO) {
            dao.deleteSearchHistoryById(id)
        }
    }

    suspend fun clearSearchHistory() {
        withContext(Dispatchers.IO) {
            dao.clearAllSearchHistory()
        }
    }

    suspend fun togglePinSearchHistory(id: Int, isPinned: Boolean) {
        withContext(Dispatchers.IO) {
            dao.updatePinnedState(id, isPinned)
        }
    }

    fun isArticleBookmarked(articleId: String): Flow<Boolean> {
        return dao.isArticleBookmarked(articleId)
    }

    suspend fun toggleBookmark(article: SillokArticle, isCurrentlyBookmarked: Boolean) {
        withContext(Dispatchers.IO) {
            if (isCurrentlyBookmarked) {
                dao.deleteBookmarkById(article.articleId)
            } else {
                val entity = BookmarkEntity(
                    articleId = article.articleId,
                    title = article.title,
                    king = article.king,
                    gregorianYear = article.gregorianYear,
                    excerpt = article.excerpt,
                    fullKoreanContent = article.koreanContent,
                    fullHanjaContent = article.hanjaContent,
                    url = article.url,
                    dateDescription = article.dateDescription
                )
                dao.insertBookmark(entity)
            }
        }
    }

    suspend fun searchSillok(
        query: String,
        king: String? = null,
        era: JoseonEra = JoseonEra.ALL,
        year: Int? = null,
        searchType: String = "k" // "k" for Korean, "w" for Hanja Original
    ): List<SillokArticle> = withContext(Dispatchers.IO) {
        // First get curated offline database matches
        val localMatches = CuratedDatabase.search(query, king, era, year)

        // Try live web search to sillok.history.go.kr
        val remoteMatches = tryFetchRemoteSillok(query, king, era, year, searchType)

        // Combine results avoiding duplicate articleIds
        val combined = (localMatches + remoteMatches).distinctBy { it.articleId }

        // Filter by king, era, year if provided
        combined.filter { article ->
            val matchKing = king.isNullOrBlank() || king == "전체" || article.king == king
            val matchEra = when (era) {
                JoseonEra.ALL -> true
                JoseonEra.EARLY -> article.gregorianYear in 1392..1506
                JoseonEra.MIDDLE -> article.gregorianYear in 1506..1724
                JoseonEra.LATE -> article.gregorianYear in 1724..1910
            }
            val matchYear = year == null || article.gregorianYear == year
            matchKing && matchEra && matchYear
        }
    }

    private fun tryFetchRemoteSillok(
        query: String,
        king: String?,
        era: JoseonEra,
        year: Int?,
        searchType: String
    ): List<SillokArticle> {
        if (query.isBlank()) return emptyList()

        return try {
            val formBody = FormBody.Builder()
                .add("ksr_w", query)
                .add("ksr_k", king ?: "")
                .add("ksr_t", searchType)
                .build()

            val request = Request.Builder()
                .url("https://sillok.history.go.kr/search/searchResultList.do")
                .post(formBody)
                .addHeader("User-Agent", "Mozilla/5.0 (Android; JoseonSillokSearchApp)")
                .build()

            val response = client.newCall(request).execute()
            val html = response.body?.string() ?: return emptyList()

            parseSillokHtmlResults(html, query)
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun parseSillokHtmlResults(html: String, query: String): List<SillokArticle> {
        val results = mutableListOf<SillokArticle>()

        // Pattern for article ID & titles from sillok.history.go.kr HTML response
        // e.g. href="/id/kda_12512030_002"
        val linkPattern = Pattern.compile("href=[\"']/id/([a-zA-Z0-9_]+)[\"'][^>]*>(.*?)</a>", Pattern.DOTALL)
        val matcher = linkPattern.matcher(html)

        while (matcher.find()) {
            val articleId = matcher.group(1) ?: continue
            var titleText = matcher.group(2) ?: ""
            titleText = titleText.replace(Regex("<[^>]*>"), "").trim()

            if (titleText.length < 5 || articleId.length < 5) continue

            // Infer king name from title, e.g., "세종실록 102권..."
            val kingName = KingCatalog.kings.find { titleText.contains(it.name) }?.name ?: "조선국왕"

            // Infer year if possible or estimate from king's reign
            val estimatedYear = KingCatalog.findKingByName(kingName)?.startYear ?: 1443

            results.add(
                SillokArticle(
                    articleId = articleId,
                    url = "https://sillok.history.go.kr/id/$articleId",
                    title = titleText,
                    king = kingName,
                    gregorianYear = estimatedYear,
                    excerpt = "실록 검색 키워드 '$query'와(과) 연관된 조선왕조실록 사료 기사입니다. 상세를 눌러 원문 및 국역을 확인하세요.",
                    koreanContent = "『$titleText』\n\n국역 전문 및 한문 원문은 조선왕조실록 공식 서고(sillok.history.go.kr/id/$articleId)에서 연동하여 조회할 수 있습니다.",
                    hanjaContent = "朝鮮王朝實錄 記事 [$articleId]"
                )
            )
        }

        return results.take(15)
    }

    suspend fun fetchArticleDetail(articleId: String): SillokArticle? = withContext(Dispatchers.IO) {
        // Check if in CuratedDatabase
        val local = CuratedDatabase.articles.find { it.articleId == articleId }
        if (local != null) return@withContext local

        // Otherwise fetch live from web
        try {
            val url = "https://sillok.history.go.kr/id/$articleId"
            val request = Request.Builder()
                .url(url)
                .addHeader("User-Agent", "Mozilla/5.0 (Android; JoseonSillokSearchApp)")
                .build()

            val response = client.newCall(request).execute()
            val html = response.body?.string() ?: return@withContext null

            // Extract text from paragraph tags or main wrapper
            val cleanText = html.replace(Regex("<script[\\s\\S]*?</script>"), "")
                .replace(Regex("<style[\\s\\S]*?</style>"), "")
                .replace(Regex("<[^>]*>"), " ")
                .replace(Regex("\\s+"), " ")

            val titleMatch = Pattern.compile("실록\\s+[0-9]+권[^\\n]*").matcher(cleanText)
            val title = if (titleMatch.find()) titleMatch.group() else "조선왕조실록 기사 ($articleId)"

            val kingName = KingCatalog.kings.find { title.contains(it.name) }?.name ?: "조선국왕"
            val year = KingCatalog.findKingByName(kingName)?.startYear ?: 1443

            SillokArticle(
                articleId = articleId,
                url = url,
                title = title,
                king = kingName,
                gregorianYear = year,
                excerpt = cleanText.take(150) + "...",
                koreanContent = cleanText.take(1500),
                hanjaContent = "朝鮮王朝實錄 記事 ($articleId)"
            )
        } catch (e: Exception) {
            null
        }
    }
}
