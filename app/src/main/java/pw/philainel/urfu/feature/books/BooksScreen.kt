package pw.philainel.urfu.feature.books

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import org.koin.androidx.compose.koinViewModel
import pw.philainel.urfu.navigation.Routes
import pw.philainel.urfu.ui.components.BookCard

@Composable
fun BooksScreen(
	navController: NavController,
	viewModel: BooksViewModel = koinViewModel<BooksViewModel>(),
	modifier: Modifier = Modifier
) {
	val books by viewModel.books.collectAsStateWithLifecycle()
	LazyColumn(
		modifier = modifier
	) {
		items(books) { book ->
			BookCard(book) {
				navController.navigate(Routes.BookDetails.createRoute(book.key))
			}
		}
	}
}