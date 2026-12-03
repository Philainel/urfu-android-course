package pw.philainel.profile.data.local.storage

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import java.io.File
import java.io.IOException

class ProfileFileStorage(
	private val context: Context,
	private val client: OkHttpClient
) {
	private val profileDirectory =
		File(context.filesDir, "profile").apply {
			mkdirs()
		}

	suspend fun saveAvatar(uri: Uri): Uri =
		withContext(Dispatchers.IO) {
			val destination = File(profileDirectory, "avatar.jpg")

			context.contentResolver.openInputStream(uri)?.use { input ->
				destination.outputStream().use { output ->
					input.copyTo(output)
				}
			} ?: throw IOException("Cannot open selected image")

			Uri.fromFile(destination)
		}

	suspend fun downloadResume(url: String): File =
		withContext(Dispatchers.IO) {
			val request = okhttp3.Request.Builder()
				.url(url)
				.get()
				.build()

			client.newCall(request).execute().use { response ->
				if (!response.isSuccessful) {
					throw IOException("Download failed: HTTP ${response.code}")
				}

				val body = response.body
					?: throw IOException("Empty response")

				val destination = File(profileDirectory, "resume.pdf")

				destination.outputStream().use { output ->
					body.byteStream().copyTo(output)
				}

				destination
			}
		}

	fun getResumeFile(): File =
		File(profileDirectory, "resume.pdf")

	fun createCameraUri(): Uri {
		val cameraDirectory = File(context.cacheDir, "camera").apply {
			mkdirs()
		}

		val photo = File(cameraDirectory, "avatar.jpg")

		return androidx.core.content.FileProvider.getUriForFile(
			context,
			"${context.packageName}.fileprovider",
			photo
		)
	}

	fun getResumeUri(): Uri {
		return FileProvider.getUriForFile(
			context,
			"${context.packageName}.fileprovider",
			getResumeFile()
		)
	}

	fun hasResume(): Boolean = getResumeFile().exists()
}