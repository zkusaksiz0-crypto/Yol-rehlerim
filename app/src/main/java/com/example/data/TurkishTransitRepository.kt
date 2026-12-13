package com.example.data

object TurkishTransitRepository {

  val hubs: List<CityHub> =
    listOf(
      CityHub(
        id = "ist_saw",
        cityName = LocalizedText("İstanbul (Anadolu)", "Istanbul (Asian)"),
        airportCode = "SAW",
        airportName = LocalizedText("Sabiha Gökçen Havalimanı", "Sabiha Gökçen Airport"),
        transitCardName = "İstanbulkart",
      ),
      CityHub(
        id = "ist_ist",
        cityName = LocalizedText("İstanbul (Avrupa)", "Istanbul (European)"),
        airportCode = "IST",
        airportName = LocalizedText("İstanbul Havalimanı", "Istanbul Airport"),
        transitCardName = "İstanbulkart",
      ),
      CityHub(
        id = "ayt",
        cityName = LocalizedText("Antalya", "Antalya"),
        airportCode = "AYT",
        airportName = LocalizedText("Antalya Havalimanı", "Antalya Airport"),
        transitCardName = "AntalyaKart",
      ),
      CityHub(
        id = "esb",
        cityName = LocalizedText("Ankara", "Ankara"),
        airportCode = "ESB",
        airportName = LocalizedText("Esenboğa Havalimanı", "Esenboğa Airport"),
        transitCardName = "Başkentkart",
      ),
      CityHub(
        id = "adb",
        cityName = LocalizedText("İzmir", "Izmir"),
        airportCode = "ADB",
        airportName = LocalizedText("Adnan Menderes Havalimanı", "Adnan Menderes Airport"),
        transitCardName = "İzmirim Kart",
      ),
    )

  val routes: List<TouristRoute> = IstanbulRoutesData.routes + AnatoliaRoutesData.routes

  fun getRouteById(id: String): TouristRoute? = routes.find { it.id == id }

  val cityTaxiTariffs: List<CityTaxiTariff> =
    listOf(
      CityTaxiTariff(
        cityId = "istanbul",
        cityName = LocalizedText("İstanbul (Sarı Taksi)", "Istanbul (Yellow Taxi)"),
        openingFeeTry = 42.0,
        perKmTry = 28.0,
        minimumFareTry = 135.0,
        bridgeOrTunnelOptions =
          listOf(
            LocalizedText("Geçiş yok (Aynı yaka — örn. SAW → Pendik)", "No crossing (Same side — e.g. SAW → Pendik)") to 0,
            LocalizedText("15 Temmuz / FSM Köprüsü (~47 ₺)", "Bosphorus Bridge (~47 TRY)") to 47,
            LocalizedText("Avrasya Tüneli (~225 ₺)", "Eurasia Tunnel (~225 TRY)") to 225,
          ),
      ),
      CityTaxiTariff(
        cityId = "antalya",
        cityName = LocalizedText("Antalya", "Antalya"),
        openingFeeTry = 35.0,
        perKmTry = 30.0,
        minimumFareTry = 120.0,
      ),
      CityTaxiTariff(
        cityId = "ankara",
        cityName = LocalizedText("Ankara", "Ankara"),
        openingFeeTry = 35.0,
        perKmTry = 28.0,
        minimumFareTry = 130.0,
      ),
      CityTaxiTariff(
        cityId = "izmir",
        cityName = LocalizedText("İzmir", "Izmir"),
        openingFeeTry = 32.0,
        perKmTry = 29.0,
        minimumFareTry = 120.0,
      ),
    )

  val checklistItems: List<ChecklistItem> =
    listOf(
      ChecklistItem(
        id = "card",
        title = LocalizedText("Şehir Ulaşım Kartı veya Temassız Kart Hazırla", "Get Transit Card or Contactless Bank Card"),
        description =
          LocalizedText(
            "İstanbul'da İstanbulkart (veya temassız Visa/Mastercard) olmadan otobüs ve metroya binilemez; şoför nakit kabul etmez.",
            "Public buses and metros do not take cash; buy an İstanbulkart/city card at airport kiosks or use contactless Visa/Mastercard.",
          ),
      ),
      ChecklistItem(
        id = "meter",
        title = LocalizedText("Taksiye Binerken Taksimetreyi Kontrol Et", "Verify the Taximeter Starts at Base Rate"),
        description =
          LocalizedText(
            "Havalimanı resmi sırasındaki sarı taksilere binin ve hareket ederken dijital taksimetrenin açıldığını görün. Sabit fiyat tekliflerini reddedin.",
            "Use official airport yellow taxi queues and check the digital meter starts cleanly; decline flat-rate offers.",
          ),
      ),
      ChecklistItem(
        id = "cash",
        title = LocalizedText("Küçük Banknot TL (100-200 ₺) Bulundur", "Carry Small Turkish Lira Notes (100–200 TRY)"),
        description =
          LocalizedText(
            "Biletmatik cihazları ve bazı taksiler için yanınızda küçük banknot Türk Lirası bulundurmak işinizi kolaylaştırır.",
            "Keep some small TRY notes handy for Biletmatik card kiosks, shuttle buses, or taxis without card terminals.",
          ),
      ),
      ChecklistItem(
        id = "last_train",
        title = LocalizedText("Son Metro ve Gece Otobüsü Saatini Kontrol Et", "Check Last Metro & 24/7 Shuttle Times"),
        description =
          LocalizedText(
            "Metrolar genellikle 00:00 civarı kapanır (İstanbul M4 hafta sonu 24 saat çalışır). Gece inişlerinde Havaist/Havabus veya 442/202 hatları aktiftir.",
            "Most metros close around midnight (Istanbul M4 runs 24h Fri/Sat). Use Havaist/Havabus or night buses for late landings.",
          ),
      ),
      ChecklistItem(
        id = "hotel_address",
        title = LocalizedText("Otel Adresini ve İlçe Adını Kaydet", "Save Hotel Name, District & Street Address"),
        description =
          LocalizedText(
            "Aynı isimde farklı ilçelerde oteller olabilir (ör. Pendik vs Taksim). Şoföre Göster kartını kullanın.",
            "Hotel chains often have branches in multiple districts (e.g. Pendik vs Taksim). Always specify the district.",
          ),
      ),
    )
}
