package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.SillokArticle
import com.example.ui.components.ArticleCard
import com.example.ui.components.ArticleDetailSheet
import com.example.ui.components.BookmarksSheet
import com.example.ui.components.FilterSection
import com.example.ui.components.KingsCatalogSheet
import com.example.ui.components.SearchBarSection
import com.example.ui.components.SearchHistorySheet
import com.example.ui.components.SillokTopBar
import com.example.ui.components.SnsShareDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SillokHomeScreen(
    viewModel: SillokViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val query by viewModel.query.collectAsState()
    val selectedKing by viewModel.selectedKing.collectAsState()
    val selectedEra by viewModel.selectedEra.collectAsState()
    val selectedYear by viewModel.selectedYear.collectAsState()
    val searchHistory by viewModel.searchHistory.collectAsState()
    val bookmarks by viewModel.bookmarks.collectAsState()
    val selectedArticle by viewModel.selectedArticle.collectAsState()

    // Sheet states
    val isHistorySheetOpen by viewModel.showHistorySheet.collectAsState()
    val isKingsSheetOpen by viewModel.showKingsSheet.collectAsState()
    val isBookmarksSheetOpen by viewModel.showBookmarksSheet.collectAsState()
    val isSnsDialogOpen by viewModel.showSnsDialog.collectAsState()

    var articleForSnsShare by remember { mutableStateOf<SillokArticle?>(null) }

    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            SillokTopBar(
                onOpenHistory = { viewModel.showHistorySheet.value = true },
                onOpenKingsCatalog = { viewModel.showKingsSheet.value = true },
                onOpenBookmarks = { viewModel.showBookmarksSheet.value = true }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Search Bar Component
            SearchBarSection(
                query = query,
                onQueryChange = viewModel::onQueryChanged,
                onSearchExecute = { q -> viewModel.executeSearch(q) },
                recentQueries = searchHistory.map { it.query }
            )

            // Filter Bar Component
            FilterSection(
                selectedEra = selectedEra,
                onSelectEra = viewModel::selectEraFilter,
                selectedKing = selectedKing,
                onSelectKing = viewModel::selectKingFilter,
                selectedYear = selectedYear,
                onSelectYear = viewModel::selectYearFilter,
                onClearFilters = viewModel::clearAllFilters
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Main Results Body
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                when (val state = uiState) {
                    is SillokUiState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "조선왕조실록 사료를 탐색 중입니다...",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    is SillokUiState.Error -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.error
                                ),
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    is SillokUiState.Success -> {
                        if (state.articles.isNotEmpty()) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(bottom = 24.dp)
                            ) {
                                items(state.articles, key = { it.articleId }) { article ->
                                    ArticleCard(
                                        article = article,
                                        onClick = { viewModel.openArticleDetail(article) },
                                        onShare = {
                                            articleForSnsShare = article
                                            viewModel.showSnsDialog.value = true
                                        },
                                        onToggleBookmark = { isBookmarked ->
                                            viewModel.toggleBookmark(article, isBookmarked)
                                        },
                                        isBookmarkedFlow = viewModel.isBookmarkedFlow(article.articleId)
                                    )
                                }
                            }
                        } else {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "🔍 검색 결과가 없습니다.",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "검색어나 왕/시대별 필터 조건을 변경하여 다시 찾아보세요.",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                }
                            }
                        }
                    }

                    is SillokUiState.Initial -> {
                        Box(modifier = Modifier.fillMaxSize())
                    }
                }
            }
        }
    }

    // Article Detail BottomSheet
    selectedArticle?.let { article ->
        ArticleDetailSheet(
            article = article,
            sheetState = bottomSheetState,
            onDismiss = viewModel::closeArticleDetail,
            onToggleBookmark = { isBookmarked ->
                viewModel.toggleBookmark(article, isBookmarked)
            },
            isBookmarkedFlow = viewModel.isBookmarkedFlow(article.articleId),
            onOpenSnsShareDialog = {
                articleForSnsShare = article
                viewModel.showSnsDialog.value = true
            }
        )
    }

    // Search History Sheet
    if (isHistorySheetOpen) {
        SearchHistorySheet(
            historyList = searchHistory,
            sheetState = rememberModalBottomSheetState(),
            onDismiss = { viewModel.showHistorySheet.value = false },
            onSelectQuery = { q ->
                viewModel.executeSearch(q)
                viewModel.showHistorySheet.value = false
            },
            onDeleteHistory = viewModel::deleteHistoryItem,
            onTogglePin = viewModel::togglePinHistory,
            onClearAllHistory = viewModel::clearAllHistory
        )
    }

    // Kings Catalog Sheet
    if (isKingsSheetOpen) {
        KingsCatalogSheet(
            sheetState = rememberModalBottomSheetState(),
            onDismiss = { viewModel.showKingsSheet.value = false },
            onSelectKing = { kingName ->
                viewModel.selectKingFilter(kingName)
                viewModel.showKingsSheet.value = false
            }
        )
    }

    // Bookmarks Sheet
    if (isBookmarksSheetOpen) {
        BookmarksSheet(
            bookmarks = bookmarks,
            sheetState = rememberModalBottomSheetState(),
            onDismiss = { viewModel.showBookmarksSheet.value = false },
            onSelectArticle = viewModel::openArticleDetail,
            onShare = { article ->
                articleForSnsShare = article
                viewModel.showSnsDialog.value = true
            },
            onToggleBookmark = { article, isBookmarked ->
                viewModel.toggleBookmark(article, isBookmarked)
            }
        )
    }

    // SNS Share Dialog
    if (isSnsDialogOpen && articleForSnsShare != null) {
        SnsShareDialog(
            article = articleForSnsShare!!,
            onDismiss = {
                viewModel.showSnsDialog.value = false
                articleForSnsShare = null
            }
        )
    }
}
