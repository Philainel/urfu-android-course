package pw.philainel.profile.data.repository

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import pw.philainel.profile.data.model.ProfileModel

class ProfileRepository(context: Context) {
	private val preferences = context.getSharedPreferences(
		"profile",
		Context.MODE_PRIVATE
	)

	suspend fun getProfile(): ProfileModel = withContext(Dispatchers.IO) {
		ProfileModel(
			fullName = preferences.getString("fullName", "") ?: "",
			avatarUri = preferences.getString("avatarUri", null),
			resumeUrl = preferences.getString("resumeUrl", "") ?: "",
			favoriteClassTime = preferences
				.getInt("favoriteClassTime", -1)
				.takeIf { it >= 0 }
		)
	}

	suspend fun saveProfile(profile: ProfileModel) =
		withContext(Dispatchers.IO) {
			preferences.edit()
				.putString("fullName", profile.fullName)
				.putString("avatarUri", profile.avatarUri)
				.putString("resumeUrl", profile.resumeUrl)
				.putInt("favoriteClassTime", profile.favoriteClassTime ?: -1)
				.apply()
		}
}