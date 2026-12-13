package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "yolrehber_prefs")

data class UserPrefs(
  val language: AppLanguage = AppLanguage.SYSTEM,
  val currency: Currency = Currency.TRY,
  val favoriteRouteIds: Set<String> = emptySet(),
  val completedChecklistIds: Set<String> = emptySet(),
  val selectedHotelAreaId: String = "pendik",
)

class UserPreferencesStore(private val context: Context) {

  private object Keys {
    val LANGUAGE = stringPreferencesKey("language")
    val CURRENCY = stringPreferencesKey("currency")
    val FAVORITES = stringSetPreferencesKey("favorite_routes")
    val CHECKLIST = stringSetPreferencesKey("completed_checklist")
    val HOTEL_AREA = stringPreferencesKey("selected_hotel_area")
  }

  val userPrefs: Flow<UserPrefs> =
    context.dataStore.data.map { prefs ->
      val lang = AppLanguage.fromCode(prefs[Keys.LANGUAGE])
      val currency =
        when (prefs[Keys.CURRENCY]) {
          Currency.EUR.code -> Currency.EUR
          Currency.USD.code -> Currency.USD
          else -> Currency.TRY
        }
      UserPrefs(
        language = lang,
        currency = currency,
        favoriteRouteIds = prefs[Keys.FAVORITES] ?: emptySet(),
        completedChecklistIds = prefs[Keys.CHECKLIST] ?: emptySet(),
        selectedHotelAreaId = prefs[Keys.HOTEL_AREA] ?: "pendik",
      )
    }

  suspend fun setLanguage(language: AppLanguage) {
    context.dataStore.edit { it[Keys.LANGUAGE] = language.code }
  }

  suspend fun setCurrency(currency: Currency) {
    context.dataStore.edit { it[Keys.CURRENCY] = currency.code }
  }

  suspend fun toggleFavorite(routeId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.FAVORITES] ?: emptySet()
      prefs[Keys.FAVORITES] =
        if (routeId in current) current - routeId else current + routeId
    }
  }

  suspend fun toggleChecklistItem(itemId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.CHECKLIST] ?: emptySet()
      prefs[Keys.CHECKLIST] =
        if (itemId in current) current - itemId else current + itemId
    }
  }

  suspend fun setHotelArea(areaId: String) {
    context.dataStore.edit { it[Keys.HOTEL_AREA] = areaId }
  }
}
