package pw.philainel.urfu.data.model

data class ProfileModel(
	val fullName: String,
	val avatarUri: String?,
	val resumeUrl: String?,
	val favoriteClassTime: Int? = null
)