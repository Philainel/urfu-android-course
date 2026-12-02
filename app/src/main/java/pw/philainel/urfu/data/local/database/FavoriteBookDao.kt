package pw.philainel.urfu.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface FavoriteBookDao {
	@Query("SELECT * FROM favorite_books ORDER BY title ASC")
	fun getAllFavorites(): Flow<List<FavoriteBookEntity>>

	@Query("SELECT * FROM favorite_books WHERE `key` = :key LIMIT 1")
	suspend fun getFavorite(key: String): FavoriteBookEntity?

	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun addFavorite(book: FavoriteBookEntity)

	@Query("DELETE FROM favorite_books WHERE `key` = :key")
	suspend fun removeFavorite(key: String)

	@Query("SELECT EXISTS(SELECT 1 FROM favorite_books WHERE `key` = :key)")
	fun isFavorite(key: String): Flow<Boolean>
}