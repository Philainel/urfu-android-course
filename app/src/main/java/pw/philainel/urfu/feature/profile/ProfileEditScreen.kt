package pw.philainel.urfu.feature.profile

import android.net.Uri
import android.widget.TimePicker
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import androidx.activity.result.PickVisualMediaRequest
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.IconButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import pw.philainel.urfu.data.notification.ClassReminderScheduler
import java.time.LocalTime

@Composable
fun ProfileEditScreen(
	viewModel: ProfileViewModel,
	onBack: () -> Unit
) {
	val state by viewModel.uiState.collectAsState()
	val profile = state.profile

	var fullName by remember(profile?.fullName) {
		mutableStateOf(profile?.fullName)
	}

	var resumeUrl by remember(profile?.resumeUrl) {
		mutableStateOf(profile?.resumeUrl)
	}

	var favoriteClassTime by remember {
		mutableStateOf(
			profile?.favoriteClassTime?.let { minutes ->
				"%02d:%02d".format(minutes / 60, minutes % 60)
			} ?: ""
		)
	}
	val validTime = favoriteClassTime.matches(
		Regex("""(?:[01]\d|2[0-3]):[0-5]\d""")
	)

	var showAvatarDialog by remember { mutableStateOf(false) }
	var showTimePicker by remember { mutableStateOf(false) }
	var cameraUri by remember { mutableStateOf<Uri?>(null) }

	val galleryLauncher = rememberLauncherForActivityResult(
		ActivityResultContracts.PickVisualMedia()
	) { uri ->
		uri?.let(viewModel::updateAvatar)
	}

	val cameraLauncher = rememberLauncherForActivityResult(
		ActivityResultContracts.TakePicture()
	) { success ->
		if (success) {
			cameraUri?.let(viewModel::updateAvatar)
		}
	}

	if (state.loading || (state.error != null && !state.error!!.isEmpty())) return

	Column(
		modifier = Modifier
			.fillMaxSize()
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Text(
			text = "Редактирование профиля",
			style = MaterialTheme.typography.headlineSmall
		)

		Spacer(Modifier.height(24.dp))

		Box {
			if (profile?.avatarUri != null) {
				AsyncImage(
					model = profile.avatarUri,
					contentDescription = "Profile photo",
					modifier = Modifier.size(128.dp)
				)
			} else {
				Icon(
					imageVector = Icons.Default.AccountCircle,
					contentDescription = null,
					modifier = Modifier.size(128.dp)
				)
			}
		}

		TextButton(onClick = { showAvatarDialog = true }) {
			Text("Изменить фотографию")
		}

		Spacer(Modifier.height(16.dp))

		OutlinedTextField(
			value = fullName!!,
			onValueChange = { fullName = it },
			label = { Text("ФИО") },
			modifier = Modifier.fillMaxWidth(),
			singleLine = true
		)

		Spacer(Modifier.height(12.dp))

		OutlinedTextField(
			value = resumeUrl!!,
			onValueChange = { resumeUrl = it },
			label = { Text("Ссылка на резюме") },
			modifier = Modifier.fillMaxWidth(),
			singleLine = true
		)

		Spacer(Modifier.height(24.dp))

		OutlinedTextField(
			value = favoriteClassTime,
			onValueChange = { favoriteClassTime = it },
			label = { Text("Время любимой пары") },
			placeholder = { Text("HH:mm") },
			singleLine = true,
			isError = !validTime,
			trailingIcon = {
				IconButton(onClick = { showTimePicker = true }) {
					Icon(
						imageVector = Icons.Default.AccessTime,
						contentDescription = "Выбрать время"
					)
				}
			},
			supportingText = {
				if (!validTime) {
					Text("Введите время в формате HH:mm")
				}
			},
			modifier = Modifier.fillMaxWidth()
		)

		Spacer(Modifier.height(24.dp))

		Row(
			modifier = Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.spacedBy(8.dp)
		) {
			OutlinedButton(
				onClick = onBack,
				modifier = Modifier.weight(1f)
			) {
				Text("Отмена")
			}

			Button(
				onClick = {
					viewModel.saveProfile(
						profile!!.copy(
							fullName = fullName!!,
							resumeUrl = resumeUrl,
							favoriteClassTime = if (validTime) {
								val (hours, minutes) = favoriteClassTime.split(":")
									.map(String::toInt)
								hours * 60 + minutes
							} else {
								null
							}
						)
					)
					onBack()
				},
				modifier = Modifier.weight(1f)
			) {
				Text("Готово")
			}
		}

		state.error?.let {
			Text(
				text = it,
				color = MaterialTheme.colorScheme.error
			)
		}
	}

	if (showAvatarDialog) {
		AlertDialog(
			onDismissRequest = { showAvatarDialog = false },
			title = { Text("Фотография профиля") },
			text = { Text("Выберите источник фотографии") },
			confirmButton = {
				TextButton(
					onClick = {
						showAvatarDialog = false
						galleryLauncher.launch(
							PickVisualMediaRequest(
								ActivityResultContracts.PickVisualMedia.ImageOnly
							)
						)
					}
				) {
					Text("Галерея")
				}
			},
			dismissButton = {
				Row {
					TextButton(
						onClick = {
							showAvatarDialog = false
							cameraUri = viewModel.createCameraUri()
							cameraLauncher.launch(cameraUri!!)
						}
					) {
						Text("Камера")
					}

					TextButton(
						onClick = { showAvatarDialog = false }
					) {
						Text("Отмена")
					}
				}
			}
		)
	}
	if (showTimePicker) {
		val initialTime = runCatching {
			LocalTime.parse(favoriteClassTime)
		}.getOrNull() ?: LocalTime.now()

		val timePickerState = rememberTimePickerState(
			initialHour = initialTime.hour,
			initialMinute = initialTime.minute,
			is24Hour = true
		)

		AlertDialog(
			onDismissRequest = {
				showTimePicker = false
			},
			title = {
				Text("Выберите время")
			},
			text = {
				TimePicker(state = timePickerState)
			},
			confirmButton = {
				TextButton(
					onClick = {
						favoriteClassTime = "%02d:%02d".format(
							timePickerState.hour,
							timePickerState.minute
						)
						showTimePicker = false
					}
				) {
					Text("ОК")
				}
			},
			dismissButton = {
				TextButton(
					onClick = {
						showTimePicker = false
					}
				) {
					Text("Отмена")
				}
			}
		)
	}
}