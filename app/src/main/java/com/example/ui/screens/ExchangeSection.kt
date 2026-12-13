package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.ExchangeBureauInfo
import com.example.data.HotelArea
import com.example.data.LiveFxState
import com.example.data.LocalizedText
import com.example.data.UiStrings
import com.example.data.buildGoogleMapsLookupUrl
import com.example.ui.theme.TransitColors
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiveExchangeRatesCard(
  fxState: LiveFxState,
  lang: AppLanguage,
  onRefresh: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var amountText by remember { mutableStateOf("100") }
  var selectedCode by remember { mutableStateOf("USD") }

  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    shape = MaterialTheme.shapes.medium,
    modifier =
      modifier
        .fillMaxWidth()
        .border(
          1.dp,
          MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
          MaterialTheme.shapes.medium,
        )
        .testTag("live_fx_card"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          modifier = Modifier.weight(1f),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Surface(
            color = TransitColors.GetOffGreenSoft,
            shape = RoundedCornerShape(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.CurrencyExchange,
              contentDescription = null,
              tint = TransitColors.GetOffGreen,
              modifier = Modifier.padding(8.dp).size(20.dp),
            )
          }
          Text(
            text = UiStrings.liveRatesTitle(lang),
            style = MaterialTheme.typography.titleMedium,
          )
        }

        IconButton(
          onClick = onRefresh,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("refresh_fx_btn"),
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = UiStrings.refreshLabel(lang),
            tint = MaterialTheme.colorScheme.primary,
          )
        }
      }

      when (fxState) {
        is LiveFxState.Loading -> {
          Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
            Text(
              text =
                LocalizedText(
                  "Canlı döviz kurları alınıyor...",
                  "Fetching live exchange rates...",
                  "Live-Wechselkurse werden geladen...",
                  "正在获取实时汇率...",
                  "جاري جلب أسعار الصرف المباشرة...",
                  "Загрузка актуальных курсов...",
                  "Chargement des taux en direct...",
                ).get(lang),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
        is LiveFxState.Error -> {
          Surface(
            color = MaterialTheme.colorScheme.errorContainer,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(12.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text =
                  LocalizedText(
                    "Canlı kur sunucusuna şu anda ulaşılamadı (${fxState.reason}). İnternet bağlantınızı kontrol edip yeniden deneyin.",
                    "Could not reach live FX feed (${fxState.reason}). Check internet connection and retry.",
                    "Live-Kurse nicht erreichbar (${fxState.reason}). Bitte erneut versuchen.",
                    "无法连接实时汇率服务 (${fxState.reason})，请检查网络后重试。",
                    "تعذر الاتصال بخدمة أسعار الصرف (${fxState.reason}). يرجى المحاولة مرة أخرى.",
                    "Не удалось загрузить курсы (${fxState.reason}). Проверьте интернет и повторите.",
                    "Impossible de charger les taux en direct (${fxState.reason}).",
                  ).get(lang),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer,
              )
              Button(
                onClick = onRefresh,
                modifier = Modifier.testTag("retry_fx_btn"),
              ) {
                Text(UiStrings.refreshLabel(lang))
              }
            }
          }
        }
        is LiveFxState.Success -> {
          Surface(
            color = TransitColors.GetOffGreenSoft,
            shape = RoundedCornerShape(8.dp),
          ) {
            Text(
              text = "${fxState.sourceName}  •  ${fxState.lastUpdatedLabel}",
              style = MaterialTheme.typography.labelSmall,
              color = Color(0xFF0E452A),
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }

          Surface(
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Filled.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp).padding(top = 2.dp),
              )
              Text(
                text = UiStrings.exchangeSpreadNote(lang),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }

          // Quick Converter
          val selectedRate =
            fxState.rates.find { it.code == selectedCode } ?: fxState.rates.first()
          val parsedAmount = amountText.replace(",", ".").toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
          val convertedTry = parsedAmount * selectedRate.tryPerOneUnit

          Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(12.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text = UiStrings.converterLabel(lang),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
              )

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                OutlinedTextField(
                  value = amountText,
                  onValueChange = { input ->
                    if (input.length <= 8 && input.all { it.isDigit() || it == '.' || it == ',' }) {
                      amountText = input
                    }
                  },
                  singleLine = true,
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                  suffix = { Text(selectedRate.code, style = MaterialTheme.typography.labelLarge) },
                  modifier = Modifier.weight(1f).testTag("fx_amount_input"),
                )
                Column(horizontalAlignment = Alignment.End) {
                  Text(
                    text = String.format(Locale.US, "≈ %.2f ₺", convertedTry),
                    style = MaterialTheme.typography.titleLarge,
                    color = TransitColors.GetOffGreen,
                    fontWeight = FontWeight.Bold,
                  )
                  Text(
                    text = "1 ${selectedRate.code} = ${String.format(Locale.US, "%.2f", selectedRate.tryPerOneUnit)} ₺",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }

              LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(vertical = 2.dp),
              ) {
                items(fxState.rates, key = { it.code }) { rate ->
                  FilterChip(
                    selected = selectedRate.code == rate.code,
                    onClick = { selectedCode = rate.code },
                    label = { Text("${rate.symbol} ${rate.code}") },
                    modifier = Modifier.testTag("fx_chip_${rate.code}"),
                  )
                }
              }
            }
          }

          // All currency rows
          FlowRow(
            maxItemsInEachRow = 2,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
          ) {
            fxState.rates.forEach { rate ->
              Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.weight(1f, fill = true).fillMaxWidth(0.48f),
              ) {
                Column(modifier = Modifier.padding(10.dp)) {
                  Text(
                    text = "${rate.code} (${rate.symbol})",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                  )
                  Text(
                    text = rate.name.get(lang),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                  )
                  Text(
                    text = "1 ${rate.code} = ${String.format(Locale.US, "%.2f", rate.tryPerOneUnit)} ₺",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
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

@Composable
fun ExchangeBureausHeader(
  area: HotelArea,
  lang: AppLanguage,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    Icon(
      imageVector = Icons.Filled.Schedule,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.primary,
    )
    Text(
      text = UiStrings.bureausHeader(area.name.get(lang), lang),
      style = MaterialTheme.typography.titleMedium,
    )
  }
}

@Composable
fun ExchangeBureauCard(
  bureau: ExchangeBureauInfo,
  lang: AppLanguage,
  modifier: Modifier = Modifier,
) {
  val uriHandler = LocalUriHandler.current

  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    shape = MaterialTheme.shapes.medium,
    modifier =
      modifier
        .fillMaxWidth()
        .border(
          1.dp,
          MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
          MaterialTheme.shapes.medium,
        )
        .testTag("bureau_card_${bureau.id}"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Text(
          text = bureau.name,
          style = MaterialTheme.typography.titleMedium,
          modifier = Modifier.weight(1f),
        )
        if (bureau.is24Hours) {
          Spacer(modifier = Modifier.width(8.dp))
          Surface(
            color = TransitColors.GetOffGreenSoft,
            shape = RoundedCornerShape(8.dp),
          ) {
            Text(
              text = "7/24",
              style = MaterialTheme.typography.labelMedium,
              color = Color(0xFF0E452A),
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }
      }

      Text(
        text = bureau.districtNote.get(lang),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          BureauHoursRow(
            dayLabel = UiStrings.weekdaysLabel(lang),
            hours = bureau.weekdayHours.get(lang),
          )
          BureauHoursRow(
            dayLabel = UiStrings.saturdayLabel(lang),
            hours = bureau.saturdayHours.get(lang),
          )
          BureauHoursRow(
            dayLabel = UiStrings.sundayLabel(lang),
            hours = bureau.sundayHours.get(lang),
          )
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))

      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = null,
          tint = TransitColors.TaxiAmber,
          modifier = Modifier.size(16.dp).padding(top = 2.dp),
        )
        Text(
          text = bureau.commissionTip.get(lang),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }

      OutlinedButton(
        onClick = { uriHandler.openUri(buildGoogleMapsLookupUrl(bureau.mapsQuery)) },
        modifier =
          Modifier.fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("bureau_maps_btn_${bureau.id}"),
      ) {
        Icon(
          imageVector = Icons.Filled.Map,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = UiStrings.openOnMapsBtn(lang))
        Spacer(modifier = Modifier.width(6.dp))
        Icon(
          imageVector = Icons.AutoMirrored.Filled.OpenInNew,
          contentDescription = null,
          modifier = Modifier.size(16.dp),
        )
      }
    }
  }
}

@Composable
private fun BureauHoursRow(dayLabel: String, hours: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = dayLabel,
      style = MaterialTheme.typography.labelMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Text(
      text = hours,
      style = MaterialTheme.typography.labelLarge,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}
