package pw.philainel.urfu.feature.books

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pw.philainel.urfu.data.model.BookModel
import pw.philainel.urfu.data.repository.BookRepository

class BooksViewModel(private val repository: BookRepository) : ViewModel() {
	private val _books = MutableStateFlow<List<BookModel>>(emptyList())
	val books = _books.asStateFlow()

	private val _query = MutableStateFlow("tolkien")
	val query = _query.asStateFlow()
	init {
		loadRepos()
	}

	fun updateQuery(query: String) {
		_query.value = query
	}

	fun loadRepos() {
		val searchQuery = _query.value.trim()
		if (searchQuery.isEmpty()) return
		viewModelScope.launch {
			try {
				_books.value = repository.getBooks(searchQuery)
			}
			catch (exception: Exception) {
				Log.d("BOOKSCREEN", "Crashed", exception)
			}
			finally {
				Log.d("BOOKSCREEN", "Finished: got ${_books.value.size}")
			}
		}
	}
}