package pw.philainel.urfu.data.model

data class BookModel(
	val key: String,
	val title: String,
	val authorName: List<String>,
	val publishYear: Int,
	val coverId: Long,
)
