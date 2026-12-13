package com.example.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.UiStrings
import java.util.Locale

@Composable
fun LanguagePickerDialog(
  selectedLanguage: AppLanguage,
  systemLocale: Locale,
  onSelectLanguage: (AppLanguage) -> Unit,
  onDismiss: () -> Unit,
) {
  val systemResolved = AppLanguage.fromSystemLocale(systemLocale)

  AlertDialog(
    onDismissRequest = onDismiss,
    icon = {
      Icon(
        imageVector = Icons.Filled.Language,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
      )
    },
    title = {
      Text(
        text = UiStrings.languagePickerTitle(selectedLanguage),
        style = MaterialTheme.typography.titleLarge,
      )
    },
    text = {
      LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        items(AppLanguage.entries, key = { it.code }) { option ->
          val isSelected = option == selectedLanguage
          val label =
            if (option == AppLanguage.SYSTEM) {
              "${UiStrings.systemLanguageAutoLabel(selectedLanguage)} (${systemResolved.nativeLabel})"
            } else {
              option.nativeLabel
            }

          Surface(
            color =
              if (isSelected) MaterialTheme.colorScheme.primaryContainer
              else MaterialTheme.colorScheme.surface,
            shape = MaterialTheme.shapes.small,
            modifier =
              Modifier.fillMaxWidth()
                .clickable {
                  onSelectLanguage(option)
                  onDismiss()
                }
                .minimumInteractiveComponentSize()
                .testTag("lang_option_${option.code}"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = label,
                  style = MaterialTheme.typography.titleSmall,
                  color =
                    if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onSurface,
                )
              }
              if (isSelected) {
                Icon(
                  imageVector = Icons.Filled.Check,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }
        }
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) { Text("OK") }
    },
  )
}
