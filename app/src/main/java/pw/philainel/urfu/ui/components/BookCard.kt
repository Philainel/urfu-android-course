package pw.philainel.urfu.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import org.koin.compose.koinInject
import pw.philainel.urfu.data.model.BookModel
import pw.philainel.urfu.data.model.coverUrl

@Composable
fun BookCard(
	book: BookModel,
	modifier: Modifier = Modifier,
	onClick: (String) -> Unit = { },
) {
	val imageLoader: ImageLoader = koinInject()
	ElevatedCard(modifier = modifier
		.fillMaxSize()
		.padding(0.dp, 0.dp),
		onClick = {
			onClick(book.key)
		}
	) {
		Row(
			modifier = Modifier.height(100.dp)
		) {
			AsyncImage(
				model = book.coverUrl(),
				imageLoader = imageLoader,
				contentDescription = null,
				contentScale = ContentScale.Fit,
				modifier = Modifier
					.fillMaxHeight()
					.aspectRatio(1f)
			)
			Column() {
				Text(text = book.title)
				Text(text = book.authorName.joinToString(", "))
				Text(text = book.publishYear.toString())
			}
		}
	}
}