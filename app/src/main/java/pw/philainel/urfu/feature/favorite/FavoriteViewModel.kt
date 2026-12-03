package pw.philainel.urfu.feature.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import pw.philainel.urfu.data.repository.FavoriteBooksRepository

class FavoriteViewModel(
	repository: FavoriteBooksRepository
) : ViewModel() {
	val books = repository.getAllFavorites()
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5_000),
			initialValue = emptyList()
		)
}