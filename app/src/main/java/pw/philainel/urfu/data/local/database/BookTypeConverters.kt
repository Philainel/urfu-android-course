package pw.philainel.urfu.data.local.database

import androidx.room.TypeConverter
import org.json.JSONArray

class BookTypeConverters {
	@TypeConverter
	fun fromStringList(value: List<String>): String =
		JSONArray(value).toString()

	@TypeConverter
	fun toStringList(value: String): List<String> {
		val array = JSONArray(value)
		return List(array.length()) { index ->
			array.getString(index)
		}
	}

	@TypeConverter
	fun fromLongList(value: List<Long>): String =
		JSONArray(value).toString()

	@TypeConverter
	fun toLongList(value: String): List<Long> {
		val array = JSONArray(value)
		return List(array.length()) { index ->
			array.getLong(index)
		}
	}
}