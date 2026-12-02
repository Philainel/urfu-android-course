package pw.philainel.urfu.feature.profile

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun ProfileScreen(
	viewModel: ProfileViewModel,
	modifier: Modifier = Modifier,
	onEdit: () -> Unit
) {
	val state by viewModel.uiState.collectAsState()
	val context = LocalContext.current

	Column(
		modifier = modifier
			.fillMaxSize()
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		if (state.loading) {
			CircularProgressIndicator()
		} else {
			val profile = state.profile

			if (profile!!.avatarUri != null) {
				AsyncImage(
					model = profile.avatarUri,
					contentDescription = "Profile photo",
					modifier = Modifier.size(144.dp)
				)
			} else {
				Icon(
					imageVector = Icons.Default.AccountCircle,
					contentDescription = null,
					modifier = Modifier.size(144.dp)
				)
			}

			Spacer(Modifier.height(16.dp))

			Text(
				text = profile.fullName.ifBlank { "Имя не указано" },
				style = MaterialTheme.typography.headlineSmall
			)

			Spacer(Modifier.height(24.dp))

			Button(onClick = onEdit) {
				Icon(Icons.Default.Edit, contentDescription = null)
				Spacer(Modifier.width(8.dp))
				Text("Редактировать профиль")
			}

			OutlinedButton(
				onClick = viewModel::downloadResume,
				enabled = profile.resumeUrl?.isNotBlank() == true && !state.loading
			) {
				Text("Скачать резюме")
			}
			if (viewModel.hasResume()) {
				OutlinedButton(
					onClick = {
						val intent = Intent(Intent.ACTION_VIEW).apply {
							setDataAndType(
								viewModel.getResumeUri(),
								"application/pdf"
							)
							addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
						}

						context.startActivity(intent)
					}
				) {
					Text("Открыть резюме")
				}
			}
		}

		state.error?.let {
			Text(
				text = it,
				color = MaterialTheme.colorScheme.error
			)
		}
	}
}