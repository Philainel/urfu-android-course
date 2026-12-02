package pw.philainel.urfu.feature.book_details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pw.philainel.urfu.data.model.ExtendedBookModel
import pw.philainel.urfu.data.repository.BookRepository

class BookDetailsViewModel(private val repository: BookRepository) : ViewModel() {
	private val _book = MutableStateFlow<ExtendedBookModel?>(null)
	val book = _book.asStateFlow()

	fun loadBook(key: String) {
		viewModelScope.launch {
			try {
				_book.value = repository.getBook(key)
			}
			catch (exception: Exception) {
				Log.d("BOOKDETAILSCREEN", "Crashed", exception)
			}
			finally {
				Log.d("BOOKDETAILSCREEN", "Finished")
			}
		}
	}
}