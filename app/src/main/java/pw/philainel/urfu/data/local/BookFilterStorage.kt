package pw.philainel.urfu.data.local

import android.content.Context
import pw.philainel.urfu.data.model.BookFilters

class BookFiltersStorage(context: Context) {

	private val preferences = context.getSharedPreferences(
		PREFERENCES_NAME,
		Context.MODE_PRIVATE
	)

	fun getFilters(): BookFilters {
		return BookFilters(
			title = preferences.getString(KEY_TITLE, "") ?: "",
			author = preferences.getString(KEY_AUTHOR, "") ?: "",
			firstPublishYear = preferences
				.getInt(KEY_FIRST_PUBLISH_YEAR, 0)
				.takeIf { it != 0 }
		)
	}

	fun saveFilters(filters: BookFilters) {
		preferences.edit()
			.putString(KEY_TITLE, filters.title)
			.putString(KEY_AUTHOR, filters.author)
			.apply {
				if (filters.firstPublishYear != null) {
					putInt(KEY_FIRST_PUBLISH_YEAR, filters.firstPublishYear)
				} else {
					remove(KEY_FIRST_PUBLISH_YEAR)
				}
			}
			.apply()
	}

	companion object {
		private const val PREFERENCES_NAME = "book_filters"

		private const val KEY_TITLE = "title"
		private const val KEY_AUTHOR = "author"
		private const val KEY_FIRST_PUBLISH_YEAR = "first_publish_year"
	}
}
