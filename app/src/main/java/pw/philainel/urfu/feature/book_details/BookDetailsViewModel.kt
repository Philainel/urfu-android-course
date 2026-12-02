package pw.philainel.urfu.feature.book_details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import pw.philainel.urfu.data.model.ExtendedBookModel
import pw.philainel.urfu.data.repository.BookRepository
import pw.philainel.urfu.data.repository.FavoriteBooksRepository

class BookDetailsViewModel(
	private val repository: BookRepository,
	private val favoriteBooksRepository: FavoriteBooksRepository
) : ViewModel() {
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

	fun isFavorite(key: String): Flow<Boolean> =
		favoriteBooksRepository.isFavorite(key)

	fun toggleFavorite(book: ExtendedBookModel) {
		viewModelScope.launch {
			if (favoriteBooksRepository.isFavorite(book.key).first()) {
				favoriteBooksRepository.removeFavorite(book.key)
			} else {
				favoriteBooksRepository.addFavorite(book)
			}
		}
	}
}