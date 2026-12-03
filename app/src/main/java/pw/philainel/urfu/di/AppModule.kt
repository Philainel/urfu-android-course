package pw.philainel.urfu.di

import coil3.ImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import pw.philainel.urfu.BuildConfig
import pw.philainel.profile.data.local.storage.ProfileFileStorage
import pw.philainel.profile.notification.ClassReminderScheduler
import pw.philainel.urfu.data.remote.OpenLibraryApi
import pw.philainel.urfu.data.repository.BookRepository
import pw.philainel.urfu.data.repository.FavoriteBooksRepository
import pw.philainel.urfu.data.repository.OpenLibraryBookRepository
import pw.philainel.profile.data.repository.ProfileRepository
import pw.philainel.urfu.feature.book_details.BookDetailsViewModel
import pw.philainel.urfu.feature.books.BooksViewModel
import pw.philainel.urfu.feature.favorite.FavoriteViewModel
import pw.philainel.profile.ProfileViewModel
import pw.philainel.urfu.MainActivity
import pw.philainel.urfu.network.RateLimitInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {
	single {
		OkHttpClient.Builder()
			.connectTimeout(15, TimeUnit.SECONDS)
			.readTimeout(30, TimeUnit.SECONDS)
			.writeTimeout(30, TimeUnit.SECONDS)
			.addInterceptor(RateLimitInterceptor(3))
			.addNetworkInterceptor { chain ->
				chain.proceed(
					chain.request()
						.newBuilder()
						.header("User-Agent", BuildConfig.urfuuseragent)
						.build()
				)
			}
			.build()
	}

	single<ImageLoader> {
		ImageLoader.Builder(androidContext())
			.components {
				add(
					OkHttpNetworkFetcherFactory(
						callFactory = get<OkHttpClient>()
					)
				)
			}
			.build()
	}

	single {
		Retrofit.Builder()
			.baseUrl("https://openlibrary.org/")
			.client(get())
			.addConverterFactory(GsonConverterFactory.create())
			.build()
			.create(OpenLibraryApi::class.java)
	}

	single<BookRepository> {
		OpenLibraryBookRepository(get())
	}

	single<FavoriteBooksRepository> {
		FavoriteBooksRepository(get())
	}

	viewModel {
		BooksViewModel(
			get(),
			get(),
			get()
		)
	}

	viewModel {
		BookDetailsViewModel(
			get(),
			get<FavoriteBooksRepository>())
	}

	viewModel {
		FavoriteViewModel(get<FavoriteBooksRepository>())
	}

	single {
		ProfileRepository(androidContext())
	}

	single {
		ProfileFileStorage(
			androidContext(),
			get<OkHttpClient>()
		)
	}

	viewModel {
		ProfileViewModel(
			get(),
			get(),
			get()
		)
	}
	single {
		ClassReminderScheduler(androidContext(), MainActivity::class.java)
	}
}