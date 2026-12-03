package pw.philainel.urfu.data.model

data class BookFilters(
	val title: String = "",
	val author: String = "",
	val firstPublishYear: Int? = null,
) {
	val isDefault: Boolean
		get() = title.isBlank() &&
				author.isBlank() &&
				firstPublishYear == null
}