package pw.philainel.urfu.data.model

data class ExtendedBookModel(
	val key: String,
	val title: String,
	val publishYear: Int,
	val covers: List<Long>,
	val description: String,
	val subjects: List<String>,
)

fun ExtendedBookModel.coverUrl(size: String = "L"): String? =
	covers.firstOrNull()?.let {
		"https://covers.openlibrary.org/b/id/$it-$size.jpg"
	}