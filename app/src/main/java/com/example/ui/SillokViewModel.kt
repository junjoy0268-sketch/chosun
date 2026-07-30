package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BookmarkEntity
import com.example.data.local.SearchHistoryEntity
import com.example.data.local.SillokDatabase
import com.example.data.model.JoseonEra
import com.example.data.model.KingInfo
import com.example.data.model.SillokArticle
import com.example.data.repository.SillokRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface SillokUiState {
    data object Initial : SillokUiState
    data object Loading : SillokUiState
    data class Success(val articles: List<SillokArticle>) : SillokUiState
    data class Error(val message: String) : SillokUiState
}

class SillokViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SillokRepository

    init {
        val dao = SillokDatabase.getDatabase(application).sillokDao()
        repository = SillokRepository(dao)
    }

    val searchHistory: StateFlow<List<SearchHistoryEntity>> = repository.searchHistory
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiState = MutableStateFlow<SillokUiState>(SillokUiState.Initial)
    val uiState: StateFlow<SillokUiState> = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _selectedKing = MutableStateFlow<String?>(null)
    val selectedKing: StateFlow<String?> = _selectedKing.asStateFlow()

    private val _selectedEra = MutableStateFlow<JoseonEra>(JoseonEra.ALL)
    val selectedEra: StateFlow<JoseonEra> = _selectedEra.asStateFlow()

    private val _selectedYear = MutableStateFlow<Int?>(null)
    val selectedYear: StateFlow<Int?> = _selectedYear.asStateFlow()

    private val _selectedArticle = MutableStateFlow<SillokArticle?>(null)
    val selectedArticle: StateFlow<SillokArticle?> = _selectedArticle.asStateFlow()

    // Modals visibility
    val showHistorySheet = MutableStateFlow(false)
    val showKingsSheet = MutableStateFlow(false)
    val showBookmarksSheet = MutableStateFlow(false)
    val showSnsDialog = MutableStateFlow(false)

    init {
        // Initial load with default curated entries
        executeSearch("훈민정음")
    }

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery
    }

    fun executeSearch(searchQuery: String = _query.value) {
        viewModelScope.launch {
            _query.value = searchQuery
            _uiState.value = SillokUiState.Loading

            try {
                if (searchQuery.isNotBlank()) {
                    repository.addSearchHistory(searchQuery)
                }

                val results = repository.searchSillok(
                    query = searchQuery,
                    king = _selectedKing.value,
                    era = _selectedEra.value,
                    year = _selectedYear.value
                )

                _uiState.value = SillokUiState.Success(results)
            } catch (e: Exception) {
                _uiState.value = SillokUiState.Error("검색 중 오류가 발생했습니다: ${e.localizedMessage}")
            }
        }
    }

    fun selectKingFilter(kingName: String?) {
        _selectedKing.value = if (kingName == "전체" || kingName == _selectedKing.value) null else kingName
        executeSearch()
    }

    fun selectEraFilter(era: JoseonEra) {
        _selectedEra.value = era
        executeSearch()
    }

    fun selectYearFilter(year: Int?) {
        _selectedYear.value = year
        executeSearch()
    }

    fun clearAllFilters() {
        _selectedKing.value = null
        _selectedEra.value = JoseonEra.ALL
        _selectedYear.value = null
        executeSearch()
    }

    fun deleteHistoryItem(id: Int) {
        viewModelScope.launch {
            repository.deleteSearchHistory(id)
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearSearchHistory()
        }
    }

    fun togglePinHistory(id: Int, isPinned: Boolean) {
        viewModelScope.launch {
            repository.togglePinSearchHistory(id, isPinned)
        }
    }

    fun openArticleDetail(article: SillokArticle) {
        _selectedArticle.value = article
    }

    fun closeArticleDetail() {
        _selectedArticle.value = null
    }

    fun toggleBookmark(article: SillokArticle, isCurrentlyBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleBookmark(article, isCurrentlyBookmarked)
        }
    }

    fun isBookmarkedFlow(articleId: String): Flow<Boolean> {
        return repository.isArticleBookmarked(articleId)
    }
}
