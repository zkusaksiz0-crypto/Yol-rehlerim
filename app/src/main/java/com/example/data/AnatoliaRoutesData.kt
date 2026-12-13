package com.example.data

object AnatoliaRoutesData {

  val routes: List<TouristRoute> =
    listOf(
      TouristRoute(
        id = "ayt_kaleici",
        hubId = "ayt",
        city = "Antalya",
        airportCode = "AYT",
        airportName = LocalizedText("Antalya Havalimanı", "Antalya Airport"),
        destinationName = LocalizedText("Kaleiçi & Muratpaşa (Şehir Merkezi)", "Kaleiçi Old Town & City Center"),
        destinationDistrict = "Muratpaşa",
        popularHotelsExample = "Akra Hotel, Tuvana Hotel, Ramada Plaza Antalya",
        summaryBadge = LocalizedText("AntRay Tramvay T1A (34 dk)", "AntRay Tram T1A (34 min)"),
        metro =
          MetroOption(
            available = true,
            lineCode = "T1A",
            lineName = LocalizedText("AntRay T1A Havalimanı – Fatih Tramvayı", "AntRay T1A Airport – Fatih Tram"),
            durationMinutes = "32–38",
            fareTry = 25,
            cardPurchaseNote =
              LocalizedText(
                "Havalimanı tramvay durağındaki otomatlardan AntalyaKart alabilir veya temassız Visa/Mastercard kredi kartınızı doğrudan turnikeye okutabilirsiniz.",
                "Buy an AntalyaKart at the airport tram kiosk or tap your contactless Visa/Mastercard directly at the gate.",
              ),
            frequency = LocalizedText("Her 15–20 dakikada bir", "Every 15–20 minutes"),
            operatingHours = LocalizedText("06:15 – 23:45", "06:15 – 23:45"),
            boardingPoint =
              LocalizedText(
                "Dış Hatlar 1 ve İç Hatlar çıkışındaki üst geçit altındaki 'AntRay' tramvay istasyonu.",
                "Elevated 'AntRay' tram station right outside Terminal 1 / Domestic arrivals.",
              ),
            requirements =
              listOf(
                LocalizedText("AntalyaKart veya temassız Visa/Mastercard banka kartı gerekir.", "AntalyaKart or contactless Visa/Mastercard required."),
                LocalizedText("Dış Hatlar Terminal 2'ye indiyseniz Terminal 1'e 600/800 otobüsü veya kısa taksi ile geçmeniz gerekir.", "If arriving at International Terminal 2, take bus 600/800 or a quick shuttle to Terminal 1 tram stop."),
              ),
            stops =
              listOf(
                TransitStop("Havalimanı (T1A)", isBoarding = true),
                TransitStop("Mall of Antalya / Sinan / Meydan"),
                TransitStop(
                  "İsmetpaşa / Doğu Garajı",
                  note = LocalizedText("Kaleiçi ve Saat Kulesi için en yakın tramvay durakları — burada inin", "Closest tram stops for Kaleiçi Old Town & Clock Tower — get off here"),
                  isDestinationGetOff = true,
                ),
                TransitStop("Muratpaşa (Merkez oteller)"),
              ),
            hotelArrivalTip =
              LocalizedText(
                "İsmetpaşa durağında inip 6 dakika yürüyerek Hadrian Kapısı (Üçkapılar) üzerinden Kaleiçi otellerine girebilirsiniz.",
                "Get off at İsmetpaşa stop and walk 6 minutes through Hadrian's Gate into Kaleiçi Old Town.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "600",
                  operator = "Antalya Ulaşım",
                  routeTitle = LocalizedText("Havalimanı (T1 & T2) – Otogar (Meydan Üzerinden)", "Airport (T1 & T2) – Bus Terminal (via Center)"),
                  boardingPlatform = LocalizedText("Terminal 1 ve Terminal 2 çıkış kapısı otobüs durakları", "Bus stops directly outside Terminal 1 & Terminal 2"),
                  durationText = LocalizedText("38–48 dakika", "38–48 minutes"),
                  frequencyText = LocalizedText("Her 30 dakikada bir (Gece dahil)", "Every 30 minutes (incl. night)"),
                  fareTry = 30,
                  cardRequirement = LocalizedText("AntalyaKart veya temassız banka kartı.", "AntalyaKart or contactless bank card."),
                  keyStops =
                    listOf(
                      TransitStop("Antalya Havalimanı (T2 & T1)", isBoarding = true),
                      TransitStop("Meydan / Mevlana Kavşağı"),
                      TransitStop(
                        "MarkAntalya / Muratpaşa Belediyesi",
                        note = LocalizedText("Merkez ve Kaleiçi yürüme mesafesi — burada inin", "City center & walk to Kaleiçi — get off here"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
                BusLineDetail(
                  code = "800",
                  operator = "Antalya Ulaşım",
                  routeTitle = LocalizedText("Havalimanı – Lara – Sarısu (Sahil Hattı)", "Airport – Lara – Konyaaltı Coast"),
                  boardingPlatform = LocalizedText("Terminal 1 & Terminal 2 Otobüs Durağı", "Terminal 1 & Terminal 2 Bus Stop"),
                  durationText = LocalizedText("40–55 dakika", "40–55 minutes"),
                  frequencyText = LocalizedText("Her 45–60 dakikada bir", "Every 45–60 minutes"),
                  fareTry = 30,
                  cardRequirement = LocalizedText("AntalyaKart veya temassız kart.", "AntalyaKart or contactless card."),
                  keyStops =
                    listOf(
                      TransitStop("Antalya Havalimanı", isBoarding = true),
                      TransitStop("Lara / Terracity AVM"),
                      TransitStop(
                        "Işıklar / Kaleiçi / Konyaaltı",
                        note = LocalizedText("Otelinizin bölgesine göre Işıklar veya Konyaaltı'nda inin", "Get off at Işıklar (Old Town) or Konyaaltı beach"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Terminal 2'ye inen uluslararası uçuşlar için 600 ve 800 numaralı otobüsler doğrudan kapı önünden geçer.",
                "For international flights arriving at Terminal 2, buses 600 and 800 stop directly outside.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 14.0,
            durationNormal = LocalizedText("20–25 dakika", "20–25 minutes"),
            durationRushHour = LocalizedText("30–40 dakika", "30–40 minutes"),
            fareMinTry = 500,
            fareMaxTry = 650,
            pickupLocation = LocalizedText("Terminal 1 ve Terminal 2 çıkışındaki resmi Antalya Havalimanı Taksi Durağı", "Official Airport Taxi Rank outside T1 and T2"),
            tollNotes = LocalizedText("Otoyol veya köprü ücreti yoktur.", "No tolls."),
            safetyTips =
              listOf(
                LocalizedText("Antalya Havalimanı taksi durağında sabit tarife tabelası bulunur; yine de taksimetrenin açıldığını doğrulayın.", "Confirm the taximeter is running upon departure."),
              ),
          ),
        driverPhraseTr = "Merhaba, Kaleiçi'ndeki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Kaleiçi. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, bu tramvay Kaleiçi'ne yakın İsmetpaşa durağından geçiyor mu?",
        transitStaffPhraseEn = "Excuse me, does this tram stop at İsmetpaşa near Kaleiçi?",
      ),
      TouristRoute(
        id = "ayt_lara",
        hubId = "ayt",
        city = "Antalya",
        airportCode = "AYT",
        airportName = LocalizedText("Antalya Havalimanı", "Antalya Airport"),
        destinationName = LocalizedText("Lara & Kundu Tatil Otelleri", "Lara & Kundu Resort Hotels"),
        destinationDistrict = "Lara / Kundu",
        popularHotelsExample = "Titanic Mardan Palace, Delphin Imperial, Concorde De Luxe",
        summaryBadge = LocalizedText("En Kısa Taksi (18 dk) veya 511 Otobüs", "Fast Taxi (18 min) or Bus 511"),
        metro =
          MetroOption(
            available = false,
            lineCode = "—",
            lineName = LocalizedText("Kundu / Lara'ya doğrudan raylı sistem yoktur", "No direct rail/metro to Kundu & Lara resorts"),
            durationMinutes = "—",
            fareTry = 0,
            cardPurchaseNote =
              LocalizedText(
                "Lara ve Kundu otellerine metro/tramvay gitmez; 511/LC07A otobüsü veya taksi kullanmalısınız.",
                "The tram does not serve Kundu/Lara resorts; use Bus 511 or a direct taxi.",
              ),
            frequency = LocalizedText("—", "—"),
            operatingHours = LocalizedText("—", "—"),
            boardingPoint = LocalizedText("Otobüs duraklarını veya taksiyi kullanın", "Use bus stops or taxi rank"),
            requirements = emptyList(),
            stops = emptyList(),
            hotelArrivalTip = LocalizedText("Taksi ile 18-22 dakikada otel kapısındasınız.", "Taxi reaches Kundu resort doors in 18–22 min."),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "511",
                  operator = "Antalya Ulaşım",
                  routeTitle = LocalizedText("Havalimanı – Kundu Oteller Bölgesi", "Airport – Kundu Resort Strip"),
                  boardingPlatform = LocalizedText("Terminal 1 / Terminal 2 Otobüs Durağı", "T1 / T2 Bus Stop"),
                  durationText = LocalizedText("30–40 dakika", "30–40 minutes"),
                  frequencyText = LocalizedText("Her 45–60 dakikada bir", "Every 45–60 minutes"),
                  fareTry = 30,
                  cardRequirement = LocalizedText("AntalyaKart veya temassız Visa/Mastercard.", "AntalyaKart or contactless Visa/Mastercard."),
                  keyStops =
                    listOf(
                      TransitStop("Antalya Havalimanı", isBoarding = true),
                      TransitStop("Güzeloba / Ermenek"),
                      TransitStop(
                        "Kundu Oteller Caddesi (Yaşar Sobutay Blv.)",
                        note = LocalizedText("Otelinizin adının bulunduğu otel kapısı durağında inin", "Get off directly in front of your resort name"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Kundu bölgesindeki her büyük tatil köyünün önünde 511 numaralı otobüsün durağı vardır.",
                "Bus 511 stops directly along the Kundu resort boulevard in front of major hotels.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 16.0,
            durationNormal = LocalizedText("18–22 dakika", "18–22 minutes"),
            durationRushHour = LocalizedText("25–30 dakika", "25–30 minutes"),
            fareMinTry = 540,
            fareMaxTry = 690,
            pickupLocation = LocalizedText("Terminal 1 / Terminal 2 Taksi Durağı", "T1 / T2 Official Taxi Rank"),
            tollNotes = LocalizedText("Geçiş ücreti yoktur.", "No tolls."),
            safetyTips =
              listOf(
                LocalizedText("Büyük valizli aileler için taksi hem hızlı hem de kişi başı oldukça ekonomiktir.", "For families with luggage, taxi is quick and cost-effective."),
              ),
          ),
        driverPhraseTr = "Merhaba, Kundu'daki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my resort hotel in Kundu. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, bu otobüs Kundu oteller bölgesinden geçiyor mu?",
        transitStaffPhraseEn = "Excuse me, does this bus go along the Kundu resort hotels?",
      ),
      TouristRoute(
        id = "esb_kizilay",
        hubId = "esb",
        city = "Ankara",
        airportCode = "ESB",
        airportName = LocalizedText("Esenboğa Havalimanı", "Esenboğa Airport"),
        destinationName = LocalizedText("Kızılay & Çankaya (Şehir Merkezi)", "Kızılay & Çankaya (City Center)"),
        destinationDistrict = "Çankaya",
        popularHotelsExample = "JW Marriott Ankara, Sheraton Ankara, Divan Çukurhan",
        summaryBadge = LocalizedText("EGO 442 (50 dk) veya Havaş", "EGO 442 (50 min) or Havaş"),
        metro =
          MetroOption(
            available = false,
            lineCode = "—",
            lineName = LocalizedText("Esenboğa'ya henüz doğrudan metro hattı yoktur", "No direct metro to Esenboğa Airport yet"),
            durationMinutes = "—",
            fareTry = 0,
            cardPurchaseNote =
              LocalizedText(
                "Havalimanında metro bulunmaz. Kızılay veya Ulus'a 442 EGO / Havaş otobüsüyle gidip oradan Ankaray/Metro ağına bağlanabilirsiniz.",
                "There is no airport metro yet. Take Bus 442 or Havaş to Kızılay/Ulus to connect to the Ankara Metro.",
              ),
            frequency = LocalizedText("—", "—"),
            operatingHours = LocalizedText("—", "—"),
            boardingPoint = LocalizedText("Gelen Yolcu çıkışı 442 / Havaş peronu", "Arrivals Exit Bus 442 / Havaş bays"),
            requirements = emptyList(),
            stops = emptyList(),
            hotelArrivalTip = LocalizedText("442 EGO otobüsü 7/24 çalışır ve doğrudan Kızılay Güvenpark'a iner.", "Bus 442 runs 24/7 straight to Kızılay Güvenpark."),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "442",
                  operator = "EGO (Belediye)",
                  routeTitle = LocalizedText("Esenboğa – Kızılay – AŞTİ (7/24)", "Esenboğa – Kızılay – AŞTİ (24/7)"),
                  boardingPlatform = LocalizedText("Gelen Yolcu Kapısı önü 442 Durağı", "442 Bus Stop outside Arrivals Door"),
                  durationText = LocalizedText("45–55 dakika", "45–55 minutes"),
                  frequencyText = LocalizedText("Her 20–30 dakikada bir (Gece saat başı)", "Every 20–30 minutes (hourly at night)"),
                  fareTry = 100,
                  cardRequirement = LocalizedText("Başkentkart veya temassız Visa/Mastercard kredi kartı geçerlidir.", "Başkentkart or contactless Visa/Mastercard accepted."),
                  keyStops =
                    listOf(
                      TransitStop("Esenboğa Havalimanı", isBoarding = true),
                      TransitStop("Pursaklar / Altınpark"),
                      TransitStop("Ulus (Tarihi Ankara / Ankara Kalesi)"),
                      TransitStop(
                        "Kızılay (Güvenpark)",
                        note = LocalizedText("Merkez oteller ve M1/M2/Ankaray metro aktarması için inin", "Get off for downtown hotels & Metro connections"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
                BusLineDetail(
                  code = "Havaş",
                  operator = "Havaş",
                  routeTitle = LocalizedText("Esenboğa – Kızılay / AŞTİ", "Esenboğa – Kızılay / AŞTİ"),
                  boardingPlatform = LocalizedText("Havaş Peronu (Gelen Yolcu dışı)", "Havaş Bay outside Arrivals"),
                  durationText = LocalizedText("45–55 dakika", "45–55 minutes"),
                  frequencyText = LocalizedText("Uçuş saatlerine göre her 30 dk", "Every 30 min aligned with flights"),
                  fareTry = 150,
                  cardRequirement = LocalizedText("Nakit TL veya kredi kartı araçta geçerlidir.", "Cash TRY or credit card on board."),
                  keyStops =
                    listOf(
                      TransitStop("Esenboğa Havalimanı", isBoarding = true),
                      TransitStop("Pursaklar / 19 Mayıs Stadyumu"),
                      TransitStop(
                        "Kızılay / AŞTİ",
                        note = LocalizedText("Kızılay merkez otelleri için inin", "Get off at Kızılay for center hotels"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Ankara Kalesi veya Anadolu Medeniyetleri Müzesi tarafına gidecekseniz 442 otobüsünden 'Ulus' durağında inin.",
                "If your hotel is near Ankara Castle / Ulus, get off Bus 442 at 'Ulus'.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 28.0,
            durationNormal = LocalizedText("30–35 dakika", "30–35 minutes"),
            durationRushHour = LocalizedText("45–55 dakika", "45–55 minutes"),
            fareMinTry = 920,
            fareMaxTry = 1180,
            pickupLocation = LocalizedText("Esenboğa Gelen Yolcu Resmi Taksi Sırası", "Official Esenboğa Arrivals Taxi Rank"),
            tollNotes = LocalizedText("Otoyol/köprü ücreti yoktur.", "No tolls."),
            safetyTips =
              listOf(
                LocalizedText("Taksimetreyi açtırın; Çankaya/Kavaklıdere otelleri Kızılay'dan 5-10 dk daha ileridedir.", "Ensure meter is on; Çankaya/Kavaklıdere is 5–10 min beyond Kızılay."),
              ),
          ),
        driverPhraseTr = "Merhaba, Kızılay'daki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Kızılay. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, 442 numaralı otobüs Kızılay'dan geçiyor mu?",
        transitStaffPhraseEn = "Excuse me, does bus 442 stop at Kızılay?",
      ),
      TouristRoute(
        id = "adb_alsancak",
        hubId = "adb",
        city = "İzmir",
        airportCode = "ADB",
        airportName = LocalizedText("Adnan Menderes Havalimanı", "Adnan Menderes Airport"),
        destinationName = LocalizedText("Alsancak & Konak (Kordon / Merkez)", "Alsancak & Konak (Waterfront)"),
        destinationDistrict = "Konak / Alsancak",
        popularHotelsExample = "Swissôtel Büyük Efes, Mövenpick İzmir, Hyatt Regency İstinyePark",
        summaryBadge = LocalizedText("İZBAN Treni (26 dk) veya ESHOT 202", "İZBAN Rail (26 min) or Bus 202"),
        metro =
          MetroOption(
            available = true,
            lineCode = "İZBAN",
            lineName = LocalizedText("İZBAN Banliyö Treni (Aliağa / Menemen Yönü)", "İZBAN Suburban Rail (Northbound)"),
            durationMinutes = "24–28",
            fareTry = 30,
            cardPurchaseNote =
              LocalizedText(
                "Terminal köprüsü sonundaki İZBAN turnikelerinden İzmirim Kart alabilir veya temassız Visa/Mastercard okutabilirsiniz (çıkışta da kart okutulur!).",
                "Buy an İzmirim Kart at the İZBAN station connected via terminal skybridge, or tap contactless Visa/Mastercard (remember to tap out at exit too!).",
              ),
            frequency = LocalizedText("Her 12–15 dakikada bir", "Every 12–15 minutes"),
            operatingHours = LocalizedText("05:30 – 00:15", "05:30 – 00:15"),
            boardingPoint =
              LocalizedText(
                "İç Hatlar / Dış Hatlar çıkışından yürüyen bantlı üst geçitle İZBAN Havalimanı İstasyonu.",
                "Walk via the covered skybridge from Arrivals directly to İZBAN Airport Station.",
              ),
            requirements =
              listOf(
                LocalizedText("İzmirim Kart veya temassız kredi/banka kartı gerekir.", "İzmirim Kart or contactless card required."),
                LocalizedText("İZBAN mesafe bazlıdır: Binerken ve inerken çıkış turnikesine kartı okutmayı unutmayın.", "Distance-based fare: tap your card both when entering AND when exiting."),
              ),
            stops =
              listOf(
                TransitStop("Adnan Menderes Havalimanı (İZBAN)", isBoarding = true),
                TransitStop("Gaziemir / Şirinyer"),
                TransitStop(
                  "Hilal veya Halkapınar",
                  note = LocalizedText("Konak / Saat Kulesi için burada İzmir Metrosu'na (Fahrettin Altay yönü) geçebilirsiniz", "Transfer here to İzmir Metro for Konak Clock Tower"),
                  isTransfer = true,
                ),
                TransitStop(
                  "Alsancak Garı (İZBAN)",
                  note = LocalizedText("Kordon ve Alsancak otelleri için burada inin (bazı seferler doğrudan girer veya Halkapınar'dan 1 durak)", "Get off here for Kordon & Alsancak hotels"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Konak / Cumhuriyet Meydanı otelleri için ESHOT 202 otobüsü aktarmasızdır; Alsancak için İZBAN veya 202 çok rahattır.",
                "For Konak/Cumhuriyet Square hotels, Bus 202 is direct with no transfer; İZBAN + Metro is fastest during peak traffic.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "202",
                  operator = "ESHOT",
                  routeTitle = LocalizedText("Havalimanı – Cumhuriyet Meydanı (Konak / Alsancak)", "Airport – Cumhuriyet Square (Konak / Alsancak)"),
                  boardingPlatform = LocalizedText("Gelen Yolcu Kapısı önü ESHOT 202 Durağı", "ESHOT 202 Stop outside Arrivals"),
                  durationText = LocalizedText("40–50 dakika", "40–50 minutes"),
                  frequencyText = LocalizedText("Her 30–40 dakikada bir (Gece 03:00'e kadar)", "Every 30–40 minutes (until 03:00)"),
                  fareTry = 45,
                  cardRequirement = LocalizedText("İzmirim Kart veya temassız Visa/Mastercard.", "İzmirim Kart or contactless Visa/Mastercard."),
                  keyStops =
                    listOf(
                      TransitStop("Adnan Menderes Havalimanı", isBoarding = true),
                      TransitStop("Gaziemir / Karabağlar"),
                      TransitStop("Konak İskele / Saat Kulesi", isDestinationGetOff = true),
                      TransitStop(
                        "Cumhuriyet Meydanı (Swissôtel / Kordon)",
                        note = LocalizedText("Alsancak ve Kordon otelleri için son durakta inin", "Final stop for Alsancak & Kordon hotels"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "202 numaralı belediye otobüsü valizli yolcular için aktarmasız sahil merkezine ulaşım sağlar.",
                "Municipal bus 202 offers a direct, transfer-free ride right to the central waterfront.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 18.0,
            durationNormal = LocalizedText("22–28 dakika", "22–28 minutes"),
            durationRushHour = LocalizedText("35–45 dakika", "35–45 minutes"),
            fareMinTry = 620,
            fareMaxTry = 790,
            pickupLocation = LocalizedText("ADB Gelen Yolcu Resmi Taksi Durağı", "Official ADB Arrivals Taxi Rank"),
            tollNotes = LocalizedText("Geçiş ücreti yoktur.", "No tolls."),
            safetyTips =
              listOf(
                LocalizedText("Taksimetreyi açtırın; Kordon sahil trafiği akşamüstü yavaşlayabilir.", "Ensure the taximeter is turned on."),
              ),
          ),
        driverPhraseTr = "Merhaba, Alsancak Kordon'daki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel on Alsancak Kordon. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, bu tren veya otobüs Alsancak / Konak'a gidiyor mu?",
        transitStaffPhraseEn = "Excuse me, does this train or bus go to Alsancak / Konak?",
      ),
    )
}
