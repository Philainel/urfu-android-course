package pw.philainel.urfu.data.model

fun BookFilters.toSearchQuery(searchQuery: String = ""): String {
	val clauses = buildList {
		searchQuery.trim()
			.takeIf { it.isNotEmpty() }
			?.let { add("($it)") }

		title.trim()
			.takeIf { it.isNotEmpty() }
			?.let { add("title:${it.toLucenePhrase()}") }

		author.trim()
			.takeIf { it.isNotEmpty() }
			?.let { add("author:${it.toLucenePhrase()}") }

		firstPublishYear
			?.let { add("first_publish_year:$it") }
	}

	return clauses.joinToString(" AND ").ifEmpty { "*" }
}

private fun String.toLucenePhrase(): String {
	val escaped = replace("\\", "\\\\")
		.replace("\"", "\\\"")

	return "\"$escaped\""
}