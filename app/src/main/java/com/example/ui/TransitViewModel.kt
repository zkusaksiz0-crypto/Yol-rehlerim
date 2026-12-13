package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppLanguage
import com.example.data.Currency
import com.example.data.DistrictTrip
import com.example.data.ExchangeAndCardsData
import com.example.data.ExchangeBureauInfo
import com.example.data.LiveExchangeRateService
import com.example.data.LiveFxState
import com.example.data.NearbyAndTripsData
import com.example.data.NearbyVenue
import com.example.data.TransitMode
import com.example.data.TouristRoute
import com.example.data.TurkishTransitRepository
import com.example.data.UserPreferencesStore
import com.example.data.VenueCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TaxiCalculatorState(
  val selectedCityId: String = "istanbul",
  val distanceKm: Float = 11.5f,
  val isRushHour: Boolean = false,
  val isTurquoiseTaxi: Boolean = false,
  val selectedTollIndex: Int = 0,
) {
  fun estimatedRangeTry(): Pair<Int, Int> {
    val tariff =
      TurkishTransitRepository.cityTaxiTariffs.find { it.cityId == selectedCityId }
        ?: TurkishTransitRepository.cityTaxiTariffs.first()
    val multiplier = if (isTurquoiseTaxi) tariff.turquoiseMultiplier else 1.0
    val toll = tariff.bridgeOrTunnelOptions.getOrNull(selectedTollIndex)?.second ?: 0
    val rawBase = (tariff.openingFeeTry + distanceKm * tariff.perKmTry) * multiplier
    val baseFare = maxOf(rawBase, tariff.minimumFareTry * multiplier)
    val trafficMinFactor = if (isRushHour) 1.15 else 0.95
    val trafficMaxFactor = if (isRushHour) 1.38 else 1.15
    val minTotal = (baseFare * trafficMinFactor).toInt() + toll
    val maxTotal = (baseFare * trafficMaxFactor).toInt() + toll
    return minTotal to maxTotal
  }
}

data class TransitUiState(
  val language: AppLanguage = AppLanguage.SYSTEM,
  val currency: Currency = Currency.TRY,
  val selectedHubId: String = "all",
  val searchQuery: String = "",
  val filteredRoutes: List<TouristRoute> = TurkishTransitRepository.routes,
  val favoriteRouteIds: Set<String> = emptySet(),
  val completedChecklistIds: Set<String> = emptySet(),
  val selectedTransitMode: TransitMode = TransitMode.METRO,
  val customHotelName: String = "",
  val taxiCalculator: TaxiCalculatorState = TaxiCalculatorState(),
  val selectedHotelAreaId: String = "pendik",
  val selectedVenueCategory: VenueCategory = VenueCategory.ALL,
  val nearbyVenues: List<NearbyVenue> =
    NearbyAndTripsData.getVenuesForArea("pendik", VenueCategory.ALL),
  val districtTrips: List<DistrictTrip> = NearbyAndTripsData.getTripsFromArea("pendik"),
  val exchangeBureaus: List<ExchangeBureauInfo> = ExchangeAndCardsData.getBureausForArea("pendik"),
  val liveFxState: LiveFxState = LiveFxState.Loading,
)

class TransitViewModel(application: Application) : AndroidViewModel(application) {

  private val prefsStore = UserPreferencesStore(application)

  private val selectedHubId = MutableStateFlow("all")
  private val searchQuery = MutableStateFlow("")
  private val selectedTransitMode = MutableStateFlow(TransitMode.METRO)
  private val customHotelName = MutableStateFlow("")
  private val taxiCalculator = MutableStateFlow(TaxiCalculatorState())
  private val selectedVenueCategory = MutableStateFlow(VenueCategory.ALL)
  private val liveFxState = MutableStateFlow<LiveFxState>(LiveFxState.Loading)

  init {
    refreshExchangeRates()
  }

  private val filterState =
    combine(
      selectedHubId,
      searchQuery,
      selectedTransitMode,
      customHotelName,
      taxiCalculator,
      selectedVenueCategory,
    ) { values ->
      FilterPayload(
        hubId = values[0] as String,
        query = values[1] as String,
        mode = values[2] as TransitMode,
        hotel = values[3] as String,
        calc = values[4] as TaxiCalculatorState,
        venueCategory = values[5] as VenueCategory,
      )
    }

