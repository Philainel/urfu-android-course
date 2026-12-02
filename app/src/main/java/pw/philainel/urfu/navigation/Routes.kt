package pw.philainel.urfu.navigation

import android.net.Uri

sealed class Routes(val route: String) {
	object Books : Routes("books")
	object Favorite : Routes("favorite")
	object Profile : Routes("profile")
	object Filter : Routes("filter")
	object BookDetails : Routes("book/{bookKey}") {
		fun createRoute(bookKey: String) = "book/${Uri.encode(bookKey)}"
	}
}