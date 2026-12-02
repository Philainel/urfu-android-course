package pw.philainel.urfu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import pw.philainel.urfu.navigation.Screen
import pw.philainel.urfu.ui.theme.UrfuTheme

class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			UrfuTheme {
				Screen()
			}
		}
	}
}