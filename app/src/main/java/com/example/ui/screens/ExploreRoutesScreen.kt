package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsSubway
import androidx.compose.material.icons.filled.FlightLand
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppLanguage
import com.example.data.Currency
import com.example.data.TouristRoute
import com.example.data.TurkishTransitRepository
import com.example.data.UiStrings
import com.example.data.formatAmount
import com.example.data.formatRange
import com.example.ui.TransitUiState
import com.example.ui.theme.TransitColors

@Composable
fun ExploreRoutesScreen(
  uiState: TransitUiState,
  selectedLanguagePref: AppLanguage,
  onSelectHub: (String) -> Unit,
  onSearchChange: (String) -> Unit,
  onOpenLanguagePicker: () -> Unit,
  onSelectCurrency: (Currency) -> Unit,
  onToggleFavorite: (String) -> Unit,
  onOpenRoute: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val lang = uiState.language
  val currency = uiState.currency
  val featuredRoute = TurkishTransitRepository.getRouteById("saw_pendik")

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 860.dp),
      contentPadding = PaddingValues(bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        HeroHeaderSection(
          lang = lang,
          selectedLanguagePref = selectedLanguagePref,
          currency = currency,
          onOpenLanguagePicker = onOpenLanguagePicker,
          onSelectCurrency = onSelectCurrency,
        )
      }

      if (featuredRoute != null && uiState.searchQuery.isBlank() && uiState.selectedHubId == "all") {
        item {
          FeaturedRouteSpotlightCard(
            route = featuredRoute,
            lang = lang,
            currency = currency,
            onClick = { onOpenRoute(featuredRoute.id) },
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }
      }

      item {
        OutlinedTextField(
          value = uiState.searchQuery,
          onValueChange = onSearchChange,
          modifier =
            Modifier.fillMaxWidth().padding(horizontal = 16.dp).testTag("route_search_input"),
          singleLine = true,
          shape = MaterialTheme.shapes.medium,
          leadingIcon = {
            Icon(
              imageVector = Icons.Filled.Search,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
          },
          trailingIcon = {
            if (uiState.searchQuery.isNotEmpty()) {
              IconButton(onClick = { onSearchChange("") }) {
                Icon(
                  imageVector = Icons.Filled.Close,
                  contentDescription = if (lang == AppLanguage.TR) "Temizle" else "Clear",
                )
              }
            }
          },
          placeholder = {
            Text(
              text = UiStrings.searchPlaceholder(lang),
              style = MaterialTheme.typography.bodyMedium,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          },
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedContainerColor = MaterialTheme.colorScheme.surface,
              unfocusedContainerColor = MaterialTheme.colorScheme.surface,
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            ),
        )
      }

      item {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          item {
            val selected = uiState.selectedHubId == "all"
            FilterChip(
              selected = selected,
              onClick = { onSelectHub("all") },
              label = { Text(UiStrings.allAirports(lang)) },
              modifier = Modifier.testTag("hub_chip_all"),
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
          }
          items(TurkishTransitRepository.hubs, key = { it.id }) { hub ->
            val selected = uiState.selectedHubId == hub.id
            FilterChip(
              selected = selected,
              onClick = { onSelectHub(hub.id) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Filled.FlightLand,
                  contentDescription = null,
                  modifier = Modifier.size(16.dp),
                )
              },
              label = { Text("${hub.airportCode} · ${hub.cityName.get(lang)}") },
              modifier = Modifier.testTag("hub_chip_${hub.id}"),
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primary,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
          }
        }
      }

      item {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = UiStrings.routesCountLabel(uiState.filteredRoutes.size, lang),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
        }
      }

      if (uiState.filteredRoutes.isEmpty()) {
        item {
          Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            colors =
              CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
              ),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(24.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = null,
                modifier = Modifier.size(36.dp),
                tint = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = UiStrings.noRoutesFound(lang),
                style = MaterialTheme.typography.titleMedium,
              )
              Text(
                text =
                  if (lang == AppLanguage.TR) {
                    "Farklı bir ilçe (Pendik, Kadıköy, Taksim) veya havalimanı kodu (SAW, IST, AYT) deneyin."
                  } else {
                    "Try searching another district (Pendik, Kadıköy, Taksim) or airport code (SAW, IST, AYT)."
                  },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      } else {
        items(uiState.filteredRoutes, key = { it.id }) { route ->
          RouteSummaryCard(
            route = route,
            lang = lang,
            currency = currency,
            isFavorite = route.id in uiState.favoriteRouteIds,
            onToggleFavorite = { onToggleFavorite(route.id) },
            onClick = { onOpenRoute(route.id) },
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun HeroHeaderSection(
  lang: AppLanguage,
  selectedLanguagePref: AppLanguage,
  currency: Currency,
  onOpenLanguagePicker: () -> Unit,
  onSelectCurrency: (Currency) -> Unit,
) {
  Box(modifier = Modifier.fillMaxWidth().height(246.dp)) {
    Image(
      painter = painterResource(id = R.drawable.img_istanbul_hero_1797201457419),
      contentDescription = stringResource(R.string.cd_hero_banner),
      contentScale = ContentScale.Crop,
      modifier = Modifier.fillMaxSize(),
    )
    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(
            Brush.verticalGradient(
              colors =
                listOf(
                  Color.Black.copy(alpha = 0.55f),
                  Color(0xFF0A3240).copy(alpha = 0.78f),
                  Color(0xFF0A242E).copy(alpha = 0.92f),
                )
            )
          )
    )
    Column(
      modifier =
        Modifier.fillMaxSize()
          .statusBarsPadding()
          .padding(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          color = Color.White.copy(alpha = 0.16f),
          shape = CircleShape,
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.FlightLand,
              contentDescription = null,
              tint = Color(0xFFFFD180),
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = "YolRehber",
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
            )
          }
        }

        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            color = Color.White.copy(alpha = 0.18f),
            shape = CircleShape,
            modifier =
              Modifier.clip(CircleShape)
                .clickable(onClick = {
                  val next =
                    when (currency) {
                      Currency.TRY -> Currency.EUR
                      Currency.EUR -> Currency.USD
                      Currency.USD -> Currency.TRY
                    }
                  onSelectCurrency(next)
                })
                .minimumInteractiveComponentSize()
                .testTag("currency_toggle_button"),
          ) {
            Text(
              text = "${currency.code} ${currency.symbol}",
              style = MaterialTheme.typography.labelMedium,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            )
          }

          Surface(
            color = MaterialTheme.colorScheme.secondary,
            shape = CircleShape,
            modifier =
              Modifier.clip(CircleShape)
                .clickable(onClick = onOpenLanguagePicker)
                .minimumInteractiveComponentSize()
                .testTag("language_toggle_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Language,
                contentDescription = stringResource(R.string.cd_language_switch),
                tint = Color.White,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text =
                  if (selectedLanguagePref == AppLanguage.SYSTEM) "Auto (${lang.nativeLabel})"
                  else lang.nativeLabel,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
              )
            }
          }
        }
      }

      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = UiStrings.heroTitle(lang),
          style = MaterialTheme.typography.headlineSmall,
          color = Color.White,
        )
        Text(
          text = UiStrings.heroSubtitle(lang),
          style = MaterialTheme.typography.bodyMedium,
          color = Color.White.copy(alpha = 0.86f),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}

