package pw.philainel.urfu.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "favorite_books")
data class FavoriteBookEntity(
	@PrimaryKey
	val key: String,
	val title: String,
	val publishYear: Int,
	val covers: List<Long>,
	val description: String,
	val subjects: List<String>
)