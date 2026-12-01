package pw.philainel.urfu.feature.books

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
	init {
		viewModelScope.launch {
			_books.value = repository.getBooks()
		}
	}
}