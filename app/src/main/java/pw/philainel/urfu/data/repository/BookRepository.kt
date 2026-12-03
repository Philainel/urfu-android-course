package pw.philainel.urfu.data.repository

import pw.philainel.urfu.data.model.BookModel
import pw.philainel.urfu.data.model.ExtendedBookModel

abstract class BookRepository {
	abstract suspend fun getBooks(query: String): List<BookModel>
	abstract suspend fun getBook(key: String): ExtendedBookModel?
}