package pw.philainel.urfu.data.remote

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class BookSearchResponse(
	val docs: List<BookSearchDto> = emptyList()
)

data class BookSearchDto(
	val key: String? = null,
	val title: String? = null,

	@SerializedName("author_name")
	val authorName: List<String>? = null,

	@SerializedName("first_publish_year")
	val publishYear: Int? = null,

	@SerializedName("cover_i")
	val coverId: Long? = null
)

data class OpenLibraryWorkDto(
	val key: String? = null,
	val title: String? = null,

	@SerializedName("first_publish_date")
	val publishDate: String? = null,

	val covers: List<Long>? = null,
	val description: JsonElement? = null,
	val subjects: List<String>? = null
)