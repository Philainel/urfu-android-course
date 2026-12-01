package pw.philainel.urfu.navigation

import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import pw.philainel.urfu.feature.book_details.BookDetailsScreen
import pw.philainel.urfu.ui.components.BottomNavBar
import pw.philainel.urfu.feature.books.BooksScreen
import pw.philainel.urfu.feature.favorite.FavoriteScreen
import pw.philainel.urfu.feature.profile.ProfileScreen


@Composable
fun Screen() {
	val navController = rememberNavController()
	Scaffold(
		modifier = Modifier.fillMaxSize(),
		bottomBar = {
			BottomNavBar(navController)
		}
	) { innerPadding ->
		NavHost(navController,
			startDestination = Routes.Books.route,
			modifier = Modifier.padding(innerPadding)
		) {
			composable(Routes.Books.route) {
				BooksScreen(navController)
			}
			composable(Routes.Favorite.route) {
				FavoriteScreen()
			}
			composable(Routes.Profile.route) {
				ProfileScreen()
			}
			composable(
				Routes.BookDetails.route,
				arguments = listOf(
					navArgument("bookKey") {
						type = NavType.StringType
					}
				)
			) { entry ->
				val bookKey = Uri.decode(entry.arguments?.getString("bookKey")!!)
				BookDetailsScreen(bookKey, navController)
			}
		}
	}
}