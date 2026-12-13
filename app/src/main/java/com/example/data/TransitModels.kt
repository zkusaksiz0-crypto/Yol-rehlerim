package com.example.data

import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.util.Locale

enum class AppLanguage(val code: String, val nativeLabel: String) {
  SYSTEM("system", "Auto"),
  TR("tr", "Türkçe"),
  EN("en", "English"),
  DE("de", "Deutsch"),
  ZH("zh", "中文"),
  AR("ar", "العربية"),
  RU("ru", "Русский"),
  FR("fr", "Français");

  companion object {
    fun fromCode(code: String?): AppLanguage =
      entries.find { it.code == code } ?: SYSTEM

    fun fromSystemLocale(locale: Locale = Locale.getDefault()): AppLanguage {
      return when (locale.language.lowercase()) {
        "tr" -> TR
        "de" -> DE
        "zh" -> ZH
        "ar" -> AR
        "ru" -> RU
        "fr" -> FR
        else -> EN
      }
    }
  }
}

enum class Currency(val symbol: String, val code: String, val unitsPerTry: Double) {
  TRY("₺", "TRY", 1.0),
  EUR("€", "EUR", 0.026),
  USD("$", "USD", 0.028),
}

enum class TransitMode {
  METRO,
  BUS,
  TAXI,
}

data class LocalizedText(
  val tr: String,
  val en: String,
  val de: String? = null,
  val zh: String? = null,
  val ar: String? = null,
  val ru: String? = null,
  val fr: String? = null,
) {
  fun get(language: AppLanguage, systemLocale: Locale = Locale.getDefault()): String {
    val resolved =
      if (language == AppLanguage.SYSTEM) AppLanguage.fromSystemLocale(systemLocale) else language
    return when (resolved) {
      AppLanguage.TR -> tr
      AppLanguage.EN -> en
      AppLanguage.DE -> de ?: en
      AppLanguage.ZH -> zh ?: en
      AppLanguage.AR -> ar ?: en
      AppLanguage.RU -> ru ?: en
      AppLanguage.FR -> fr ?: en
      AppLanguage.SYSTEM -> en
    }
  }
}

data class CityHub(
  val id: String,
  val cityName: LocalizedText,
  val airportCode: String,
  val airportName: LocalizedText,
  val transitCardName: String,
)

data class TransitStop(
  val name: String,
  val note: LocalizedText? = null,
  val isBoarding: Boolean = false,
  val isTransfer: Boolean = false,
  val isDestinationGetOff: Boolean = false,
)

data class MetroOption(
  val available: Boolean,
  val lineCode: String,
  val lineName: LocalizedText,
  val durationMinutes: String,
  val fareTry: Int,
  val cardPurchaseNote: LocalizedText,
  val frequency: LocalizedText,
  val operatingHours: LocalizedText,
  val boardingPoint: LocalizedText,
  val requirements: List<LocalizedText>,
  val stops: List<TransitStop>,
  val hotelArrivalTip: LocalizedText,
)

data class BusLineDetail(
  val code: String,
  val operator: String,
  val routeTitle: LocalizedText,
  val boardingPlatform: LocalizedText,
  val durationText: LocalizedText,
  val frequencyText: LocalizedText,
  val fareTry: Int,
  val cardRequirement: LocalizedText,
  val keyStops: List<TransitStop>,
)

data class BusOption(
  val lines: List<BusLineDetail>,
  val generalTip: LocalizedText,
)

data class TaxiOption(
  val distanceKm: Double,
  val durationNormal: LocalizedText,
  val durationRushHour: LocalizedText,
  val fareMinTry: Int,
  val fareMaxTry: Int,
  val pickupLocation: LocalizedText,
  val tollNotes: LocalizedText,
  val safetyTips: List<LocalizedText>,
)

data class TouristRoute(
  val id: String,
  val hubId: String,
  val city: String,
  val airportCode: String,
  val airportName: LocalizedText,
  val destinationName: LocalizedText,
  val destinationDistrict: String,
  val popularHotelsExample: String,
  val summaryBadge: LocalizedText,
  val metro: MetroOption,
  val bus: BusOption,
  val taxi: TaxiOption,
  val driverPhraseTr: String,
  val driverPhraseEn: String,
  val transitStaffPhraseTr: String,
  val transitStaffPhraseEn: String,
)

data class CityTaxiTariff(
  val cityId: String,
  val cityName: LocalizedText,
  val openingFeeTry: Double,
  val perKmTry: Double,
  val minimumFareTry: Double,
  val turquoiseMultiplier: Double = 1.15,
  val bridgeOrTunnelOptions: List<Pair<LocalizedText, Int>> = emptyList(),
)

