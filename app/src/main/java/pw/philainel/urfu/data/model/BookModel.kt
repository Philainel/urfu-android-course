package pw.philainel.urfu.data.model

data class BookModel(
	val key: String,
	val title: String,
	val authorName: List<String>,
	val publishYear: Int,
	val coverId: Long,
)

fun BookModel.coverUrl(size: String = "M"): String =
	coverId.let { "https://covers.openlibrary.org/b/id/$it-$size.jpg" }