@Composable
private fun FeaturedRouteSpotlightCard(
  route: TouristRoute,
  lang: AppLanguage,
  currency: Currency,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    onClick = onClick,
    modifier = modifier.fillMaxWidth().testTag("featured_saw_pendik_card"),
    shape = MaterialTheme.shapes.large,
    colors =
      CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
      ),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Star,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.secondary,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text = UiStrings.featuredHeader(lang),
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.secondary,
          fontWeight = FontWeight.Bold,
        )
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Text(
          text = "${route.airportCode} (${route.airportName.get(lang)})",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onPrimaryContainer,
          modifier = Modifier.weight(1f, fill = false),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowForward,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text = route.destinationDistrict,
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.Bold,
        )
      }

      Text(
        text = UiStrings.featuredDesc(lang),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f),
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        ModePillBadge(
          icon = Icons.Filled.DirectionsSubway,
          text = "${route.metro.lineCode} · ${route.metro.durationMinutes} ${UiStrings.minutesShort(lang)}",
          tint = TransitColors.MetroPink,
          modifier = Modifier.weight(1f),
        )
        ModePillBadge(
          icon = Icons.Filled.DirectionsBus,
          text = "${route.bus.lines.first().code} · 25–35 ${UiStrings.minutesShort(lang)}",
          tint = TransitColors.BusCobalt,
          modifier = Modifier.weight(1f),
        )
        ModePillBadge(
          icon = Icons.Filled.LocalTaxi,
          text = formatRange(route.taxi.fareMinTry, route.taxi.fareMaxTry, currency),
          tint = TransitColors.TaxiAmber,
          modifier = Modifier.weight(1f),
        )
      }
    }
  }
}

