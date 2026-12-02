package pw.philainel.urfu.data.repository

import com.google.gson.JsonElement
import pw.philainel.urfu.data.model.BookModel
import pw.philainel.urfu.data.model.ExtendedBookModel
import pw.philainel.urfu.data.remote.OpenLibraryApi

class OpenLibraryBookRepository(
	private val api: OpenLibraryApi
) : BookRepository() {
	override suspend fun getBooks(query: String): List<BookModel> {
		return api.getBooks(query = query).docs.map { dto ->
			BookModel(
				key = dto.key.orEmpty(),
				title = dto.title.orEmpty(),
				authorName = dto.authorName.orEmpty(),
				publishYear = dto.publishYear ?: 0,
				coverId = dto.coverId ?: 0L
			)
		}
	}

	override suspend fun getBook(key: String): ExtendedBookModel? {
		val workId = key.substringAfterLast('/')

		val dto = api.getBook(workId)

		return ExtendedBookModel(
			key = dto.key.orEmpty(),
			title = dto.title.orEmpty(),
			publishYear = dto.publishDate
				?.take(4)
				?.toIntOrNull() ?: 0,
			covers = dto.covers.orEmpty(),
			description = dto.description.asDescription(),
			subjects = dto.subjects.orEmpty()
		)
	}

	private fun JsonElement?.asDescription(): String {
		return when {
			this == null || isJsonNull -> ""
			isJsonPrimitive -> asString
			isJsonObject ->
				getAsJsonObject()
					.get("value")
					?.takeUnless { it.isJsonNull }
					?.asString
					.orEmpty()
			else -> ""
		}
	}
}