  val uiState: StateFlow<TransitUiState> =
    combine(prefsStore.userPrefs, filterState, liveFxState) { prefs, filter, fx ->
        val q = filter.query.trim().lowercase()
        val routes =
          TurkishTransitRepository.routes.filter { route ->
            val matchesHub = filter.hubId == "all" || route.hubId == filter.hubId
            val matchesQuery =
              q.isEmpty() ||
                route.city.lowercase().contains(q) ||
                route.airportCode.lowercase().contains(q) ||
                route.airportName.tr.lowercase().contains(q) ||
                route.airportName.en.lowercase().contains(q) ||
                route.destinationName.tr.lowercase().contains(q) ||
                route.destinationName.en.lowercase().contains(q) ||
                route.destinationDistrict.lowercase().contains(q) ||
                route.popularHotelsExample.lowercase().contains(q)
            matchesHub && matchesQuery
          }
        TransitUiState(
          language = prefs.language,
          currency = prefs.currency,
          selectedHubId = filter.hubId,
          searchQuery = filter.query,
          filteredRoutes = routes,
          favoriteRouteIds = prefs.favoriteRouteIds,
          completedChecklistIds = prefs.completedChecklistIds,
          selectedTransitMode = filter.mode,
          customHotelName = filter.hotel,
          taxiCalculator = filter.calc,
          selectedHotelAreaId = prefs.selectedHotelAreaId,
          selectedVenueCategory = filter.venueCategory,
          nearbyVenues =
            NearbyAndTripsData.getVenuesForArea(prefs.selectedHotelAreaId, filter.venueCategory),
          districtTrips = NearbyAndTripsData.getTripsFromArea(prefs.selectedHotelAreaId),
          exchangeBureaus = ExchangeAndCardsData.getBureausForArea(prefs.selectedHotelAreaId),
          liveFxState = fx,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TransitUiState(),
      )

  fun refreshExchangeRates() {
    viewModelScope.launch {
      liveFxState.value = LiveFxState.Loading
      liveFxState.value = LiveExchangeRateService.fetchLiveTryRates()
    }
  }

  fun setLanguage(language: AppLanguage) {
    viewModelScope.launch { prefsStore.setLanguage(language) }
  }

  fun toggleLanguage() {
    val resolved =
      if (uiState.value.language == AppLanguage.SYSTEM) AppLanguage.fromSystemLocale()
      else uiState.value.language
    val next = if (resolved == AppLanguage.TR) AppLanguage.EN else AppLanguage.TR
    viewModelScope.launch { prefsStore.setLanguage(next) }
  }

  fun setCurrency(currency: Currency) {
    viewModelScope.launch { prefsStore.setCurrency(currency) }
  }

  fun selectHub(hubId: String) {
    selectedHubId.value = hubId
  }

  fun updateSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectTransitMode(mode: TransitMode) {
    selectedTransitMode.value = mode
  }

  fun updateCustomHotelName(name: String) {
    customHotelName.value = name
  }

  fun toggleFavorite(routeId: String) {
    viewModelScope.launch { prefsStore.toggleFavorite(routeId) }
  }

  fun toggleChecklistItem(itemId: String) {
    viewModelScope.launch { prefsStore.toggleChecklistItem(itemId) }
  }

  fun selectCalculatorCity(cityId: String) {
    taxiCalculator.value = taxiCalculator.value.copy(selectedCityId = cityId, selectedTollIndex = 0)
  }

  fun updateCalculatorDistance(km: Float) {
    taxiCalculator.value = taxiCalculator.value.copy(distanceKm = km)
  }

  fun toggleCalculatorRushHour() {
    taxiCalculator.value =
      taxiCalculator.value.copy(isRushHour = !taxiCalculator.value.isRushHour)
  }

  fun toggleCalculatorTurquoise() {
    taxiCalculator.value =
      taxiCalculator.value.copy(isTurquoiseTaxi = !taxiCalculator.value.isTurquoiseTaxi)
  }

  fun selectCalculatorToll(index: Int) {
    taxiCalculator.value = taxiCalculator.value.copy(selectedTollIndex = index)
  }

  fun selectHotelArea(areaId: String) {
    viewModelScope.launch { prefsStore.setHotelArea(areaId) }
  }

  fun selectVenueCategory(category: VenueCategory) {
    selectedVenueCategory.value = category
  }

  private data class FilterPayload(
    val hubId: String,
    val query: String,
    val mode: TransitMode,
    val hotel: String,
    val calc: TaxiCalculatorState,
    val venueCategory: VenueCategory,
  )
}
