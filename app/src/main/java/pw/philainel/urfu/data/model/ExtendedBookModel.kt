package pw.philainel.urfu.data.model

data class ExtendedBookModel(
	val key: String,
	val title: String,
	val publishYear: Int,
	val covers: List<Long>,
	val description: String,
	val subjects: List<String>,
)