@Composable
fun RouteSummaryCard(
  route: TouristRoute,
  lang: AppLanguage,
  currency: Currency,
  isFavorite: Boolean,
  onToggleFavorite: () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    onClick = onClick,
    modifier = modifier.fillMaxWidth().testTag("route_card_${route.id}"),
    shape = MaterialTheme.shapes.medium,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .border(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f),
            shape = MaterialTheme.shapes.medium,
          )
          .padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Row(
          modifier = Modifier.weight(1f),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(10.dp),
          ) {
            Text(
              text = route.airportCode,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onPrimary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = route.destinationName.get(lang),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = "${route.city} · ${route.airportName.get(lang)}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        IconButton(
          onClick = onToggleFavorite,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("fav_btn_${route.id}"),
        ) {
          Icon(
            imageVector =
              if (isFavorite) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
            contentDescription = stringResource(R.string.cd_favorite_button),
            tint =
              if (isFavorite) MaterialTheme.colorScheme.secondary
              else MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Hotel,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(15.dp),
        )
        Text(
          text = route.popularHotelsExample,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        val metroText =
          if (route.metro.available) {
            "${route.metro.lineCode} · ${route.metro.durationMinutes} ${UiStrings.minutesShort(lang)}\n${formatAmount(route.metro.fareTry, currency)}"
          } else {
            if (lang == AppLanguage.TR) "Metro yok\nOtobüs/Taksi" else "No Metro\nBus/Taxi"
          }
        val firstBus = route.bus.lines.first()
        val busText =
          "${firstBus.code}\n${firstBus.durationText.get(lang)}"
        val taxiText =
          "${route.taxi.durationNormal.get(lang)}\n${formatRange(route.taxi.fareMinTry, route.taxi.fareMaxTry, currency)}"

        MiniComparisonTile(
          icon = Icons.Filled.DirectionsSubway,
          title = UiStrings.metroRail(lang),
          subtitle = metroText,
          accent =
            if (route.metro.available) TransitColors.MetroPink
            else MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.weight(1f),
        )
        MiniComparisonTile(
          icon = Icons.Filled.DirectionsBus,
          title = UiStrings.busLabel(lang),
          subtitle = busText,
          accent = TransitColors.BusCobalt,
          modifier = Modifier.weight(1f),
        )
        MiniComparisonTile(
          icon = Icons.Filled.LocalTaxi,
          title = UiStrings.taxiLabel(lang),
          subtitle = taxiText,
          accent = TransitColors.TaxiAmber,
          modifier = Modifier.weight(1f),
        )
      }
    }
  }
}

@Composable
private fun ModePillBadge(
  icon: ImageVector,
  text: String,
  tint: Color,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
    shape = RoundedCornerShape(10.dp),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = tint,
        modifier = Modifier.size(14.dp),
      )
      Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun MiniComparisonTile(
  icon: ImageVector,
  title: String,
  subtitle: String,
  accent: Color,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
    shape = RoundedCornerShape(12.dp),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = accent,
          modifier = Modifier.size(14.dp),
        )
        Text(
          text = title,
          style = MaterialTheme.typography.labelSmall,
          color = accent,
          fontWeight = FontWeight.Bold,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
