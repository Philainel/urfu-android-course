package pw.philainel.urfu.feature.books

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import pw.philainel.urfu.navigation.Routes
import pw.philainel.urfu.ui.components.BookCard

@Composable
fun BooksScreen(
	navController: NavController,
	viewModel: BooksViewModel,
	modifier: Modifier = Modifier
) {
	val books by viewModel.books.collectAsStateWithLifecycle()
	val query by viewModel.query.collectAsStateWithLifecycle()
	val shouldShowFilterBadge by viewModel.shouldShowFilterBadge.collectAsState()
	Column(modifier = modifier) {
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.padding(16.dp),
			verticalAlignment = Alignment.CenterVertically,
			horizontalArrangement = Arrangement.spacedBy(8.dp)
		) {
			OutlinedTextField(
				value = query,
				onValueChange = { viewModel.updateQuery(it) },
				label = { Text(text = "Поиск...") },
				singleLine = true,
				modifier = Modifier.weight(1f)
			)
			BadgedBox(
				badge = {
					if (shouldShowFilterBadge) {
						Badge()
					}
				}
			) {
				IconButton(
					onClick = {
						navController.navigate(Routes.Filter.route)
					}
				) {
					Icon(
						imageVector = Icons.Filled.FilterList,
						contentDescription = "Filters"
					)
				}
			}
			Button(
				onClick = { viewModel.loadRepos() }
			) {
				Text(text = "Найти")
			}
		}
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
}