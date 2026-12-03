package pw.philainel.urfu.feature.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import pw.philainel.urfu.data.model.BookFilters

@Composable
fun FilterScreen(
	initialFilters: BookFilters,
	onApply: (BookFilters) -> Unit,
	onBack: () -> Unit
) {
	var title by remember(key1 = initialFilters) {
		mutableStateOf(initialFilters.title)
	}

	var author by remember(initialFilters) {
		mutableStateOf(initialFilters.author)
	}

	var publishYear by remember(initialFilters) {
		mutableStateOf(initialFilters.firstPublishYear?.toString() ?: "")
	}

	Column(
		modifier = Modifier
			.fillMaxSize()
			.padding(16.dp),
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Text(
			text = "Filters",
			style = androidx.compose.material3.MaterialTheme.typography.headlineMedium
		)

		OutlinedTextField(
			value = title,
			onValueChange = { title = it },
			label = { Text("Book title") },
			modifier = Modifier.fillMaxWidth(),
			singleLine = true
		)

		OutlinedTextField(
			value = author,
			onValueChange = { author = it },
			label = { Text("Author") },
			modifier = Modifier.fillMaxWidth(),
			singleLine = true
		)

		OutlinedTextField(
			value = publishYear,
			onValueChange = { publishYear = it.filter(Char::isDigit) },
			label = { Text("First publication year") },
			modifier = Modifier.fillMaxWidth(),
			singleLine = true,
			keyboardOptions = KeyboardOptions(
				keyboardType = KeyboardType.Number
			)
		)

		Button(
			onClick = {
				onApply(
					BookFilters(
						title = title.trim(),
						author = author.trim(),
						firstPublishYear = publishYear.toIntOrNull()
					)
				)
				onBack()
			},
			modifier = Modifier.fillMaxWidth()
		) {
			Text("Apply filters")
		}

		TextButton(
			onClick = {
				title = ""
				author = ""
				publishYear = ""
			},
			modifier = Modifier.fillMaxWidth()
		) {
			Text("Reset")
		}
	}
}
