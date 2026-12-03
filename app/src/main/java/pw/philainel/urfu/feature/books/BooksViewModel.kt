package pw.philainel.urfu.feature.books

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pw.philainel.urfu.data.local.BookFiltersStorage
import pw.philainel.urfu.data.local.FilterBadgeCache
import pw.philainel.urfu.data.model.BookFilters
import pw.philainel.urfu.data.model.BookModel
import pw.philainel.urfu.data.model.toSearchQuery
import pw.philainel.urfu.data.repository.BookRepository
import kotlin.coroutines.cancellation.CancellationException

class BooksViewModel(
	private val repository: BookRepository,
	private val filtersStorage: BookFiltersStorage,
	private val filterBadgeCache: FilterBadgeCache
) : ViewModel() {
	private val _books = MutableStateFlow<List<BookModel>>(emptyList())
	val books = _books.asStateFlow()

	private val _query = MutableStateFlow("tolkien")
	val query = _query.asStateFlow()

	private val _filters = MutableStateFlow(BookFilters())
	val filters = _filters.asStateFlow()

	val shouldShowFilterBadge = filterBadgeCache.shouldShowBadge

	init {
		_filters.value = filtersStorage.getFilters()
		filterBadgeCache.update(_filters.value)
		loadRepos()
	}

	fun updateQuery(query: String) {
		_query.value = query
	}

	fun applyFilters(filters: BookFilters) {
		_filters.value = filters
		filtersStorage.saveFilters(filters)
		filterBadgeCache.update(filters)
		loadRepos()
	}

	fun loadRepos() {
		val searchQuery = _filters.value.toSearchQuery(_query.value)

		viewModelScope.launch {
			try {
				_books.value = repository.getBooks(searchQuery)
			} catch (exception: CancellationException) {
				throw exception
			} catch (exception: Exception) {
				Log.d("BOOKSCREEN", "Crashed", exception)
			} finally {
				Log.d("BOOKSCREEN", "Finished: got ${_books.value.size}")
			}
		}
	}
}