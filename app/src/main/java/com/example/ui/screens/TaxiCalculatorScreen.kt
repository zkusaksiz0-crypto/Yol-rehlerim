package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Traffic
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.Currency
import com.example.data.TurkishTransitRepository
import com.example.data.UiStrings
import com.example.data.formatRange
import com.example.ui.TaxiCalculatorState
import com.example.ui.theme.TransitColors
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TaxiCalculatorScreen(
  calcState: TaxiCalculatorState,
  lang: AppLanguage,
  currency: Currency,
  onSelectCity: (String) -> Unit,
  onDistanceChange: (Float) -> Unit,
  onToggleRushHour: () -> Unit,
  onToggleTurquoise: () -> Unit,
  onSelectToll: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val selectedTariff =
    TurkishTransitRepository.cityTaxiTariffs.find { it.cityId == calcState.selectedCityId }
      ?: TurkishTransitRepository.cityTaxiTariffs.first()
  val (minTry, maxTry) = calcState.estimatedRangeTry()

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
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = UiStrings.taxiCalcTitle(lang),
            style = MaterialTheme.typography.headlineMedium,
          )
          Text(
            text =
              if (lang == AppLanguage.TR) {
                "Şehir tarifelerine göre tahmini taksimetre tutarını hesaplayın."
              } else {
                "Estimate realistic metered taxi fares across major Turkish cities."
              },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      item {
        Surface(
          color = TransitColors.TaxiAmberSoft,
          shape = MaterialTheme.shapes.large,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.LocalTaxi,
                contentDescription = null,
                tint = Color(0xFF92400E),
              )
              Text(
                text =
                  if (lang == AppLanguage.TR) "Tahmini Taksi Tutarı"
                  else "Estimated Metered Fare",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF92400E),
              )
            }
            Text(
              text = formatRange(minTry, maxTry, currency),
              style = MaterialTheme.typography.displaySmall,
              color = Color(0xFF78350F),
              fontWeight = FontWeight.Bold,
              modifier = Modifier.testTag("taxi_estimate_result"),
            )
            Text(
              text =
                if (lang == AppLanguage.TR) {
                  "Açılış: ${selectedTariff.openingFeeTry.toInt()} ₺ · Km başı: ${selectedTariff.perKmTry.toInt()} ₺ · İndi-bindi: ${selectedTariff.minimumFareTry.toInt()} ₺"
                } else {
                  "Base: ${selectedTariff.openingFeeTry.toInt()} TRY · Per km: ${selectedTariff.perKmTry.toInt()} TRY · Min fare: ${selectedTariff.minimumFareTry.toInt()} TRY"
                },
              style = MaterialTheme.typography.bodySmall,
              color = Color(0xFF78350F).copy(alpha = 0.9f),
            )
          }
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = if (lang == AppLanguage.TR) "1. Şehir Seçin" else "1. Select City",
              style = MaterialTheme.typography.titleMedium,
            )
            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              TurkishTransitRepository.cityTaxiTariffs.forEach { tariff ->
                val selected = tariff.cityId == calcState.selectedCityId
                FilterChip(
                  selected = selected,
                  onClick = { onSelectCity(tariff.cityId) },
                  label = { Text(tariff.cityName.get(lang)) },
                  modifier = Modifier.testTag("calc_city_${tariff.cityId}"),
                  colors =
                    FilterChipDefaults.filterChipColors(
                      selectedContainerColor = MaterialTheme.colorScheme.primary,
                      selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                )
              }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = if (lang == AppLanguage.TR) "2. Mesafe" else "2. Distance",
                style = MaterialTheme.typography.titleMedium,
              )
              Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(8.dp),
              ) {
                Text(
                  text = "${(calcState.distanceKm * 10).roundToInt() / 10.0} km",
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
            }

            Slider(
              value = calcState.distanceKm,
              onValueChange = onDistanceChange,
              valueRange = 2f..95f,
              modifier = Modifier.fillMaxWidth().testTag("taxi_distance_slider"),
              colors =
                SliderDefaults.colors(
                  thumbColor = MaterialTheme.colorScheme.primary,
                  activeTrackColor = MaterialTheme.colorScheme.primary,
                ),
            )

            Text(
              text =
                if (lang == AppLanguage.TR) "Hızlı Örnek Mesafeler:"
                else "Quick Airport Distance Presets:",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              PresetDistanceChip("SAW → Pendik (11.5 km)") {
                onSelectCity("istanbul")
                onDistanceChange(11.5f)
              }
              PresetDistanceChip("SAW → Kadıköy (34 km)") {
                onSelectCity("istanbul")
                onDistanceChange(34f)
              }
              PresetDistanceChip("IST → Taksim (40 km)") {
                onSelectCity("istanbul")
                onDistanceChange(40f)
              }
              PresetDistanceChip("AYT → Kaleiçi (14 km)") {
                onSelectCity("antalya")
                onDistanceChange(14f)
              }
            }
          }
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Filled.Traffic,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                )
                Column {
                  Text(
                    text =
                      if (lang == AppLanguage.TR) "Yoğun Trafik (Rush Hour)"
                      else "Rush Hour / Heavy Traffic",
                    style = MaterialTheme.typography.titleSmall,
                  )
                  Text(
                    text =
                      if (lang == AppLanguage.TR) "Dur-kalk bekleme süresi (+%20)"
                      else "Waiting & slow-traffic buffer (+20%)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
              Switch(
                checked = calcState.isRushHour,
                onCheckedChange = { onToggleRushHour() },
                modifier = Modifier.testTag("rush_hour_switch"),
              )
            }

            if (selectedTariff.cityId == "istanbul") {
              HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  modifier = Modifier.weight(1f),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocalTaxi,
                    contentDescription = null,
                    tint = TransitColors.MetroCyan,
                  )
                  Column {
                    Text(
                      text =
                        if (lang == AppLanguage.TR) "Turkuaz Taksi (+%15)"
                        else "Turquoise Taxi (+15%)",
                      style = MaterialTheme.typography.titleSmall,
                    )
                    Text(
                      text =
                        if (lang == AppLanguage.TR) "Standart sarı taksi yerine D-segment"
                        else "Larger comfort taxi tier",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
                Switch(
                  checked = calcState.isTurquoiseTaxi,
                  onCheckedChange = { onToggleTurquoise() },
                  modifier = Modifier.testTag("turquoise_switch"),
                )
              }

              if (selectedTariff.bridgeOrTunnelOptions.isNotEmpty()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                Text(
                  text =
                    if (lang == AppLanguage.TR) "Köprü / Tünel Geçişi"
                    else "Bridge / Tunnel Toll",
                  style = MaterialTheme.typography.titleSmall,
                )
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                  selectedTariff.bridgeOrTunnelOptions.forEachIndexed { idx, (label, _) ->
                    FilterChip(
                      selected = calcState.selectedTollIndex == idx,
                      onClick = { onSelectToll(idx) },
                      label = { Text(label.get(lang)) },
                      colors =
                        FilterChipDefaults.filterChipColors(
                          selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        ),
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

@Composable
private fun PresetDistanceChip(label: String, onClick: () -> Unit) {
  AssistChip(
    onClick = onClick,
    leadingIcon = {
      Icon(
        imageVector = Icons.Filled.Route,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
      )
    },
    label = { Text(label) },
  )
}
