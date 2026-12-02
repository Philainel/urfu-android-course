package pw.philainel.urfu.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavigationItems(
	val route: Routes,
	val title: String? = null,
	val icon: ImageVector? = null
) {
	object BooksScreenItem : BottomNavigationItems(
		route = Routes.Books,
		title = "Книги",
		icon = Icons.Filled.Book
	)
	object FavoriteScreenItem : BottomNavigationItems(
		route = Routes.Favorite,
		title = "Избранное",
		icon = Icons.Filled.Star
	)
	object ProfileScreenItem : BottomNavigationItems(
		route = Routes.ProfileGraph,
		title = "Профиль",
		icon = Icons.Filled.Person
	)
}