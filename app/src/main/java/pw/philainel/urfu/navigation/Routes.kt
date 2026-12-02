package pw.philainel.urfu.navigation

import android.net.Uri

sealed class Routes(val route: String) {
	object Books : Routes("books")
	object Favorite : Routes("favorite")	object ProfileGraph : Routes("profile_graph")
	object Profile : Routes("profile")
	object ProfileEdit : Routes("profile/edit")
	object Filter : Routes("filter")
	object BookDetails : Routes("book/{bookKey}") {
		fun createRoute(bookKey: String) = "book/${Uri.encode(bookKey)}"
	}
}