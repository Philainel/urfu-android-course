package pw.philainel.urfu.feature.book_details

import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester.Companion.createRefs
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import coil3.ImageLoader
import coil3.compose.AsyncImage
import org.koin.compose.koinInject
import pw.philainel.urfu.data.model.coverUrl

@Composable
fun BookDetailsScreen(
	bookKey: String,
	navController: NavController,
	viewModel: BookDetailsViewModel = koinViewModel<BookDetailsViewModel>(),
	modifier: Modifier = Modifier
) {
	val book by viewModel.book.collectAsStateWithLifecycle()
	val isFavorite by viewModel.isFavorite(book?.key ?: "")
		.collectAsStateWithLifecycle(initialValue = false)
	val imageLoader: ImageLoader = koinInject()
	LaunchedEffect(bookKey) {
		viewModel.loadBook(bookKey)
	}
	if (book == null) {
		Text(text = "Книга не найдена")
		return
	}
	ConstraintLayout(
		modifier = Modifier
			.fillMaxSize()
			.verticalScroll(rememberScrollState())
			.padding(16.dp)
	) {
		val (toolbar, cover, title, year, favorite,
			subjects, descriptionTitle, description) = createRefs()

		IconButton(
			onClick = { navController.popBackStack() },
			modifier = Modifier.constrainAs(toolbar) {
				top.linkTo(parent.top)
				start.linkTo(parent.start)
			}
		) {
			Icon(
				imageVector = Icons.AutoMirrored.Filled.ArrowBack,
				contentDescription = "Back"
			)
		}

		AsyncImage(
			model = book?.coverUrl() ?: "",
			imageLoader = imageLoader,
			contentDescription = "Book cover",
			contentScale = ContentScale.Fit,
			modifier = Modifier
				.size(width = 130.dp, height = 190.dp)
				.constrainAs(cover) {
					top.linkTo(toolbar.bottom, margin = 16.dp)
					start.linkTo(parent.start)
				}
		)

		Text(
			text = book!!.title,
			style = MaterialTheme.typography.headlineSmall,
			fontWeight = FontWeight.Bold,
			modifier = Modifier.constrainAs(title) {
				top.linkTo(cover.top)
				start.linkTo(cover.end, margin = 16.dp)
				end.linkTo(parent.end)
				width = Dimension.fillToConstraints
			}
		)
		IconButton(
			onClick = {
				viewModel.toggleFavorite(book!!)
			},
			modifier = Modifier.constrainAs(favorite) {
				top.linkTo(title.bottom)
				start.linkTo(title.start)
			}
		) {
			Icon(
				imageVector = if (isFavorite) {
					Icons.Default.Favorite
				} else {
					Icons.Default.FavoriteBorder
				},
				contentDescription = if (isFavorite) {
					"Remove from favorites"
				} else {
					"Add to favorites"
				}
			)
		}
		Text(
			text = "Published in ${book!!.publishYear}",
			style = MaterialTheme.typography.bodyMedium,
			color = MaterialTheme.colorScheme.onSurfaceVariant,
			modifier = Modifier.constrainAs(year) {
				bottom.linkTo(cover.bottom)
				start.linkTo(title.start)
				end.linkTo(title.end)
				width = Dimension.fillToConstraints
			}
		)

		FlowRow(
			modifier = Modifier.constrainAs(subjects) {
				top.linkTo(cover.bottom, margin = 24.dp)
				start.linkTo(parent.start)
				end.linkTo(parent.end)
				width = Dimension.fillToConstraints
			},
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			book!!.subjects.take(15).forEach { subject ->
				SuggestionChip(
					onClick = {},
					label = { Text(subject) }
				)
			}
		}

		Text(
			text = "Description",
			style = MaterialTheme.typography.titleLarge,
			modifier = Modifier.constrainAs(descriptionTitle) {
				top.linkTo(subjects.bottom, margin = 24.dp)
				start.linkTo(parent.start)
			}
		)

		Text(
			text = book!!.description,
			style = MaterialTheme.typography.bodyLarge,
			lineHeight = 24.sp,
			modifier = Modifier.constrainAs(description) {
				top.linkTo(descriptionTitle.bottom, margin = 8.dp)
				start.linkTo(parent.start)
				end.linkTo(parent.end)
				width = Dimension.fillToConstraints
			}
		)
	}
}