data class ChecklistItem(
  val id: String,
  val title: LocalizedText,
  val description: LocalizedText,
)

enum class VenueCategory {
  ALL,
  DINING,
  CAFE,
  LEISURE,
}

data class HotelArea(
  val id: String,
  val city: String,
  val name: LocalizedText,
  val landmarkAnchor: LocalizedText,
)

data class NearbyVenue(
  val id: String,
  val areaId: String,
  val name: String,
  val category: VenueCategory,
  val distanceKm: Double,
  val walkMinutes: Int,
  val priceTier: String,
  val description: LocalizedText,
  val walkingTip: LocalizedText,
  val askLocalPhraseTr: String,
  val trustCheckNote: LocalizedText? = null,
  val firstMealTip: LocalizedText? = null,
  val searchQueryForPlatforms: String? = null,
)

data class DistrictTrip(
  val id: String,
  val fromAreaId: String,
  val toDistrictName: LocalizedText,
  val popularSpots: String,
  val easiestWayBadge: LocalizedText,
  val recommendedTransitSummary: LocalizedText,
  val transitDuration: LocalizedText,
  val transitFareTry: Int,
  val transitLineBadges: List<String>,
  val boardingStop: String,
  val getOffStop: String,
  val transferNote: LocalizedText?,
  val busAlternative: LocalizedText,
  val taxiDuration: LocalizedText,
  val taxiFareMinTry: Int,
  val taxiFareMaxTry: Int,
  val driverPhraseTr: String,
)

data class CityTransitCardInfo(
  val cityKey: String,
  val cityLabel: LocalizedText,
  val cardName: String,
  val howToObtain: LocalizedText,
  val digitalAppName: String,
  val digitalFeatures: LocalizedText,
  val playStorePackageId: String,
  val cardApproxCostTry: Int,
) {
  val playStoreUrl: String
    get() = "https://play.google.com/store/apps/details?id=$playStorePackageId"
}

data class ExchangeBureauInfo(
  val id: String,
  val areaId: String,
  val name: String,
  val districtNote: LocalizedText,
  val weekdayHours: LocalizedText,
  val saturdayHours: LocalizedText,
  val sundayHours: LocalizedText,
  val is24Hours: Boolean = false,
  val commissionTip: LocalizedText,
  val mapsQuery: String,
)

data class CurrencyRateItem(
  val code: String,
  val symbol: String,
  val name: LocalizedText,
  val tryPerOneUnit: Double,
)

sealed interface LiveFxState {
  data object Loading : LiveFxState
  data class Success(
    val sourceName: String,
    val lastUpdatedLabel: String,
    val rates: List<CurrencyRateItem>,
  ) : LiveFxState
  data class Error(val reason: String) : LiveFxState
}

private fun encodeQuery(value: String): String =
  URLEncoder.encode(value, StandardCharsets.UTF_8.name())

fun buildYemeksepetiLookupUrl(query: String): String =
  "https://www.google.com/search?q=" + encodeQuery("yemeksepeti $query")

fun buildGetirLookupUrl(query: String): String =
  "https://www.google.com/search?q=" + encodeQuery("getir yemek $query")

fun buildGoogleMapsLookupUrl(query: String): String =
  "https://www.google.com/maps/search/?api=1&query=" + encodeQuery(query)

fun formatAmount(amountTry: Int, currency: Currency): String {
  return when (currency) {
    Currency.TRY -> "$amountTry ₺"
    Currency.EUR -> {
      val converted = (amountTry * currency.unitsPerTry).toInt().coerceAtLeast(1)
      "~€$converted ($amountTry ₺)"
    }
    Currency.USD -> {
      val converted = (amountTry * currency.unitsPerTry).toInt().coerceAtLeast(1)
      "~$$converted ($amountTry ₺)"
    }
  }
}

fun formatRange(minTry: Int, maxTry: Int, currency: Currency): String {
  return when (currency) {
    Currency.TRY -> "$minTry – $maxTry ₺"
    Currency.EUR -> {
      val minE = (minTry * currency.unitsPerTry).toInt().coerceAtLeast(1)
      val maxE = (maxTry * currency.unitsPerTry).toInt().coerceAtLeast(minE)
      "€$minE – €$maxE ($minTry–$maxTry ₺)"
    }
    Currency.USD -> {
      val minU = (minTry * currency.unitsPerTry).toInt().coerceAtLeast(1)
      val maxU = (maxTry * currency.unitsPerTry).toInt().coerceAtLeast(minU)
      "$$minU – $$maxU ($minTry–$maxTry ₺)"
    }
  }
}
