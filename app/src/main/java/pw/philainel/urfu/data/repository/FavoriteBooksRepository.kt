package pw.philainel.urfu.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import pw.philainel.urfu.data.local.database.FavoriteBookDao
import pw.philainel.urfu.data.local.database.toEntity
import pw.philainel.urfu.data.local.database.toExtendedBookModel
import pw.philainel.urfu.data.model.ExtendedBookModel

class FavoriteBooksRepository(
	private val dao: FavoriteBookDao
) {

	fun getAllFavorites(): Flow<List<ExtendedBookModel>> =
		dao.getAllFavorites().map { books ->
			books.map { it.toExtendedBookModel() }
		}

	suspend fun addFavorite(book: ExtendedBookModel) {
		dao.addFavorite(book.toEntity())
	}

	suspend fun removeFavorite(key: String) {
		dao.removeFavorite(key)
	}

	fun isFavorite(key: String): Flow<Boolean> =
		dao.isFavorite(key)
}