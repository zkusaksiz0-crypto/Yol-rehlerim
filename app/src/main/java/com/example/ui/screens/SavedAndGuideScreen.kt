package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppLanguage
import com.example.data.Currency
import com.example.data.ExchangeAndCardsData
import com.example.data.LocalizedText
import com.example.data.TurkishTransitRepository
import com.example.data.UiStrings
import com.example.ui.TransitUiState
import com.example.ui.components.TransitCardGuideCard

private data class EssentialPhrase(val tr: String, val en: String)

private val survivalPhrases =
  listOf(
    EssentialPhrase(
      "Merhaba, lütfen taksimetreyi açar mısınız?",
      "Hello, could you please turn on the taximeter?",
    ),
    EssentialPhrase(
      "Bu otobüs / metro şehir merkezine gidiyor mu?",
      "Does this bus / metro go to the city center?",
    ),
    EssentialPhrase(
      "İneceğim durağa gelince bana haber verebilir misiniz?",
      "Could you tell me when we reach my stop?",
    ),
    EssentialPhrase(
      "İstanbulkart / ulaşım kartı nereden alabilirim?",
      "Where can I buy a public transit card?",
    ),
  )

@Composable
fun SavedAndGuideScreen(
  uiState: TransitUiState,
  onToggleFavorite: (String) -> Unit,
  onToggleChecklist: (String) -> Unit,
  onOpenRoute: (String) -> Unit,
  onSpeakTurkish: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val lang = uiState.language
  val currency: Currency = uiState.currency
  val savedRoutes =
    TurkishTransitRepository.routes.filter { it.id in uiState.favoriteRouteIds }

  Box(
    modifier = modifier.fillMaxSize().statusBarsPadding(),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 860.dp),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      item {
        Text(
          text = UiStrings.savedGuideTitle(lang),
          style = MaterialTheme.typography.headlineMedium,
        )
      }

      if (savedRoutes.isEmpty()) {
        item {
          Card(
            colors =
              CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
              ),
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.BookmarkBorder,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp),
              )
              Column {
                Text(
                  text =
                    if (lang == AppLanguage.TR) "Henüz kayıtlı rota yok"
                    else "No saved routes yet",
                  style = MaterialTheme.typography.titleSmall,
                )
                Text(
                  text =
                    if (lang == AppLanguage.TR) {
                      "İnternetsiz hızlı erişim için Rotalar sekmesindeki yer imi simgesine dokunun."
                    } else {
                      "Tap the bookmark icon on any route for instant offline access upon landing."
                    },
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      } else {
        items(savedRoutes, key = { it.id }) { route ->
          RouteSummaryCard(
            route = route,
            lang = lang,
            currency = currency,
            isFavorite = true,
            onToggleFavorite = { onToggleFavorite(route.id) },
            onClick = { onOpenRoute(route.id) },
          )
        }
      }

      item {
        Card(
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          shape = MaterialTheme.shapes.medium,
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), MaterialTheme.shapes.medium),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.CreditCard,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
              Text(
                text =
                  if (lang == AppLanguage.TR) "Havalimanı İniş Kontrol Listesi"
                  else "Airport Arrival Checklist",
                style = MaterialTheme.typography.titleMedium,
              )
            }

            TurkishTransitRepository.checklistItems.forEach { item ->
              val checked = item.id in uiState.completedChecklistIds
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clickable { onToggleChecklist(item.id) }
                    .padding(vertical = 4.dp)
                    .testTag("checklist_item_${item.id}"),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Checkbox(
                  checked = checked,
                  onCheckedChange = { onToggleChecklist(item.id) },
                )
                Column(modifier = Modifier.weight(1f).padding(top = 6.dp)) {
                  Text(
                    text = item.title.get(lang),
                    style = MaterialTheme.typography.titleSmall,
                  )
                  Text(
                    text = item.description.get(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }

      item {
        Text(
          text =
            LocalizedText(
              "Şehir Ulaşım Kartları ve Resmi Uygulamalar",
              "City Transit Cards & Official Apps",
              "Stadtfahrkarten & Offizielle Apps",
              "城市交通卡与官方应用",
              "بطاقات النقل في المدن والتطبيقات الرسمية",
              "Транспортные карты городов и приложения",
              "Cartes de transport et apps officielles",
            ).get(lang),
          style = MaterialTheme.typography.titleMedium,
        )
      }

      items(ExchangeAndCardsData.transitCards, key = { it.cityKey }) { cardInfo ->
        TransitCardGuideCard(cardInfo = cardInfo, lang = lang)
      }

      item {
        Card(
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          shape = MaterialTheme.shapes.medium,
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), MaterialTheme.shapes.medium),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Translate,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
              )
              Text(
                text =
                  if (lang == AppLanguage.TR) "Temel Türkçe Ulaşım Cümleleri"
                  else "Essential Turkish Transit Phrases",
                style = MaterialTheme.typography.titleMedium,
              )
            }

            survivalPhrases.forEach { phrase ->
              Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(text = phrase.tr, style = MaterialTheme.typography.titleSmall)
                    Text(
                      text = phrase.en,
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                  IconButton(
                    onClick = { onSpeakTurkish(phrase.tr) },
                    modifier = Modifier.minimumInteractiveComponentSize(),
                  ) {
                    Icon(
                      imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                      contentDescription = stringResource(R.string.cd_speak_phrase),
                      tint = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}
