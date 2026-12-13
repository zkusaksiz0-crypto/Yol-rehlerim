package com.example.data

import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request

object LiveExchangeRateService {

  private const val PRIMARY_URL = "https://open.er-api.com/v6/latest/TRY"
  private const val FALLBACK_URL =
    "https://api.frankfurter.dev/v1/latest?base=TRY&symbols=USD,EUR,GBP,CHF,CNY,JPY,CAD,AUD"

  private val client: OkHttpClient by lazy {
    OkHttpClient.Builder()
      .connectTimeout(10, TimeUnit.SECONDS)
      .readTimeout(10, TimeUnit.SECONDS)
      .build()
  }

  private data class CurrencyDescriptor(
    val code: String,
    val symbol: String,
    val name: LocalizedText,
  )

  private val trackedCurrencies =
    listOf(
      CurrencyDescriptor(
        code = "USD",
        symbol = "$",
        name = LocalizedText("ABD Doları", "US Dollar", "US-Dollar", "美元", "دولار أمريكي", "Доллар США", "Dollar US"),
      ),
      CurrencyDescriptor(
        code = "EUR",
        symbol = "€",
        name = LocalizedText("Euro", "Euro", "Euro", "欧元", "يورو", "Евро", "Euro"),
      ),
      CurrencyDescriptor(
        code = "GBP",
        symbol = "£",
        name = LocalizedText("İngiliz Sterlini", "British Pound", "Britisches Pfund", "英镑", "جنيه إسترليني", "Фунт стерлингов", "Livre sterling"),
      ),
      CurrencyDescriptor(
        code = "CHF",
        symbol = "CHF",
        name = LocalizedText("İsviçre Frangı", "Swiss Franc", "Schweizer Franken", "瑞士法郎", "فرنك سويسري", "Швейцарский франк", "Franc suisse"),
      ),
      CurrencyDescriptor(
        code = "SAR",
        symbol = "SAR",
        name = LocalizedText("Suudi Riyali", "Saudi Riyal", "Saudi-Riyal", "沙特里亚尔", "ريال سعودي", "Саудовский риал", "Riyal saoudien"),
      ),
      CurrencyDescriptor(
        code = "AED",
        symbol = "AED",
        name = LocalizedText("BAE Dirhemi", "UAE Dirham", "VAE-Dirham", "阿联酋迪拉姆", "درهم إماراتي", "Дирхам ОАЭ", "Dirham EAU"),
      ),
      CurrencyDescriptor(
        code = "CNY",
        symbol = "¥",
        name = LocalizedText("Çin Yuanı", "Chinese Yuan", "Chinesischer Yuan", "人民币", "يوان صيني", "Китайский юань", "Yuan chinois"),
      ),
      CurrencyDescriptor(
        code = "RUB",
        symbol = "₽",
        name = LocalizedText("Rus Rublesi", "Russian Ruble", "Russischer Rubel", "俄罗斯卢布", "روبل روسي", "Российский рубль", "Rouble russe"),
      ),
    )

  suspend fun fetchLiveTryRates(): LiveFxState =
    withContext(Dispatchers.IO) {
      try {
        val primaryBody = executeGet(PRIMARY_URL)
        val parsedPrimary = parseOpenErApiResponse(primaryBody)
        if (parsedPrimary != null) {
          return@withContext parsedPrimary
        }
      } catch (_: Exception) {
        // Fallback to central bank feed
      }

      try {
        val fallbackBody = executeGet(FALLBACK_URL)
        val parsedFallback = parseFrankfurterResponse(fallbackBody)
        if (parsedFallback != null) {
          return@withContext parsedFallback
        }
        LiveFxState.Error("FX response format unexpected")
      } catch (e: Exception) {
        LiveFxState.Error(e.message ?: "Network unavailable")
      }
    }

  private fun executeGet(url: String): String {
    val request = Request.Builder().url(url).get().build()
    client.newCall(request).execute().use { response ->
      if (!response.isSuccessful) {
        throw IllegalStateException("HTTP ${response.code}")
      }
      return response.body?.string() ?: throw IllegalStateException("Empty FX body")
    }
  }

  fun parseOpenErApiResponse(json: String): LiveFxState.Success? {
    val result = extractStringField(json, "result")
    if (result != "success") return null
    val ratesMap = extractRatesMap(json)
    val items = extractRateItems(ratesMap)
    if (items.isEmpty()) return null
    val lastUpdate =
      extractStringField(json, "time_last_update_utc")?.takeIf { it.isNotBlank() }?.take(22)
        ?: "Live"
    return LiveFxState.Success(
      sourceName = "ExchangeRate-API",
      lastUpdatedLabel = lastUpdate,
      rates = items,
    )
  }

  fun parseFrankfurterResponse(json: String): LiveFxState.Success? {
    val ratesMap = extractRatesMap(json)
    val items = extractRateItems(ratesMap)
    if (items.isEmpty()) return null
    val date = extractStringField(json, "date")?.takeIf { it.isNotBlank() } ?: "ECB Live"
    return LiveFxState.Success(
      sourceName = "Frankfurter (ECB)",
      lastUpdatedLabel = date,
      rates = items,
    )
  }

  private fun extractStringField(json: String, key: String): String? {
    val regex = Regex(""""$key"\s*:\s*"([^"]*)"""")
    return regex.find(json)?.groupValues?.getOrNull(1)
  }

  private fun extractRatesMap(json: String): Map<String, Double> {
    val blockRegex = Regex(""""rates"\s*:\s*\{([^}]*)\}""")
    val block = blockRegex.find(json)?.groupValues?.getOrNull(1) ?: return emptyMap()
    val entryRegex = Regex(""""([A-Z]{3})"\s*:\s*([0-9]+(?:\.[0-9]+)?(?:[eE][+-]?[0-9]+)?)""")
    val result = mutableMapOf<String, Double>()
    for (match in entryRegex.findAll(block)) {
      val code = match.groupValues[1]
      val value = match.groupValues[2].toDoubleOrNull()
      if (value != null && value > 0.0) {
        result[code] = value
      }
    }
    return result
  }

  private fun extractRateItems(ratesMap: Map<String, Double>): List<CurrencyRateItem> {
    return trackedCurrencies.mapNotNull { desc ->
      val unitsPerTry = ratesMap[desc.code] ?: return@mapNotNull null
      if (unitsPerTry <= 0.0) {
        null
      } else {
        CurrencyRateItem(
          code = desc.code,
          symbol = desc.symbol,
          name = desc.name,
          tryPerOneUnit = 1.0 / unitsPerTry,
        )
      }
    }
  }
}
