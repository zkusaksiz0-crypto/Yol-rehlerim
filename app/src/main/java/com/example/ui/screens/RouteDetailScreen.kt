package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsSubway
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.AppLanguage
import com.example.data.BusLineDetail
import com.example.data.Currency
import com.example.data.ExchangeAndCardsData
import com.example.data.MetroOption
import com.example.data.TaxiOption
import com.example.data.TouristRoute
import com.example.data.TransitMode
import com.example.data.TransitStop
import com.example.data.UiStrings
import com.example.data.formatAmount
import com.example.data.formatRange
import com.example.ui.components.TransitCardGuideCard
import com.example.ui.theme.TransitColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteDetailScreen(
  route: TouristRoute,
  lang: AppLanguage,
  currency: Currency,
  selectedMode: TransitMode,
  isFavorite: Boolean,
  customHotelName: String,
  onSelectMode: (TransitMode) -> Unit,
  onUpdateHotelName: (String) -> Unit,
  onToggleFavorite: () -> Unit,
  onToggleLanguage: () -> Unit,
  onSpeakTurkish: (String) -> Unit,
  onBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var showDriverFullscreen by remember { mutableStateOf(false) }

  val personalizedDriverPhrase =
    remember(route.driverPhraseTr, customHotelName) {
      if (customHotelName.isBlank()) {
        route.driverPhraseTr
      } else {
        if (route.driverPhraseTr.contains("otelime", ignoreCase = true)) {
          route.driverPhraseTr.replace("otelime", "${customHotelName.trim()} oteline")
        } else {
          "${route.driverPhraseTr} (${customHotelName.trim()})"
        }
      }
    }

  if (showDriverFullscreen) {
    DriverFullscreenDialog(
      phraseTr = personalizedDriverPhrase,
      phraseEn = route.driverPhraseEn,
      lang = lang,
      onSpeak = { onSpeakTurkish(personalizedDriverPhrase) },
      onDismiss = { showDriverFullscreen = false },
    )
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = "${route.airportCode} → ${route.destinationDistrict}",
              style = MaterialTheme.typography.titleMedium,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = route.airportName.get(lang),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        },
        navigationIcon = {
          IconButton(
            onClick = onBack,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("detail_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = stringResource(R.string.cd_back_button),
            )
          }
        },
        actions = {
          IconButton(
            onClick = onToggleLanguage,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("detail_lang_btn"),
          ) {
            Icon(
              imageVector = Icons.Filled.Language,
              contentDescription = stringResource(R.string.cd_language_switch),
            )
          }
          IconButton(
            onClick = onToggleFavorite,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("detail_fav_btn"),
          ) {
            Icon(
              imageVector =
                if (isFavorite) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
              contentDescription = stringResource(R.string.cd_favorite_button),
              tint =
                if (isFavorite) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.onSurface,
            )
          }
        },
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
          ),
      )
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxSize().widthIn(max = 860.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        item { RouteBannerHeader(route = route, lang = lang) }

        item {
          ModeComparisonSelector(
            route = route,
            lang = lang,
            currency = currency,
            selectedMode = selectedMode,
            onSelectMode = onSelectMode,
          )
        }

        item {
          AnimatedContent(targetState = selectedMode, label = "transit_mode_content") { mode ->
            when (mode) {
              TransitMode.METRO ->
                MetroDetailSection(
                  metro = route.metro,
                  hubId = route.hubId,
                  lang = lang,
                  currency = currency,
                  onSwitchToBus = { onSelectMode(TransitMode.BUS) },
                )
              TransitMode.BUS ->
                BusDetailSection(
                  lines = route.bus.lines,
                  hubId = route.hubId,
                  generalTip = route.bus.generalTip.get(lang),
                  lang = lang,
                  currency = currency,
                )
              TransitMode.TAXI ->
                TaxiDetailSection(
                  taxi = route.taxi,
                  lang = lang,
                  currency = currency,
                )
            }
          }
        }

        item {
          ShowToDriverSection(
            driverPhraseTr = personalizedDriverPhrase,
            driverPhraseEn = route.driverPhraseEn,
            staffPhraseTr = route.transitStaffPhraseTr,
            staffPhraseEn = route.transitStaffPhraseEn,
            customHotelName = customHotelName,
            lang = lang,
            onUpdateHotelName = onUpdateHotelName,
            onSpeak = onSpeakTurkish,
            onOpenFullscreen = { showDriverFullscreen = true },
          )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
      }
    }
  }
}

