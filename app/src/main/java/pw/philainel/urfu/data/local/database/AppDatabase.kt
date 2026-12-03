package pw.philainel.urfu.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
	entities = [FavoriteBookEntity::class],
	version = 1,
	exportSchema = true
)
@TypeConverters(BookTypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
	abstract fun favoriteBookDao(): FavoriteBookDao
}