package pw.philainel.urfu.di

import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import pw.philainel.urfu.data.local.BookFiltersStorage
import pw.philainel.urfu.data.local.FilterBadgeCache
import pw.philainel.urfu.data.local.database.AppDatabase
import pw.philainel.urfu.data.repository.FavoriteBooksRepository

val databaseModule = module {
	single {
		Room.databaseBuilder(
			androidContext(),
			AppDatabase::class.java,
			"books.db"
		).build()
	}

	single {
		get<AppDatabase>().favoriteBookDao()
	}

	single {
		FavoriteBooksRepository(get())
	}

	single {
		BookFiltersStorage(androidContext())
	}

	single {
		FilterBadgeCache()
	}
}