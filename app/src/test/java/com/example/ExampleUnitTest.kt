package com.example

import com.example.data.AppLanguage
import com.example.data.Currency
import com.example.data.ExchangeAndCardsData
import com.example.data.LiveExchangeRateService
import com.example.data.NearbyAndTripsData
import com.example.data.TurkishTransitRepository
import com.example.data.UiStrings
import com.example.data.VenueCategory
import com.example.data.buildGetirLookupUrl
import com.example.data.buildGoogleMapsLookupUrl
import com.example.data.buildYemeksepetiLookupUrl
import com.example.data.formatRange
import com.example.ui.TaxiCalculatorState
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun sawPendikRoute_hasDetailedMetroBusAndTaxi() {
    val route = TurkishTransitRepository.getRouteById("saw_pendik")
    assertNotNull(route)
    route!!
    assertTrue(route.metro.available)
    assertEquals("M4", route.metro.lineCode)
    assertTrue(route.metro.stops.any { it.isDestinationGetOff })
    assertTrue(route.bus.lines.any { it.code == "MR60" })
    assertTrue(route.bus.lines.any { it.code == "E-9" })
    assertTrue(route.taxi.fareMinTry in 350..500)
  }

  @Test
  fun taxiCalculator_increasesWithRushHourAndTolls() {
    val base = TaxiCalculatorState(selectedCityId = "istanbul", distanceKm = 11.5f)
    val rush = base.copy(isRushHour = true)
    val withTunnel = base.copy(selectedTollIndex = 2)

    val (baseMin, baseMax) = base.estimatedRangeTry()
    val (rushMin, rushMax) = rush.estimatedRangeTry()
    val (tunnelMin, _) = withTunnel.estimatedRangeTry()

    assertTrue(rushMin > baseMin)
    assertTrue(rushMax > baseMax)
    assertTrue(tunnelMin > baseMin)
    assertTrue(formatRange(baseMin, baseMax, Currency.TRY).contains("₺"))
  }

  @Test
  fun nearbyVenuesAndDistrictTrips_coverPendikToKadikoyAndWalkableRadius() {
    val pendikVenues = NearbyAndTripsData.getVenuesForArea("pendik", VenueCategory.ALL)
    assertTrue(pendikVenues.isNotEmpty())
    assertTrue(pendikVenues.all { it.distanceKm <= 1.5 })
    val dining = pendikVenues.filter { it.category == VenueCategory.DINING }
    assertTrue(dining.all { it.trustCheckNote != null && it.firstMealTip != null })

    val pendikTrips = NearbyAndTripsData.getTripsFromArea("pendik")
    val kadikoyTrip = pendikTrips.find { it.id == "pendik_to_kadikoy" }
    assertNotNull(kadikoyTrip)
    assertTrue(kadikoyTrip!!.transitLineBadges.contains("M4 Metro"))
  }

  @Test
  fun systemLocaleResolution_matchesPhoneLanguageAndUiStrings() {
    assertEquals(AppLanguage.ZH, AppLanguage.fromSystemLocale(Locale.SIMPLIFIED_CHINESE))
    assertEquals(AppLanguage.DE, AppLanguage.fromSystemLocale(Locale.GERMAN))
    assertEquals(AppLanguage.TR, AppLanguage.fromSystemLocale(Locale.forLanguageTag("tr-TR")))
    assertEquals(AppLanguage.EN, AppLanguage.fromSystemLocale(Locale.US))

    assertEquals("周边", UiStrings.tabNearby(AppLanguage.ZH))
    assertEquals("In der Nähe", UiStrings.tabNearby(AppLanguage.DE))
    assertEquals("Çevrem", UiStrings.tabNearby(AppLanguage.TR))
  }

  @Test
  fun platformLookupUrls_targetRealServices() {
    assertTrue(buildYemeksepetiLookupUrl("Pendik Marina").contains("yemeksepeti"))
    assertTrue(buildGetirLookupUrl("Pendik Marina").contains("getir"))
    assertTrue(buildGoogleMapsLookupUrl("Pendik Marina").contains("google.com/maps"))
  }

  @Test
  fun fxParsers_computeTryRatesCorrectly() {
    val openErSample =
      """
      {"result":"success","time_last_update_utc":"Sun, 13 Dec 2026 00:00:01 +0000","base_code":"TRY","rates":{"USD":0.025,"EUR":0.020}}
      """.trimIndent()
    val parsed = LiveExchangeRateService.parseOpenErApiResponse(openErSample)
    assertNotNull(parsed)
    val usd = parsed!!.rates.find { it.code == "USD" }
    val eur = parsed.rates.find { it.code == "EUR" }
    assertEquals(40.0, usd!!.tryPerOneUnit, 0.01)
    assertEquals(50.0, eur!!.tryPerOneUnit, 0.01)

    val frankfurterSample =
      """{"amount":1.0,"base":"TRY","date":"2026-12-11","rates":{"USD":0.028}}"""
    val parsedFallback = LiveExchangeRateService.parseFrankfurterResponse(frankfurterSample)
    assertNotNull(parsedFallback)
    assertEquals(1.0 / 0.028, parsedFallback!!.rates.first().tryPerOneUnit, 0.05)
  }

  @Test
  fun transitCardsAndExchangeBureaus_coverPendikAndAllCities() {
    val istanbulCard = ExchangeAndCardsData.getTransitCardForHubOrArea("ist_saw")
    assertEquals("İstanbulkart", istanbulCard.cardName)
    assertEquals(
      "https://play.google.com/store/apps/details?id=com.belbim.istanbulkart",
      istanbulCard.playStoreUrl,
    )
    assertTrue(ExchangeAndCardsData.transitCards.all { it.playStoreUrl.startsWith("https://play.google.com/store/apps/details?id=") })

    val pendikBureaus = ExchangeAndCardsData.getBureausForArea("pendik")
    assertTrue(pendikBureaus.size >= 2)
    assertTrue(pendikBureaus.any { it.is24Hours })
  }
}
