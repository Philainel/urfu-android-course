package pw.philainel.urfu.feature.favorite

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pw.philainel.urfu.ui.components.BookCard
import pw.philainel.urfu.ui.components.FavoriteBookCard

@Composable
fun FavoriteScreen(
	viewModel: FavoriteViewModel,
	onBookClick: (String) -> Unit,
	modifier: Modifier = Modifier
) {
	val books by viewModel.books.collectAsStateWithLifecycle()

	LazyColumn(modifier = modifier) {
		items(
			items = books,
			key = { it.key }
		) { book ->
			FavoriteBookCard(book) {
				onBookClick(book.key)
			}
		}
	}
}