@Composable
private fun RouteBannerHeader(route: TouristRoute, lang: AppLanguage) {
  Card(
    shape = MaterialTheme.shapes.large,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Box(modifier = Modifier.fillMaxWidth().height(150.dp)) {
      Image(
        painter = painterResource(id = R.drawable.img_airport_arrival_1797201457160),
        contentDescription = stringResource(R.string.cd_arrival_banner),
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),
      )
      Box(
        modifier =
          Modifier.fillMaxSize()
            .background(
              Brush.verticalGradient(
                listOf(
                  Color.Black.copy(alpha = 0.25f),
                  Color(0xFF0A2E3A).copy(alpha = 0.88f),
                )
              )
            )
      )
      Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
      ) {
        Surface(
          color = MaterialTheme.colorScheme.secondary,
          shape = RoundedCornerShape(8.dp),
        ) {
          Text(
            text = route.summaryBadge.get(lang),
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = route.destinationName.get(lang),
          style = MaterialTheme.typography.titleLarge,
          color = Color.White,
        )
        Text(
          text = route.popularHotelsExample,
          style = MaterialTheme.typography.bodySmall,
          color = Color.White.copy(alpha = 0.82f),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}

@Composable
private fun ModeComparisonSelector(
  route: TouristRoute,
  lang: AppLanguage,
  currency: Currency,
  selectedMode: TransitMode,
  onSelectMode: (TransitMode) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    Text(
      text = UiStrings.compareTransport(lang),
      style = MaterialTheme.typography.titleMedium,
    )
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      ModeSelectCard(
        icon = Icons.Filled.DirectionsSubway,
        title = "Metro",
        duration =
          if (route.metro.available)
            "${route.metro.durationMinutes} ${UiStrings.minutesShort(lang)}"
          else "—",
        price =
          if (route.metro.available) formatAmount(route.metro.fareTry, currency) else "—",
        accentColor = TransitColors.MetroPink,
        isSelected = selectedMode == TransitMode.METRO,
        onClick = { onSelectMode(TransitMode.METRO) },
        modifier = Modifier.weight(1f).testTag("mode_tab_metro"),
      )

      val bus = route.bus.lines.first()
      ModeSelectCard(
        icon = Icons.Filled.DirectionsBus,
        title = UiStrings.busLabel(lang),
        duration = bus.durationText.get(lang).replace("dakika", "dk").replace("minutes", "min"),
        price = formatAmount(bus.fareTry, currency),
        accentColor = TransitColors.BusCobalt,
        isSelected = selectedMode == TransitMode.BUS,
        onClick = { onSelectMode(TransitMode.BUS) },
        modifier = Modifier.weight(1f).testTag("mode_tab_bus"),
      )

      ModeSelectCard(
        icon = Icons.Filled.LocalTaxi,
        title = UiStrings.taxiLabel(lang),
        duration =
          route.taxi.durationNormal
            .get(lang)
            .replace("dakika", "dk")
            .replace("minutes", "min"),
        price = formatRange(route.taxi.fareMinTry, route.taxi.fareMaxTry, currency),
        accentColor = TransitColors.TaxiAmber,
        isSelected = selectedMode == TransitMode.TAXI,
        onClick = { onSelectMode(TransitMode.TAXI) },
        modifier = Modifier.weight(1f).testTag("mode_tab_taxi"),
      )
    }
  }
}

@Composable
private fun ModeSelectCard(
  icon: ImageVector,
  title: String,
  duration: String,
  price: String,
  accentColor: Color,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val bg =
    if (isSelected) accentColor.copy(alpha = 0.12f)
    else MaterialTheme.colorScheme.surface
  val borderColor =
    if (isSelected) accentColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)

  Surface(
    modifier =
      modifier
        .clip(MaterialTheme.shapes.medium)
        .border(width = if (isSelected) 2.dp else 1.dp, color = borderColor, shape = MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .minimumInteractiveComponentSize(),
    color = bg,
    shape = MaterialTheme.shapes.medium,
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = accentColor,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          color = if (isSelected) accentColor else MaterialTheme.colorScheme.onSurface,
        )
      }
      Text(
        text = duration,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      Text(
        text = price,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun MetroDetailSection(
  metro: MetroOption,
  hubId: String,
  lang: AppLanguage,
  currency: Currency,
  onSwitchToBus: () -> Unit,
) {
  if (!metro.available) {
    Card(
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
      shape = MaterialTheme.shapes.medium,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Info,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
          )
          Text(
            text = metro.lineName.get(lang),
            style = MaterialTheme.typography.titleMedium,
          )
        }
        Text(
          text = metro.cardPurchaseNote.get(lang),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Button(onClick = onSwitchToBus) {
          Text(
            if (lang == AppLanguage.TR) "Otobüs Seçeneklerini Gör"
            else "View Bus Options"
          )
        }
      }
    }
    return
  }

  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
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
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(color = TransitColors.MetroPink, shape = RoundedCornerShape(8.dp)) {
            Text(
              text = metro.lineCode,
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            )
          }
          Text(
            text = metro.lineName.get(lang),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f),
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          InfoMetricBox(
            icon = Icons.Filled.Schedule,
            label = if (lang == AppLanguage.TR) "Yolculuk Süresi" else "Duration",
            value = "${metro.durationMinutes} ${if (lang == AppLanguage.TR) "dakika" else "minutes"}",
            modifier = Modifier.weight(1f),
          )
          InfoMetricBox(
            icon = Icons.Filled.CreditCard,
            label = if (lang == AppLanguage.TR) "Tek Biniş Ücreti" else "Ticket Fare",
            value = formatAmount(metro.fareTry, currency),
            modifier = Modifier.weight(1f),
          )
        }

        Text(
          text =
            "${if (lang == AppLanguage.TR) "Sıklık:" else "Frequency:"} ${metro.frequency.get(lang)}  •  ${metro.operatingHours.get(lang)}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Surface(
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
          shape = MaterialTheme.shapes.small,
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(18.dp),
            )
            Column {
              Text(
                text = UiStrings.boardingAtAirport(lang),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = metro.boardingPoint.get(lang),
                style = MaterialTheme.typography.bodyMedium,
              )
            }
          }
        }
      }
    }

    // Requirements Card: "Metroyla gitmek için ne gerekli?"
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
            tint = TransitColors.MetroPink,
          )
          Text(
            text = UiStrings.whatYouNeedMetro(lang),
            style = MaterialTheme.typography.titleMedium,
          )
        }
        Text(
          text = metro.cardPurchaseNote.get(lang),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        metro.requirements.forEach { req ->
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Icon(
              imageVector = Icons.Filled.CheckCircle,
              contentDescription = null,
              tint = TransitColors.GetOffGreen,
              modifier = Modifier.size(17.dp).padding(top = 2.dp),
            )
            Text(
              text = req.get(lang),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    TransitCardGuideCard(
      cardInfo = ExchangeAndCardsData.getTransitCardForHubOrArea(hubId),
      lang = lang,
    )

    // Station Timeline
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
          text =
            if (lang == AppLanguage.TR) "Durak Sırası ve İneceğiniz Durak"
            else "Stations & Where to Get Off",
          style = MaterialTheme.typography.titleMedium,
        )
        StopsTimeline(stops = metro.stops, lang = lang, lineColor = TransitColors.MetroPink)

        Surface(
          color = TransitColors.GetOffGreenSoft,
          shape = MaterialTheme.shapes.small,
        ) {
          Text(
            text = metro.hotelArrivalTip.get(lang),
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF0E452A),
            modifier = Modifier.padding(12.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun BusDetailSection(
  lines: List<BusLineDetail>,
  hubId: String,
  generalTip: String,
  lang: AppLanguage,
  currency: Currency,
) {
  Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
    Surface(
      color = TransitColors.BusCobaltSoft,
      shape = MaterialTheme.shapes.medium,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Row(
        modifier = Modifier.padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = null,
          tint = TransitColors.BusCobalt,
        )
        Text(
          text = generalTip,
          style = MaterialTheme.typography.bodyMedium,
          color = Color(0xFF0D3566),
        )
      }
    }

    TransitCardGuideCard(
      cardInfo = ExchangeAndCardsData.getTransitCardForHubOrArea(hubId),
      lang = lang,
    )

    lines.forEach { bus ->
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
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Surface(color = TransitColors.BusCobalt, shape = RoundedCornerShape(8.dp)) {
              Text(
                text = bus.code,
                style = MaterialTheme.typography.labelLarge,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              )
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = bus.routeTitle.get(lang),
                style = MaterialTheme.typography.titleMedium,
              )
              Text(
                text = bus.operator,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            InfoMetricBox(
              icon = Icons.Filled.Schedule,
              label = if (lang == AppLanguage.TR) "Süre" else "Duration",
              value = bus.durationText.get(lang),
              modifier = Modifier.weight(1f),
            )
            InfoMetricBox(
              icon = Icons.Filled.CreditCard,
              label = if (lang == AppLanguage.TR) "Ücret" else "Fare",
              value = formatAmount(bus.fareTry, currency),
              modifier = Modifier.weight(1f),
            )
          }

          Text(
            text =
              "${if (lang == AppLanguage.TR) "Biniş Yeri:" else "Boarding:"} ${bus.boardingPlatform.get(lang)}",
            style = MaterialTheme.typography.bodyMedium,
          )
          Text(
            text =
              "${if (lang == AppLanguage.TR) "Sıklık:" else "Frequency:"} ${bus.frequencyText.get(lang)}  •  ${bus.cardRequirement.get(lang)}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

          Text(
            text =
              if (lang == AppLanguage.TR) "Güzergâh ve İneceğiniz Duraklar"
              else "Stops & Where to Get Off",
            style = MaterialTheme.typography.labelLarge,
            color = TransitColors.BusCobalt,
          )
          StopsTimeline(stops = bus.keyStops, lang = lang, lineColor = TransitColors.BusCobalt)
        }
      }
    }
  }
}

@Composable
private fun TaxiDetailSection(
  taxi: TaxiOption,
  lang: AppLanguage,
  currency: Currency,
) {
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
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Surface(color = TransitColors.TaxiAmber, shape = RoundedCornerShape(8.dp)) {
          Icon(
            imageVector = Icons.Filled.LocalTaxi,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.padding(6.dp).size(18.dp),
          )
        }
        Column {
          Text(
            text =
              if (lang == AppLanguage.TR) "Taksi Süresi ve Ortalama Ücret"
              else "Taxi Duration & Average Fare",
            style = MaterialTheme.typography.titleMedium,
          )
          Text(
            text = "${taxi.distanceKm} km",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      Surface(
        color = TransitColors.TaxiAmberSoft,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text =
              if (lang == AppLanguage.TR) "Ortalama Taksimetre Ücreti"
              else "Estimated Metered Fare",
            style = MaterialTheme.typography.labelMedium,
            color = Color(0xFF78350F),
          )
          Text(
            text = formatRange(taxi.fareMinTry, taxi.fareMaxTry, currency),
            style = MaterialTheme.typography.headlineSmall,
            color = Color(0xFF78350F),
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = taxi.tollNotes.get(lang),
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF78350F).copy(alpha = 0.9f),
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        InfoMetricBox(
          icon = Icons.Filled.Schedule,
          label = if (lang == AppLanguage.TR) "Normal Trafik" else "Normal Traffic",
          value = taxi.durationNormal.get(lang),
          modifier = Modifier.weight(1f),
        )
        InfoMetricBox(
          icon = Icons.Filled.Schedule,
          label = if (lang == AppLanguage.TR) "Yoğun Saat" else "Rush Hour",
          value = taxi.durationRushHour.get(lang),
          modifier = Modifier.weight(1f),
        )
      }

      Text(
        text =
          "${if (lang == AppLanguage.TR) "Taksi Biniş Noktası:" else "Pickup Location:"} ${taxi.pickupLocation.get(lang)}",
        style = MaterialTheme.typography.bodyMedium,
      )

      HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Shield,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text =
            if (lang == AppLanguage.TR) "Turistler İçin Taksi İpuçları"
            else "Tourist Taxi Safety Tips",
          style = MaterialTheme.typography.titleSmall,
        )
      }
      taxi.safetyTips.forEach { tip ->
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.Top,
        ) {
          Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = TransitColors.GetOffGreen,
            modifier = Modifier.size(16.dp).padding(top = 2.dp),
          )
          Text(
            text = tip.get(lang),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
  }
}

