package pw.philainel.urfu.data.repository

import pw.philainel.urfu.data.model.BookModel
import pw.philainel.urfu.data.model.ExtendedBookModel

abstract class BookRepository {
	abstract fun getBooks(): List<BookModel>
	abstract fun getBook(key: String): ExtendedBookModel?
}