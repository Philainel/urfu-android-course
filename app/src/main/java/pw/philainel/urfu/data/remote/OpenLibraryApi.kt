package pw.philainel.urfu.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface OpenLibraryApi {
	@GET("search.json")
	suspend fun getBooks(
		@Query("q") query: String = "",
		@Query("page") page: Int = 1,
		@Query("limit") limit: Int = 20,
		@Query("fields") fields: String =
			"key,title,author_name,first_publish_year,cover_i"
	): BookSearchResponse

	@GET("works/{id}.json")
	suspend fun getBook(
		@Path("id") id: String
	): OpenLibraryWorkDto
}