@Composable
private fun StopsTimeline(
  stops: List<TransitStop>,
  lang: AppLanguage,
  lineColor: Color,
) {
  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    stops.forEachIndexed { index, stop ->
      val dotColor =
        when {
          stop.isDestinationGetOff -> TransitColors.GetOffGreen
          stop.isTransfer -> TransitColors.TaxiAmber
          stop.isBoarding -> lineColor
          else -> MaterialTheme.colorScheme.outline
        }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.width(18.dp),
        ) {
          Spacer(modifier = Modifier.height(4.dp))
          Box(
            modifier =
              Modifier.size(if (stop.isDestinationGetOff || stop.isBoarding) 12.dp else 9.dp)
                .clip(CircleShape)
                .background(dotColor)
          )
          if (index < stops.lastIndex) {
            Box(
              modifier =
                Modifier.width(2.dp)
                  .height(if (stop.note != null) 34.dp else 20.dp)
                  .background(lineColor.copy(alpha = 0.3f))
            )
          }
        }
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = stop.name,
              style =
                if (stop.isDestinationGetOff || stop.isBoarding)
                  MaterialTheme.typography.titleSmall
                else MaterialTheme.typography.bodyMedium,
              color =
                if (stop.isDestinationGetOff) TransitColors.GetOffGreen
                else MaterialTheme.colorScheme.onSurface,
            )
            if (stop.isDestinationGetOff) {
              Surface(
                color = TransitColors.GetOffGreenSoft,
                shape = RoundedCornerShape(6.dp),
              ) {
                Text(
                  text = UiStrings.getOffBadge(lang),
                  style = MaterialTheme.typography.labelSmall,
                  color = TransitColors.GetOffGreen,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                )
              }
            } else if (stop.isTransfer) {
              Surface(
                color = TransitColors.TaxiAmberSoft,
                shape = RoundedCornerShape(6.dp),
              ) {
                Text(
                  text = UiStrings.transferBadge(lang),
                  style = MaterialTheme.typography.labelSmall,
                  color = Color(0xFF92400E),
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                )
              }
            }
          }
          if (stop.note != null) {
            Text(
              text = stop.note.get(lang),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun InfoMetricBox(
  icon: ImageVector,
  label: String,
  value: String,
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
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(14.dp),
        )
        Text(
          text = label,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
      Text(
        text = value,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}

@Composable
private fun ShowToDriverSection(
  driverPhraseTr: String,
  driverPhraseEn: String,
  staffPhraseTr: String,
  staffPhraseEn: String,
  customHotelName: String,
  lang: AppLanguage,
  onUpdateHotelName: (String) -> Unit,
  onSpeak: (String) -> Unit,
  onOpenFullscreen: () -> Unit,
) {
  Card(
    colors =
      CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
      ),
    shape = MaterialTheme.shapes.large,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Text(
        text = UiStrings.showToDriverHeader(lang),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
      )

      OutlinedTextField(
        value = customHotelName,
        onValueChange = onUpdateHotelName,
        singleLine = true,
        modifier = Modifier.fillMaxWidth().testTag("custom_hotel_input"),
        label = {
          Text(
            if (lang == AppLanguage.TR) "Otel Adınızı Yazın (İsteğe bağlı)"
            else "Enter Your Hotel Name (Optional)"
          )
        },
        placeholder = { Text("e.g. Divan İstanbul Asia / Green Park") },
      )

      Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text =
              if (lang == AppLanguage.TR) "Taksi Şoförüne:"
              else "For Taxi Driver (Turkish):",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary,
          )
          Text(
            text = driverPhraseTr,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = driverPhraseEn,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Button(
              onClick = { onSpeak(driverPhraseTr) },
              modifier = Modifier.weight(1f).testTag("speak_driver_btn"),
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primary,
                ),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = stringResource(R.string.cd_speak_phrase),
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(UiStrings.speakTurkishBtn(lang))
            }
            OutlinedButton(
              onClick = onOpenFullscreen,
              modifier = Modifier.testTag("fullscreen_driver_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Fullscreen,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(UiStrings.fullScreenBtn(lang))
            }
          }
        }
      }

      Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text =
                if (lang == AppLanguage.TR) "Otobüs / Metro Görevlisine:"
                else "For Bus / Metro Staff:",
              style = MaterialTheme.typography.labelMedium,
              color = TransitColors.BusCobalt,
            )
            Text(text = staffPhraseTr, style = MaterialTheme.typography.bodyLarge)
            Text(
              text = staffPhraseEn,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          IconButton(
            onClick = { onSpeak(staffPhraseTr) },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("speak_staff_btn"),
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

@Composable
private fun DriverFullscreenDialog(
  phraseTr: String,
  phraseEn: String,
  lang: AppLanguage,
  onSpeak: () -> Unit,
  onDismiss: () -> Unit,
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = MaterialTheme.shapes.extraLarge,
      color = MaterialTheme.colorScheme.primary,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Text(
          text = if (lang == AppLanguage.TR) "ŞOFÖRE GÖSTERİN" else "SHOW TO DRIVER",
          style = MaterialTheme.typography.labelLarge,
          color = Color(0xFFFFD180),
        )
        Text(
          text = phraseTr,
          style = MaterialTheme.typography.headlineMedium,
          color = Color.White,
          textAlign = TextAlign.Center,
        )
        Text(
          text = phraseEn,
          style = MaterialTheme.typography.bodyMedium,
          color = Color.White.copy(alpha = 0.8f),
          textAlign = TextAlign.Center,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          Button(
            onClick = onSpeak,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
              ),
          ) {
            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text(if (lang == AppLanguage.TR) "Seslendir" else "Speak")
          }
          OutlinedButton(
            onClick = onDismiss,
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
          ) {
            Text(if (lang == AppLanguage.TR) "Kapat" else "Close")
          }
        }
      }
    }
  }
}
