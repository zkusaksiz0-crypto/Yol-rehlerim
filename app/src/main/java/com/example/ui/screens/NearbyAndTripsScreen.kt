package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsSubway
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Nightlife
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppLanguage
import com.example.data.Currency
import com.example.data.DistrictTrip
import com.example.data.ExchangeAndCardsData
import com.example.data.LocalizedText
import com.example.data.NearbyAndTripsData
import com.example.data.NearbyVenue
import com.example.data.UiStrings
import com.example.data.VenueCategory
import com.example.data.buildGetirLookupUrl
import com.example.data.buildGoogleMapsLookupUrl
import com.example.data.buildYemeksepetiLookupUrl
import com.example.data.formatAmount
import com.example.data.formatRange
import com.example.ui.TransitUiState
import com.example.ui.components.TransitCardGuideCard
import com.example.ui.theme.TransitColors

private enum class NearbySectionFilter {
  BOTH,
  WALKABLE_NEARBY,
  DISTRICT_TRIPS,
  EXCHANGE,
}

@Composable
fun NearbyAndTripsScreen(
  uiState: TransitUiState,
  onSelectHotelArea: (String) -> Unit,
  onSelectVenueCategory: (VenueCategory) -> Unit,
  onRefreshFx: () -> Unit,
  onSpeakTurkish: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val lang = uiState.language
  val currency = uiState.currency
  val selectedArea =
    NearbyAndTripsData.hotelAreas.find { it.id == uiState.selectedHotelAreaId }
      ?: NearbyAndTripsData.hotelAreas.first()
  var sectionFilter by remember { mutableStateOf(NearbySectionFilter.BOTH) }

  Box(
    modifier = modifier.fillMaxSize().statusBarsPadding(),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 860.dp),
      contentPadding = PaddingValues(bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Column(
          modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Text(
            text = UiStrings.nearbyTitle(lang),
            style = MaterialTheme.typography.headlineMedium,
          )
          Text(
            text = UiStrings.nearbySubtitle(lang),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      item {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Hotel,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = UiStrings.selectHotelAreaLabel(lang),
              style = MaterialTheme.typography.titleSmall,
            )
          }

          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            items(NearbyAndTripsData.hotelAreas, key = { it.id }) { area ->
              val selected = area.id == uiState.selectedHotelAreaId
              FilterChip(
                selected = selected,
                onClick = { onSelectHotelArea(area.id) },
                label = { Text("${area.city} · ${area.name.get(lang)}") },
                modifier = Modifier.testTag("hotel_area_chip_${area.id}"),
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  ),
              )
            }
          }
        }
      }

      item {
        val options =
          listOf(
            Triple(NearbySectionFilter.BOTH, UiStrings.nearbyTabAll(lang), Icons.Filled.Explore),
            Triple(
              NearbySectionFilter.WALKABLE_NEARBY,
              UiStrings.nearbyTabWalk(lang),
              Icons.AutoMirrored.Filled.DirectionsWalk,
            ),
            Triple(
              NearbySectionFilter.DISTRICT_TRIPS,
              UiStrings.nearbyTabTrips(lang),
              Icons.Filled.DirectionsSubway,
            ),
            Triple(
              NearbySectionFilter.EXCHANGE,
              UiStrings.nearbyTabExchange(lang),
              Icons.Filled.CurrencyExchange,
            ),
          )
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          items(options, key = { it.first.name }) { (filter, label, icon) ->
            val selected = sectionFilter == filter
            FilterChip(
              selected = selected,
              onClick = { sectionFilter = filter },
              leadingIcon = {
                Icon(
                  imageVector = icon,
                  contentDescription = null,
                  modifier = Modifier.size(16.dp),
                )
              },
              label = { Text(label) },
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                ),
              modifier = Modifier.testTag("nearby_section_${filter.name.lowercase()}"),
            )
          }
        }
      }

      if (sectionFilter == NearbySectionFilter.BOTH ||
        sectionFilter == NearbySectionFilter.WALKABLE_NEARBY
      ) {
        item {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.DirectionsWalk,
                  contentDescription = null,
                  tint = TransitColors.GetOffGreen,
                )
                Text(
                  text =
                    if (lang == AppLanguage.TR) {
                      "Yürüyerek 1–1,5 km (${selectedArea.name.get(lang)})"
                    } else {
                      "Walkable within 1–1.5 km (${selectedArea.name.get(lang)})"
                    },
                  style = MaterialTheme.typography.titleMedium,
                )
              }
            }

            LazyRow(
              contentPadding = PaddingValues(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              val categories =
                listOf(
                  VenueCategory.ALL to
                    UiStrings.allAirports(lang) to null,
                  VenueCategory.DINING to
                    LocalizedText("Yemek", "Dining", "Essen", "餐饮", "طعام", "Еда", "Resto").get(lang) to Icons.Filled.Restaurant,
                  VenueCategory.CAFE to
                    LocalizedText("Kafe & Çay", "Cafes", "Cafés", "咖啡茶饮", "مقاهي", "Кафе", "Cafés").get(lang) to Icons.Filled.LocalCafe,
                  VenueCategory.LEISURE to
                    LocalizedText("Eğlence & Sahil", "Leisure", "Freizeit", "休闲观光", "ترفيه", "Досуг", "Loisirs").get(lang) to Icons.Filled.Nightlife,
                )
              items(categories, key = { it.first.first.name }) { (pair, icon) ->
                val (cat, label) = pair
                FilterChip(
                  selected = uiState.selectedVenueCategory == cat,
                  onClick = { onSelectVenueCategory(cat) },
                  leadingIcon =
                    icon?.let {
                      {
                        Icon(
                          imageVector = it,
                          contentDescription = null,
                          modifier = Modifier.size(16.dp),
                        )
                      }
                    },
                  label = { Text(label) },
                  modifier = Modifier.testTag("venue_cat_${cat.name.lowercase()}"),
                  colors =
                    FilterChipDefaults.filterChipColors(
                      selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                      selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    ),
                )
              }
            }
          }
        }

        if (uiState.nearbyVenues.isEmpty()) {
          item {
            Card(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
              colors =
                CardDefaults.cardColors(
                  containerColor = MaterialTheme.colorScheme.surfaceVariant,
                ),
            ) {
              Text(
                text =
                  if (lang == AppLanguage.TR) "Bu kategoride yürüyüş mekanı bulunamadı."
                  else "No walkable spots in this category.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp),
              )
            }
          }
        } else {
          items(uiState.nearbyVenues, key = { it.id }) { venue ->
            NearbyVenueCard(
              venue = venue,
              lang = lang,
              onSpeakTurkish = onSpeakTurkish,
              modifier = Modifier.padding(horizontal = 16.dp),
            )
          }
        }
      }

      if (sectionFilter == NearbySectionFilter.BOTH ||
        sectionFilter == NearbySectionFilter.DISTRICT_TRIPS
      ) {
        item {
          Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.DirectionsSubway,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
              Text(
                text =
                  if (lang == AppLanguage.TR) {
                    "${selectedArea.name.get(lang)} Konumundan Diğer Semtlere"
                  } else {
                    "Trips from ${selectedArea.name.get(lang)} to Other Districts"
                  },
                style = MaterialTheme.typography.titleMedium,
              )
            }
            Text(
              text =
                if (lang == AppLanguage.TR) {
                  "Örneğin otelinizden Kadıköy veya tarihi merkeze en kolay toplu taşıma & taksi rotaları"
                } else {
                  "Easiest public transit & taxi connections from your hotel area"
                },
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        item {
          TransitCardGuideCard(
            cardInfo = ExchangeAndCardsData.getTransitCardForHubOrArea(selectedArea.id),
            lang = lang,
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }

        items(uiState.districtTrips, key = { it.id }) { trip ->
          DistrictTripCard(
            trip = trip,
            lang = lang,
            currency = currency,
            onSpeakTurkish = onSpeakTurkish,
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }
      }

      if (sectionFilter == NearbySectionFilter.BOTH ||
        sectionFilter == NearbySectionFilter.EXCHANGE
      ) {
        item {
          LiveExchangeRatesCard(
            fxState = uiState.liveFxState,
            lang = lang,
            onRefresh = onRefreshFx,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
          )
        }

        item {
          ExchangeBureausHeader(
            area = selectedArea,
            lang = lang,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
          )
        }

        items(uiState.exchangeBureaus, key = { it.id }) { bureau ->
          ExchangeBureauCard(
            bureau = bureau,
            lang = lang,
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun NearbyVenueCard(
  venue: NearbyVenue,
  lang: AppLanguage,
  onSpeakTurkish: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val (catIcon, catColor, catLabel) =
    when (venue.category) {
      VenueCategory.DINING ->
        Triple(
          Icons.Filled.Restaurant,
          MaterialTheme.colorScheme.secondary,
          if (lang == AppLanguage.TR) "Yemek" else "Dining",
        )
      VenueCategory.CAFE ->
        Triple(
          Icons.Filled.LocalCafe,
          TransitColors.ShuttleTeal,
          if (lang == AppLanguage.TR) "Kafe & Çay" else "Cafe",
        )
      VenueCategory.LEISURE, VenueCategory.ALL ->
        Triple(
          Icons.Filled.Nightlife,
          TransitColors.MetroPink,
          if (lang == AppLanguage.TR) "Eğlence & Gezi" else "Leisure",
        )
    }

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
        .testTag("venue_card_${venue.id}"),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Row(
          modifier = Modifier.weight(1f),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(color = catColor.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
            Icon(
              imageVector = catIcon,
              contentDescription = null,
              tint = catColor,
              modifier = Modifier.padding(8.dp).size(20.dp),
            )
          }
          Column {
            Text(
              text = venue.name,
              style = MaterialTheme.typography.titleMedium,
            )
            Text(
              text = "$catLabel · ${venue.priceTier}",
              style = MaterialTheme.typography.labelSmall,
              color = catColor,
            )
          }
        }

        Surface(
          color = TransitColors.GetOffGreenSoft,
          shape = RoundedCornerShape(8.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.DirectionsWalk,
              contentDescription = null,
              tint = TransitColors.GetOffGreen,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text =
                "${venue.distanceKm} km · ${venue.walkMinutes} ${if (lang == AppLanguage.TR) "dk" else "min"}",
              style = MaterialTheme.typography.labelSmall,
              color = TransitColors.GetOffGreen,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }

      Text(
        text = venue.description.get(lang),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = venue.walkingTip.get(lang),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
          )
          IconButton(
            onClick = { onSpeakTurkish(venue.askLocalPhraseTr) },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("venue_tts_${venue.id}"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.VolumeUp,
              contentDescription = stringResource(R.string.cd_speak_phrase),
              tint = MaterialTheme.colorScheme.primary,
            )
          }
        }
      }

      if (venue.trustCheckNote != null || venue.searchQueryForPlatforms != null) {
        DiningTrustLookupPanel(venue = venue, lang = lang)
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DiningTrustLookupPanel(
  venue: NearbyVenue,
  lang: AppLanguage,
) {
  val uriHandler = LocalUriHandler.current
  var showRatingsCheck by remember(venue.id) { mutableStateOf(false) }

  Surface(
    color = TransitColors.TaxiAmberSoft.copy(alpha = 0.55f),
    shape = MaterialTheme.shapes.small,
    modifier =
      Modifier.fillMaxWidth()
        .border(
          1.dp,
          TransitColors.TaxiAmber.copy(alpha = 0.35f),
          MaterialTheme.shapes.small,
        ),
  ) {
    Column(
      modifier = Modifier.padding(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clickable { showRatingsCheck = !showRatingsCheck }
            .minimumInteractiveComponentSize()
            .testTag("trust_toggle_${venue.id}"),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          modifier = Modifier.weight(1f),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = TransitColors.TaxiAmber,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = UiStrings.diningTrustHeader(lang),
            style = MaterialTheme.typography.labelLarge,
            color = Color(0xFF78350F),
          )
        }
        Icon(
          imageVector = if (showRatingsCheck) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
          contentDescription = null,
          tint = Color(0xFF78350F),
        )
      }

      AnimatedVisibility(visible = showRatingsCheck) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          if (venue.trustCheckNote != null) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Filled.Shield,
                contentDescription = null,
                tint = TransitColors.GetOffGreen,
                modifier = Modifier.size(16.dp).padding(top = 2.dp),
              )
              Text(
                text = venue.trustCheckNote.get(lang),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }

          if (venue.firstMealTip != null) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Filled.Restaurant,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(16.dp).padding(top = 2.dp),
              )
              Text(
                text = venue.firstMealTip.get(lang),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }

          val query = venue.searchQueryForPlatforms ?: venue.name
          Text(
            text = UiStrings.liveRatingPlatformNote(lang),
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFF78350F),
          )

          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            AssistChip(
              onClick = { uriHandler.openUri(buildYemeksepetiLookupUrl(query)) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                  contentDescription = null,
                  tint = Color(0xFFFA0050),
                  modifier = Modifier.size(15.dp),
                )
              },
              label = { Text("Yemeksepeti ★") },
              modifier = Modifier.testTag("yemeksepeti_btn_${venue.id}"),
            )
            AssistChip(
              onClick = { uriHandler.openUri(buildGetirLookupUrl(query)) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                  contentDescription = null,
                  tint = Color(0xFF5D3EBC),
                  modifier = Modifier.size(15.dp),
                )
              },
              label = { Text("GetirYemek ★") },
              modifier = Modifier.testTag("getir_btn_${venue.id}"),
            )
            AssistChip(
              onClick = { uriHandler.openUri(buildGoogleMapsLookupUrl(query)) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Filled.Map,
                  contentDescription = null,
                  tint = TransitColors.GetOffGreen,
                  modifier = Modifier.size(15.dp),
                )
              },
              label = { Text("Google Maps (5★)") },
              modifier = Modifier.testTag("maps_btn_${venue.id}"),
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DistrictTripCard(
  trip: DistrictTrip,
  lang: AppLanguage,
  currency: Currency,
  onSpeakTurkish: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  var expanded by remember(trip.id) { mutableStateOf(trip.id == "pendik_to_kadikoy") }

  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    shape = MaterialTheme.shapes.large,
    modifier =
      modifier
        .fillMaxWidth()
        .border(
          1.dp,
          MaterialTheme.colorScheme.outline.copy(alpha = 0.55f),
          MaterialTheme.shapes.large,
        )
        .testTag("district_trip_${trip.id}"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clickable { expanded = !expanded }
            .minimumInteractiveComponentSize(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Surface(
            color = TransitColors.GetOffGreenSoft,
            shape = RoundedCornerShape(8.dp),
          ) {
            Text(
              text = trip.easiestWayBadge.get(lang),
              style = MaterialTheme.typography.labelSmall,
              color = TransitColors.GetOffGreen,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
          Text(
            text = trip.toDistrictName.get(lang),
            style = MaterialTheme.typography.titleLarge,
          )
          Text(
            text = trip.popularSpots,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Icon(
          imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
        )
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        trip.transitLineBadges.forEach { badge ->
          Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(8.dp),
          ) {
            Text(
              text = badge,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onPrimary,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        TripModeSummaryPill(
          icon = Icons.Filled.DirectionsSubway,
          title = if (lang == AppLanguage.TR) "Toplu Taşıma" else "Public Transit",
          subtitle = "${trip.transitDuration.get(lang)} · ${formatAmount(trip.transitFareTry, currency)}",
          accent = TransitColors.MetroPink,
          modifier = Modifier.weight(1f),
        )
        TripModeSummaryPill(
          icon = Icons.Filled.LocalTaxi,
          title = if (lang == AppLanguage.TR) "Taksi" else "Taxi",
          subtitle =
            "${trip.taxiDuration.get(lang)}\n${formatRange(trip.taxiFareMinTry, trip.taxiFareMaxTry, currency)}",
          accent = TransitColors.TaxiAmber,
          modifier = Modifier.weight(1f),
        )
      }

      AnimatedVisibility(visible = expanded) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

          Text(
            text = trip.recommendedTransitSummary.get(lang),
            style = MaterialTheme.typography.bodyMedium,
          )

          Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = if (lang == AppLanguage.TR) "Biniş Durağı" else "Board At",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(text = trip.boardingStop, style = MaterialTheme.typography.labelLarge)
              }
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = if (lang == AppLanguage.TR) "İneceğiniz Durak" else "Get Off At",
                  style = MaterialTheme.typography.labelSmall,
                  color = TransitColors.GetOffGreen,
                )
                Text(
                  text = trip.getOffStop,
                  style = MaterialTheme.typography.labelLarge,
                  color = TransitColors.GetOffGreen,
                )
              }
            }
          }

          if (trip.transferNote != null) {
            Text(
              text = trip.transferNote.get(lang),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(
              imageVector = Icons.Filled.DirectionsBus,
              contentDescription = null,
              tint = TransitColors.BusCobalt,
              modifier = Modifier.size(16.dp).padding(top = 2.dp),
            )
            Text(
              text = trip.busAlternative.get(lang),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          OutlinedButton(
            onClick = { onSpeakTurkish(trip.driverPhraseTr) },
            modifier = Modifier.fillMaxWidth().testTag("trip_tts_${trip.id}"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.VolumeUp,
              contentDescription = stringResource(R.string.cd_speak_phrase),
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text =
                if (lang == AppLanguage.TR) "Şoföre Türkçe Seslendir"
                else "Speak Turkish Phrase to Driver",
            )
          }
        }
      }
    }
  }
}

@Composable
private fun TripModeSummaryPill(
  icon: ImageVector,
  title: String,
  subtitle: String,
  accent: Color,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
    shape = MaterialTheme.shapes.small,
  ) {
    Column(
      modifier = Modifier.padding(10.dp),
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = accent,
          modifier = Modifier.size(15.dp),
        )
        Text(
          text = title,
          style = MaterialTheme.typography.labelSmall,
          color = accent,
          fontWeight = FontWeight.Bold,
        )
      }
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}
