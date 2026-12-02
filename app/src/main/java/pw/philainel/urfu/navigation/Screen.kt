package pw.philainel.urfu.navigation

import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.koin.androidx.compose.koinViewModel
import pw.philainel.urfu.feature.book_details.BookDetailsScreen
import pw.philainel.urfu.ui.components.BottomNavBar
import pw.philainel.urfu.feature.books.BooksScreen
import pw.philainel.urfu.feature.books.BooksViewModel
import pw.philainel.urfu.feature.favorite.FavoriteScreen
import pw.philainel.urfu.feature.favorite.FavoriteViewModel
import pw.philainel.urfu.feature.filter.FilterScreen
import pw.philainel.urfu.feature.profile.ProfileEditScreen
import pw.philainel.urfu.feature.profile.ProfileScreen
import pw.philainel.urfu.feature.profile.ProfileViewModel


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
			composable(Routes.Books.route) { entry ->
				val booksEntry = remember(entry) {
					navController.getBackStackEntry(Routes.Books.route)
				}

				val viewModel: BooksViewModel = koinViewModel(
					viewModelStoreOwner = booksEntry
				)

				BooksScreen(navController, viewModel)
			}

			composable(Routes.Filter.route) { entry ->
				val booksEntry = remember(entry) {
					navController.getBackStackEntry(Routes.Books.route)
				}

				val viewModel: BooksViewModel = koinViewModel(
					viewModelStoreOwner = booksEntry
				)

				val filters by viewModel.filters.collectAsState()

				FilterScreen(
					initialFilters = filters,
					onApply = viewModel::applyFilters,
					onBack = { navController.popBackStack() }
				)
			}

			composable(Routes.Favorite.route) {
				val viewModel: FavoriteViewModel = koinViewModel()

				FavoriteScreen(
					viewModel = viewModel,
					onBookClick = { key ->
						navController.navigate(Routes.BookDetails.createRoute(key))
					}
				)
			}

			navigation(
				route = Routes.ProfileGraph.route,
				startDestination = Routes.Profile.route
			) {
				composable(Routes.Profile.route) { entry ->
					val parentEntry = remember(entry) {
						navController.getBackStackEntry(Routes.ProfileGraph.route)
					}

					val viewModel: ProfileViewModel = koinViewModel(
						viewModelStoreOwner = parentEntry
					)

					ProfileScreen(
						viewModel = viewModel,
						onEdit = {
							navController.navigate(Routes.ProfileEdit.route)
						}
					)
				}

				composable(Routes.ProfileEdit.route) { entry ->
					val parentEntry = remember(entry) {
						navController.getBackStackEntry(Routes.ProfileGraph.route)
					}

					val viewModel: ProfileViewModel = koinViewModel(
						viewModelStoreOwner = parentEntry
					)

					ProfileEditScreen(
						viewModel = viewModel,
						onBack = {
							navController.popBackStack()
						}
					)
				}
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