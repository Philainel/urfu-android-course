package pw.philainel.urfu.di

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import pw.philainel.urfu.data.repository.BookRepository
import pw.philainel.urfu.data.repository.MockBookRepository
import pw.philainel.urfu.feature.book_details.BookDetailsViewModel
import pw.philainel.urfu.feature.books.BooksViewModel

val appModule = module {
	single<BookRepository> {
		MockBookRepository()
	}

	viewModel {
		BooksViewModel(get())
	}

	viewModel {
		BookDetailsViewModel(get())
	}
}