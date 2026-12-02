package pw.philainel.urfu.feature.profile

import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pw.philainel.urfu.data.local.storage.ProfileFileStorage
import pw.philainel.urfu.data.model.ProfileModel
import pw.philainel.urfu.data.notification.ClassReminderScheduler
import pw.philainel.urfu.data.repository.ProfileRepository

data class ProfileUiState(
	val profile: ProfileModel? = null,
	val loading: Boolean = false,
	val error: String? = null
)

class ProfileViewModel(
	private val repository: ProfileRepository,
	private val fileStorage: ProfileFileStorage,
	private val reminderScheduler: ClassReminderScheduler
) : ViewModel() {

	private val _uiState = MutableStateFlow(ProfileUiState(loading = true))
	val uiState = _uiState.asStateFlow()

	init {
		viewModelScope.launch {
			try {
				_uiState.value = ProfileUiState(
					profile = repository.getProfile()
				)
			} catch (e: Exception) {
				_uiState.value = ProfileUiState(
					error = e.message ?: "Failed to load profile"
				)
			}
		}
	}

	fun saveProfile(profile: ProfileModel, onSaved: () -> Unit = {}) {
		viewModelScope.launch {
			try {
				repository.saveProfile(profile)

				reminderScheduler.cancel()

				if (profile.favoriteClassTime != null) {
					reminderScheduler.requestExactAlarmPermission()

					reminderScheduler.schedule(
						fullName = profile.fullName,
						time = profile.favoriteClassTime
					)
				}

				_uiState.value = _uiState.value.copy(
					profile = profile,
					error = null
				)

				onSaved()
			} catch (e: Exception) {
				_uiState.value = _uiState.value.copy(
					error = e.message ?: "Failed to save profile"
				)
			}
		}
	}

	fun updateAvatar(uri: Uri) {
		viewModelScope.launch {
			try {
				val savedUri = fileStorage.saveAvatar(uri)

				val updated = _uiState.value.profile!!.copy(
					avatarUri = savedUri.toString()
				)

				repository.saveProfile(updated)

				_uiState.value = _uiState.value.copy(
					profile = updated,
					error = null
				)
			} catch (e: Exception) {
				_uiState.value = _uiState.value.copy(
					error = e.message ?: "Failed to save avatar"
				)
			}
		}
	}

	fun createCameraUri(): Uri = fileStorage.createCameraUri()

	fun downloadResume() {
		val url = _uiState.value.profile!!.resumeUrl

		if (url!!.isBlank()) {
			_uiState.value = _uiState.value.copy(
				error = "Resume URL is empty"
			)
			return
		}

		viewModelScope.launch {
			_uiState.value = _uiState.value.copy(
				loading = true,
				error = null
			)

			try {
				fileStorage.downloadResume(url)
				_uiState.value = _uiState.value.copy(loading = false)
			} catch (e: Exception) {
				_uiState.value = _uiState.value.copy(
					loading = false,
					error = e.message ?: "Failed to download resume"
				)
			}
		}
	}

	fun getResumeUri(): Uri = fileStorage.getResumeUri()

	fun hasResume(): Boolean = fileStorage.hasResume()

}