package pw.philainel.urfu

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import pw.philainel.urfu.di.appModule
import pw.philainel.urfu.di.databaseModule

class App : Application() {

	override fun onCreate() {
		super.onCreate()

		startKoin {
			androidContext(this@App)
			modules(appModule, databaseModule)
		}
	}
}