package pw.philainel.urfu.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import pw.philainel.urfu.navigation.BottomNavigationItems


@Composable
fun BottomNavBar(
	navController: NavHostController,
	modifier: Modifier = Modifier
) {
	val tabs = listOf(
		BottomNavigationItems.BooksScreenItem,
		BottomNavigationItems.FavoriteScreenItem,
		BottomNavigationItems.ProfileScreenItem,
	)
	NavigationBar(
		modifier = modifier
	) {
		val navBackStackEntry by navController.currentBackStackEntryAsState()
		val currentRoute = navBackStackEntry?.destination?.route

		tabs.forEach { tab ->
			NavigationBarItem(
				label = {
					Text(text = tab.title!!)
				},
				icon = {
					Icon(imageVector = tab.icon!!, contentDescription = "")
				},
				selected = currentRoute == tab.route.route,
				onClick = {
					navController.navigate(tab.route.route) {
						popUpTo(navController.graph.findStartDestination().id) {
							saveState = true
						}
						launchSingleTop = true
						restoreState = true
					}
				}
			)
		}
	}
}