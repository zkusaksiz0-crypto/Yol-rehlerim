package com.example.data

object IstanbulRoutesData {

  val routes: List<TouristRoute> =
    listOf(
      TouristRoute(
        id = "saw_pendik",
        hubId = "ist_saw",
        city = "İstanbul",
        airportCode = "SAW",
        airportName = LocalizedText("Sabiha Gökçen Havalimanı", "Sabiha Gökçen Airport"),
        destinationName =
          LocalizedText("Pendik (Merkez, Sahil ve YHT Otelleri)", "Pendik (Center, Coast & YHT Hotels)"),
        destinationDistrict = "Pendik",
        popularHotelsExample = "Marriott Pendik, Divan İstanbul Asia, The Green Park Pendik",
        summaryBadge = LocalizedText("En Hızlı: M4 Metro (12–15 dk)", "Fastest: M4 Metro (12–15 min)"),
        metro =
          MetroOption(
            available = true,
            lineCode = "M4",
            lineName = LocalizedText("M4 Kadıköy – Sabiha Gökçen Metrosu", "M4 Kadıköy – Sabiha Gökçen Metro"),
            durationMinutes = "12–15",
            fareTry = 27,
            cardPurchaseNote =
              LocalizedText(
                "Terminal içinden çıkmadan M4 metro girişindeki sarı/mavi Biletmatik cihazlarından İstanbulkart alabilir (kart ücreti ~130 ₺ + bakiye) veya temassız Visa/Mastercard banka kartınızı doğrudan turnikede okutabilirsiniz.",
                "Without leaving the terminal, buy an İstanbulkart at the yellow/blue Biletmatik machines at the M4 station entrance (~130 TRY card + top-up), or tap your contactless Visa/Mastercard directly at the turnstile.",
              ),
            frequency = LocalizedText("Her 5–7 dakikada bir", "Every 5–7 minutes"),
            operatingHours =
              LocalizedText(
                "06:00 – 00:00 (Cuma & Cumartesi geceleri 24 saat kesintisiz)",
                "06:00 – 00:00 (24-hour service on Friday & Saturday nights)",
              ),
            boardingPoint =
              LocalizedText(
                "Gelen Yolcu Katı'ndan çıktıktan sonra terminal içindeki pembe-kırmızı 'M4 Metro' yönlendirme tabelalarını takip ederek alt kata inin.",
                "After exiting Arrivals Hall, stay inside and follow the pink-red 'M4 Metro' overhead signs down to the underground concourse.",
              ),
            requirements =
              listOf(
                LocalizedText(
                  "İstanbulkart veya temassız özellikli Visa/Mastercard kredi/banka kartı gereklidir (nakit geçmez).",
                  "İstanbulkart or a contactless Visa/Mastercard is required (cash is not accepted at turnstiles).",
                ),
                LocalizedText(
                  "Biletmatik cihazları TL nakit (10, 20, 50, 100, 200 ₺) veya kart kabul eder ve İngilizce/Türkçe dil seçeneği sunar.",
                  "Biletmatik kiosks accept Turkish Lira notes (10–200 TRY) or bank cards and offer an English language button.",
                ),
                LocalizedText(
                  "Büyük valizler ücretsizdir; asansör ve yürüyen merdivenler peron seviyesine kadar doğrudan iner.",
                  "Large suitcases are free; elevators and escalators go directly down to platform level.",
                ),
              ),
            stops =
              listOf(
                TransitStop(
                  name = "Sabiha Gökçen Havalimanı (M4)",
                  note = LocalizedText("Biniş durağı — Kadıköy yönü peronu", "Boarding stop — Kadıköy direction platform"),
                  isBoarding = true,
                ),
                TransitStop(name = "Kurtköy"),
                TransitStop(name = "Yayalar – Şeyhli"),
                TransitStop(
                  name = "Fevzi Çakmak – Hastane",
                  note = LocalizedText("Pendik Marmara Eğitim ve Araştırma Hastanesi yakını", "Near Pendik Research Hospital"),
                ),
                TransitStop(
                  name = "Tavşantepe",
                  note = LocalizedText("Pendik doğu / sahil otelleri (Green Park vb.) için inebilirsiniz", "Get off here for eastern Pendik / coastal hotels"),
                  isDestinationGetOff = true,
                ),
                TransitStop(
                  name = "Pendik (M4 Metro)",
                  note = LocalizedText("Pendik Merkez, E-5 çevresi ve otobüs aktarmaları için inin (15 dk)", "Get off here for Pendik Center & E-5 corridor (15 min)"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Pendik Metro durağında 'Pendik Merkez / YHT' çıkışını kullanın. Oteliniz Pendik Sahil veya Çarşı'daysa çıkıştan 5 dk'lık MR60/KM22 otobüsüne binebilir veya 10-12 dk yürüyebilirsiniz.",
                "Use the 'Pendik Merkez / YHT' exit at Pendik Metro station. If your hotel is on Pendik Coast or near the YHT station, take bus MR60/KM22 for 5 min or walk 10–12 min.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "MR60",
                  operator = "İETT",
                  routeTitle =
                    LocalizedText(
                      "Sabiha Gökçen – Pendik YHT / Sahil (Doğrudan Merkez)",
                      "Sabiha Gökçen – Pendik YHT / Coast (Direct Center)",
                    ),
                  boardingPlatform =
                    LocalizedText(
                      "Gelen Yolcu Çıkışı karşısındaki İETT Belediye Otobüsü Peronları (Peron 2–3)",
                      "İETT Municipal Bus Platforms directly across from Arrivals Exit (Bay 2–3)",
                    ),
                  durationText = LocalizedText("25–35 dakika", "25–35 minutes"),
                  frequencyText = LocalizedText("Her 20–30 dakikada bir", "Every 20–30 minutes"),
                  fareTry = 27,
                  cardRequirement =
                    LocalizedText(
                      "İstanbulkart veya temassız kredi/banka kartı (otobüste nakit geçmez).",
                      "İstanbulkart or contactless bank card (no cash accepted on board).",
                    ),
                  keyStops =
                    listOf(
                      TransitStop(
                        name = "Sabiha Gökçen Havalimanı",
                        note = LocalizedText("Kalkış durağı", "Departure stop"),
                        isBoarding = true,
                      ),
                      TransitStop(name = "Kurtköy Metro / Teknopark"),
                      TransitStop(name = "Yayalar / Kavakpınar"),
                      TransitStop(
                        name = "Pendik Metro / Köprüsü",
                        note = LocalizedText("E-5 üzerindeki oteller için inin", "Get off for hotels along E-5 highway"),
                        isDestinationGetOff = true,
                      ),
                      TransitStop(
                        name = "Pendik YHT İstasyonu",
                        note = LocalizedText("Tren garı, çarşı ve merkez oteller için inin", "Get off for YHT train station & downtown hotels"),
                        isDestinationGetOff = true,
                      ),
                      TransitStop(
                        name = "Pendik Sahil / İDO İskelesi",
                        note = LocalizedText("Marina, sahil yolu ve Green Park / Marriott yönü için son durak", "Final stop for Marina, coastal hotels & ferry pier"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
                BusLineDetail(
                  code = "E-9",
                  operator = "İETT",
                  routeTitle =
                    LocalizedText(
                      "Sabiha Gökçen – Bostancı (Pendik E-5 Üzerinden)",
                      "Sabiha Gökçen – Bostancı (Via Pendik E-5)",
                    ),
                  boardingPlatform =
                    LocalizedText("İETT Peronları — Bostancı yönü", "İETT Platforms — Bostancı direction"),
                  durationText = LocalizedText("22–30 dakika (Pendik'e kadar)", "22–30 minutes (to Pendik)"),
                  frequencyText = LocalizedText("Her 15–20 dakikada bir", "Every 15–20 minutes"),
                  fareTry = 54,
                  cardRequirement =
                    LocalizedText("Çift bilet tarifesi: İstanbulkart veya temassız kart.", "Double-fare route: İstanbulkart or contactless card."),
                  keyStops =
                    listOf(
                      TransitStop(name = "Sabiha Gökçen Havalimanı", isBoarding = true),
                      TransitStop(name = "Kurtköy / Sanayi"),
                      TransitStop(
                        name = "Pendik Köprüsü (E-5)",
                        note = LocalizedText("Divan Asia ve E-5 otelleri için burada inin", "Get off here for Divan Asia & E-5 corridor hotels"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
                BusLineDetail(
                  code = "132H",
                  operator = "İETT",
                  routeTitle =
                    LocalizedText(
                      "Sabiha Gökçen – Pendik YHT",
                      "Sabiha Gökçen – Pendik YHT Station",
                    ),
                  boardingPlatform =
                    LocalizedText("İETT Peronları (Sabiha Gökçen)", "İETT Bus Platforms (SAW)"),
                  durationText = LocalizedText("30–38 dakika", "30–38 minutes"),
                  frequencyText = LocalizedText("Her 25–35 dakikada bir", "Every 25–35 minutes"),
                  fareTry = 27,
                  cardRequirement =
                    LocalizedText("Standart 1 bilet: İstanbulkart veya temassız kart.", "Standard 1-fare: İstanbulkart or contactless card."),
                  keyStops =
                    listOf(
                      TransitStop(name = "Sabiha Gökçen Havalimanı", isBoarding = true),
                      TransitStop(name = "Şeyhli / Kaynarca"),
                      TransitStop(
                        name = "Pendik YHT / Merkez",
                        note = LocalizedText("Merkez ve sahil yürüyüş mesafesi — burada inin", "Downtown & walk to coast — get off here"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Oteliniz Pendik Çarşı veya Sahil içindeyse MR60 veya 132H sizi E-5'te yürütmeden doğrudan merkeze indirir. İneceğiniz durağı şoföre veya ekranlardaki 'Pendik YHT / Sahil' anonsuna göre takip edin.",
                "If your hotel is in downtown Pendik or on the coast, MR60 or 132H takes you directly into the center without walking from the highway. Watch the onboard stop screen for 'Pendik YHT' or 'Pendik Sahil'.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 11.5,
            durationNormal = LocalizedText("15–20 dakika", "15–20 minutes"),
            durationRushHour = LocalizedText("25–35 dakika (17:00–20:00)", "25–35 minutes (17:00–20:00)"),
            fareMinTry = 420,
            fareMaxTry = 540,
            pickupLocation =
              LocalizedText(
                "Gelen Yolcu Katı çıkış kapısının hemen önündeki resmi 'Sabiha Gökçen Taksi Durağı' sırası.",
                "Official 'Sabiha Gökçen Taxi Rank' queue directly outside the Arrivals Hall exit doors.",
              ),
            tollNotes =
              LocalizedText(
                "Köprü veya tünel ücreti yoktur. Kısa ve düz bir güzergâhtır; yalnızca mesafe ve trafik süresi taksimetreye yansır.",
                "No bridge or tunnel tolls on this route. Short direct drive; only distance and traffic time appear on the meter.",
              ),
            safetyTips =
              listOf(
                LocalizedText(
                  "Araca bindiğinizde dijital taksimetrenin açıldığından emin olun (2025/2026 İstanbul sarı taksi açılış + km tarifesi geçerlidir).",
                  "Verify the digital taximeter is switched on as soon as you depart (standard Istanbul yellow taxi tariff applies).",
                ),
                LocalizedText(
                  "Sarı taksi standart tarifedir; Turkuaz taksiler %15 daha pahalıdır.",
                  "Yellow taxis use the standard rate; Turquoise taxis charge 15% more.",
                ),
                LocalizedText(
                  "Kartla ödeme yapacaksanız binmeden önce 'Kredi kartı geçiyor mu?' diye sorun veya nakit TL bulundurun.",
                  "If paying by card, confirm with the driver before departure or carry Turkish Lira cash.",
                ),
              ),
          ),
        driverPhraseTr = "Merhaba, Pendik'teki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I would like to go to my hotel in Pendik. Could you please turn on the taximeter?",
        transitStaffPhraseTr = "Affedersiniz, bu otobüs Pendik YHT veya Pendik Sahil durağından geçiyor mu?",
        transitStaffPhraseEn = "Excuse me, does this bus stop at Pendik YHT station or Pendik Coast?",
      ),
      TouristRoute(
        id = "saw_kadikoy",
        hubId = "ist_saw",
        city = "İstanbul",
        airportCode = "SAW",
        airportName = LocalizedText("Sabiha Gökçen Havalimanı", "Sabiha Gökçen Airport"),
        destinationName = LocalizedText("Kadıköy & Moda (Rıhtım / Vapur)", "Kadıköy & Moda (Pier / Center)"),
        destinationDistrict = "Kadıköy",
        popularHotelsExample = "DoubleTree by Hilton Moda, Wyndham Grand Kalamış, Moda Palas",
        summaryBadge = LocalizedText("Aktarmasız: M4 Metro veya Havabus", "Direct: M4 Metro or Havabus"),
        metro =
          MetroOption(
            available = true,
            lineCode = "M4",
            lineName = LocalizedText("M4 Kadıköy – Sabiha Gökçen Metrosu", "M4 Kadıköy – Sabiha Gökçen Metro"),
            durationMinutes = "50–55",
            fareTry = 27,
            cardPurchaseNote =
              LocalizedText(
                "Terminal içindeki Biletmatik'ten İstanbulkart alın veya temassız Visa/Mastercard kullanın.",
                "Buy an İstanbulkart at the terminal Biletmatik or tap contactless Visa/Mastercard.",
              ),
            frequency = LocalizedText("Her 5–7 dakikada bir", "Every 5–7 minutes"),
            operatingHours = LocalizedText("06:00 – 00:00 (Hafta sonu 24 saat)", "06:00 – 00:00 (24h weekends)"),
            boardingPoint =
              LocalizedText(
                "Terminal içi alt kat M4 Sabiha Gökçen istasyonu — Kadıköy yönü.",
                "Underground M4 Sabiha Gökçen station inside terminal — Kadıköy direction.",
              ),
            requirements =
              listOf(
                LocalizedText("İstanbulkart veya temassız banka kartı (nakit geçmez).", "İstanbulkart or contactless bank card (no cash)."),
                LocalizedText("Tek seferde aktarmasız son durağa kadar gider.", "Single train all the way to the final station with zero transfers."),
              ),
            stops =
              listOf(
                TransitStop("Sabiha Gökçen Havalimanı", isBoarding = true),
                TransitStop("Pendik / Kartal / Maltepe / Bostancı (20 ara durak)"),
                TransitStop(
                  "Ayrılık Çeşmesi",
                  note = LocalizedText("Avrupa yakasına geçecekseniz Marmaray aktarması burada", "Transfer to Marmaray here if heading to European side"),
                  isTransfer = true,
                ),
                TransitStop(
                  "Kadıköy (Son Durak)",
                  note = LocalizedText("Rıhtım, Moda tramvayı ve vapur iskeleleri çıkışı — burada inin", "Final stop — exit for Kadıköy pier, Moda & ferries"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Kadıköy son durakta indikten sonra 'Rıhtım / İskele' çıkışından çıkın. Moda ve Kalamış otelleri için taksi (5–10 dk) veya T3 Nostaljik Tramvay kullanılabilir.",
                "Exit via 'Rıhtım / İskele' at the final Kadıköy stop. Take a 5–10 min taxi or the T3 Moda tram to Moda/Kalamış hotels.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "Havabus",
                  operator = "Havabus",
                  routeTitle = LocalizedText("Sabiha Gökçen – Kadıköy Rıhtım (Ekspres)", "Sabiha Gökçen – Kadıköy Pier (Express)"),
                  boardingPlatform =
                    LocalizedText("Gelen Yolcu çıkışı karşısı Havabus Peronları", "Havabus Shuttle Bays outside Arrivals Exit"),
                  durationText = LocalizedText("55–75 dakika", "55–75 minutes"),
                  frequencyText = LocalizedText("Her 30 dakikada bir (04:00 – 01:00)", "Every 30 minutes (04:00 – 01:00)"),
                  fareTry = 200,
                  cardRequirement =
                    LocalizedText("Nakit TL veya otobüs içi POS / kredi kartı kabul edilir (İstanbulkart gerekmez).", "Accepts cash TRY or credit card on board (no İstanbulkart needed)."),
                  keyStops =
                    listOf(
                      TransitStop("Sabiha Gökçen Havalimanı", isBoarding = true),
                      TransitStop("Yenisahra (Metro aktarması)"),
                      TransitStop(
                        "Kadıköy Rıhtım (İDO İskele Önü)",
                        note = LocalizedText("Kadıköy merkez ve Moda otelleri için son durak", "Final stop for Kadıköy center & Moda hotels"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
                BusLineDetail(
                  code = "E-11",
                  operator = "İETT",
                  routeTitle = LocalizedText("Sabiha Gökçen – Kadıköy (Ekspres Belediye)", "Sabiha Gökçen – Kadıköy (Express City Bus)"),
                  boardingPlatform = LocalizedText("İETT Peronları", "İETT Platforms"),
                  durationText = LocalizedText("55–70 dakika", "55–70 minutes"),
                  frequencyText = LocalizedText("Her 15–20 dakikada bir", "Every 15–20 minutes"),
                  fareTry = 54,
                  cardRequirement = LocalizedText("İstanbulkart veya temassız banka kartı (2 bilet).", "İstanbulkart or contactless card (double fare)."),
                  keyStops =
                    listOf(
                      TransitStop("Sabiha Gökçen Havalimanı", isBoarding = true),
                      TransitStop("Göztepe Köprüsü"),
                      TransitStop(
                        "Kadıköy (Son Durak)",
                        note = LocalizedText("Rıhtım otobüs peronlarında inin", "Get off at Kadıköy Rıhtım bus terminal"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Büyük valiziniz varsa Havabus alt bagajlıdır ve İstanbulkart gerektirmez. Trafik yoğun saatlerde M4 metrosu daha dakikdir.",
                "If you have heavy luggage, Havabus has under-floor storage and takes cash/card directly. During rush hour, M4 Metro avoids traffic.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 34.0,
            durationNormal = LocalizedText("35–45 dakika", "35–45 minutes"),
            durationRushHour = LocalizedText("55–75 dakika", "55–75 minutes"),
            fareMinTry = 1150,
            fareMaxTry = 1480,
            pickupLocation = LocalizedText("Resmi SAW Gelen Yolcu Taksi Durağı", "Official SAW Arrivals Taxi Rank"),
            tollNotes = LocalizedText("Aynı yakada olduğu için köprü veya tünel ücreti yoktur.", "No bridge or tunnel tolls (same Asian side)."),
            safetyTips =
              listOf(
                LocalizedText("Taksimetreyi açtırın; sabit fiyat tekliflerini kabul etmeyin.", "Insist on the taximeter; decline flat-rate offers."),
                LocalizedText("Moda veya Kalamış'a gidiyorsanız otel adresini haritada veya Şoföre Göster kartıyla paylaşın.", "Show the exact hotel name via the Driver Card."),
              ),
          ),
        driverPhraseTr = "Merhaba, Kadıköy'deki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Kadıköy. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, bu araç Kadıköy Rıhtım'a gidiyor mu?",
        transitStaffPhraseEn = "Excuse me, does this bus go to Kadıköy Pier?",
      ),
      TouristRoute(
        id = "saw_taksim",
        hubId = "ist_saw",
        city = "İstanbul",
        airportCode = "SAW",
        airportName = LocalizedText("Sabiha Gökçen Havalimanı", "Sabiha Gökçen Airport"),
        destinationName = LocalizedText("Taksim & Beyoğlu (Avrupa Yakası)", "Taksim & Beyoğlu (European Side)"),
        destinationDistrict = "Beyoğlu",
        popularHotelsExample = "The Marmara Taksim, CVK Park Bosphorus, InterContinental",
        summaryBadge = LocalizedText("En Pratik: Havabus SG-2 (65–85 dk)", "Easiest: Havabus SG-2 (65–85 min)"),
        metro =
          MetroOption(
            available = true,
            lineCode = "M4 + M2",
            lineName = LocalizedText("M4 Metro → Marmaray → M2 Metro (2 Aktarma)", "M4 Metro → Marmaray → M2 Metro (2 Transfers)"),
            durationMinutes = "75–85",
            fareTry = 85,
            cardPurchaseNote =
              LocalizedText(
                "İstanbulkart önerilir (aktarmalar + Marmaray tam bilet yaklaşık 85 ₺ toplam).",
                "İstanbulkart recommended (combined metro + Marmaray undersea rail ~85 TRY total).",
              ),
            frequency = LocalizedText("Her 5–8 dakikada bir", "Every 5–8 minutes"),
            operatingHours = LocalizedText("06:00 – 23:30", "06:00 – 23:30"),
            boardingPoint = LocalizedText("SAW içi M4 Metro istasyonu (Kadıköy yönü)", "M4 Metro station inside SAW (Kadıköy direction)"),
            requirements =
              listOf(
                LocalizedText("İstanbulkart veya temassız kart (her aktarmada tekrar okutulur).", "İstanbulkart or contactless card (tap at each transfer gate)."),
                LocalizedText("Ayrılık Çeşmesi'nde Marmaray'a, Yenikapı'da M2'ye aktarma yapılır.", "Transfer at Ayrılık Çeşmesi to Marmaray, then at Yenikapı to M2."),
              ),
            stops =
              listOf(
                TransitStop("Sabiha Gökçen (M4)", isBoarding = true),
                TransitStop(
                  "Ayrılık Çeşmesi",
                  note = LocalizedText("M4'ten inip Marmaray (Halkalı yönü) aktarması yapın", "Transfer from M4 to Marmaray (Halkalı direction)"),
                  isTransfer = true,
                ),
                TransitStop(
                  "Yenikapı",
                  note = LocalizedText("Marmaray'dan inip M2 Metro (Hacıosman yönü) hattına geçin", "Transfer to M2 Metro (Hacıosman direction)"),
                  isTransfer = true,
                ),
                TransitStop(
                  "Taksim (M2 Metro)",
                  note = LocalizedText("Taksim Meydanı ve İstiklal Caddesi çıkışı — burada inin", "Taksim Square & İstiklal Ave exit — get off here"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Yoğun trafik saatlerinde (17:00–20:00) valiziniz azsa raylı sistem sizi boğaz trafiğine takılmadan ulaştırır.",
                "During rush hour (17:00–20:00) with light luggage, rail avoids Bosphorus bridge traffic completely.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "SG-2",
                  operator = "Havabus",
                  routeTitle = LocalizedText("Sabiha Gökçen – Taksim (Aktarmasız)", "Sabiha Gökçen – Taksim (Direct Shuttle)"),
                  boardingPlatform = LocalizedText("Gelen Yolcu çıkışı Havabus SG-2 Peronu", "Havabus SG-2 Bay outside Arrivals"),
                  durationText = LocalizedText("65–90 dakika", "65–90 minutes"),
                  frequencyText = LocalizedText("Her 30 dakikada bir", "Every 30 minutes"),
                  fareTry = 285,
                  cardRequirement = LocalizedText("Nakit TL veya kredi kartı geçerlidir (İstanbulkart gerekmez).", "Cash TRY or credit card accepted on board."),
                  keyStops =
                    listOf(
                      TransitStop("Sabiha Gökçen Havalimanı", isBoarding = true),
                      TransitStop("15 Temmuz Şehitler Köprüsü Geçişi (Araç durmaz)"),
                      TransitStop("Zincirlikuyu / Beşiktaş (İstek üzerine)"),
                      TransitStop(
                        "Taksim (Point Hotel Önü / Abdülhak Hamit Cd.)",
                        note = LocalizedText("Son durak — Taksim Meydanı'na 3 dk yürüyüş", "Final stop — 3 min walk to Taksim Square"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Bavullu turistler için Avrupa Yakası'na en zahmetsiz ve tek araçlı yöntem Havabus SG-2'dir.",
                "For travelers with luggage, Havabus SG-2 is the simplest single-ride connection to Taksim.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 45.0,
            durationNormal = LocalizedText("45–55 dakika", "45–55 minutes"),
            durationRushHour = LocalizedText("70–100 dakika", "70–100 minutes"),
            fareMinTry = 1550,
            fareMaxTry = 1980,
            pickupLocation = LocalizedText("Resmi SAW Taksi Durağı", "Official SAW Taxi Rank"),
            tollNotes =
              LocalizedText(
                "Köprü veya Avrasya Tüneli kullanılırsa geçiş ücreti (tünel ~156–225 ₺) taksimetreye eklenir.",
                "Bridge or Eurasia Tunnel tolls (~156–225 TRY for tunnel) are added on top of the meter.",
              ),
            safetyTips =
              listOf(
                LocalizedText("Taksimetreyi açtırın; köprü/tünel geçiş ücretinin fişini veya ekrandan eklenmesini kontrol edin.", "Ensure the meter is on; bridge/tunnel tolls are legitimately added once at crossing."),
              ),
          ),
        driverPhraseTr = "Merhaba, Taksim'deki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Taksim. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, bu otobüs Taksim Meydanı'na gidiyor mu?",
        transitStaffPhraseEn = "Excuse me, does this shuttle go to Taksim Square?",
      ),
      TouristRoute(
        id = "saw_sultanahmet",
        hubId = "ist_saw",
        city = "İstanbul",
        airportCode = "SAW",
        airportName = LocalizedText("Sabiha Gökçen Havalimanı", "Sabiha Gökçen Airport"),
        destinationName = LocalizedText("Sultanahmet & Sirkeci (Tarihi Yarımada)", "Sultanahmet & Sirkeci (Old City)"),
        destinationDistrict = "Fatih",
        popularHotelsExample = "Four Seasons Sultanahmet, Hagia Sofia Mansions, Sirkeci Mansion",
        summaryBadge = LocalizedText("Raylı Sistem: M4 + Marmaray (70 dk)", "Rail: M4 + Marmaray (70 min)"),
        metro =
          MetroOption(
            available = true,
            lineCode = "M4 + MR + T1",
            lineName = LocalizedText("M4 Metro → Marmaray → T1 Tramvay", "M4 Metro → Marmaray → T1 Tram"),
            durationMinutes = "70–80",
            fareTry = 85,
            cardPurchaseNote = LocalizedText("İstanbulkart almanız önerilir (~130 ₺ kart + 150 ₺ yükleme).", "Buy an İstanbulkart at SAW (~130 TRY card + 150 TRY load)."),
            frequency = LocalizedText("Her 5–7 dakikada bir", "Every 5–7 minutes"),
            operatingHours = LocalizedText("06:00 – 23:30", "06:00 – 23:30"),
            boardingPoint = LocalizedText("SAW Terminal içi M4 Metro istasyonu", "Inside SAW Terminal at M4 Metro entrance"),
            requirements =
              listOf(
                LocalizedText("İstanbulkart veya temassız banka kartı gereklidir.", "İstanbulkart or contactless Visa/Mastercard required."),
                LocalizedText("Marmaray boğazın altından Sirkeci'ye geçer; Sirkeci'den T1 tramvayı 2 durakta Sultanahmet'e çıkar.", "Marmaray crosses under the Bosphorus to Sirkeci; T1 tram goes 2 stops up to Sultanahmet."),
              ),
            stops =
              listOf(
                TransitStop("Sabiha Gökçen (M4)", isBoarding = true),
                TransitStop(
                  "Ayrılık Çeşmesi",
                  note = LocalizedText("Marmaray (Halkalı yönü) aktarması", "Transfer to Marmaray (Halkalı direction)"),
                  isTransfer = true,
                ),
                TransitStop(
                  "Sirkeci (Marmaray)",
                  note = LocalizedText("Tramvay T1 (Bağcılar yönü) aktarması; Sirkeci otelleri için burada inin", "Transfer to T1 Tram (Bağcılar dir.); or exit here for Sirkeci"),
                  isTransfer = true,
                ),
                TransitStop(
                  "Sultanahmet / Gülhane (T1 Tramvay)",
                  note = LocalizedText("Ayasofya, Topkapı ve Sultanahmet otelleri için inin", "Get off for Hagia Sophia & Sultanahmet hotels"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Sirkeci'den Sultanahmet'e yürümek isterseniz yokuş yukarı ~12 dakika sürer; bavul varsa T1 tramvayını (2 durak) mutlaka kullanın.",
                "Walking from Sirkeci to Sultanahmet is uphill (~12 min); with luggage, take the T1 tram for 2 stops.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "SG-2 + T1",
                  operator = "Havabus + Tram",
                  routeTitle = LocalizedText("Havabus Taksim / Kadıköy Vapur → Eminönü", "Havabus Kadıköy + Ferry to Eminönü"),
                  boardingPlatform = LocalizedText("Havabus Kadıköy Peronu + Kadıköy Vapur İskelesi", "Havabus Kadıköy Bay + Kadıköy Ferry Pier"),
                  durationText = LocalizedText("85–105 dakika", "85–105 minutes"),
                  frequencyText = LocalizedText("Her 20–30 dakikada bir", "Every 20–30 minutes"),
                  fareTry = 230,
                  cardRequirement = LocalizedText("Havabus (nakit/kart) + Vapur için İstanbulkart", "Havabus (cash/card) + İstanbulkart for ferry"),
                  keyStops =
                    listOf(
                      TransitStop("Sabiha Gökçen (Havabus Kadıköy)", isBoarding = true),
                      TransitStop("Kadıköy İskele (Eminönü Vapuru aktarması)", isTransfer = true),
                      TransitStop(
                        "Eminönü / Sirkeci / Sultanahmet",
                        note = LocalizedText("Eminönü'nden T1 tramvayı ile 3 durak sonra Sultanahmet", "From Eminönü take T1 tram 3 stops to Sultanahmet"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Sultanahmet'e SAW'dan direkt otobüs yoktur; M4 + Marmaray hem en ucuz hem de en hızlı toplu taşıma yoludur.",
                "There is no direct bus from SAW to Sultanahmet; M4 + Marmaray is the fastest and cheapest transit route.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 46.0,
            durationNormal = LocalizedText("45–60 dakika", "45–60 minutes"),
            durationRushHour = LocalizedText("70–95 dakika", "70–95 minutes"),
            fareMinTry = 1600,
            fareMaxTry = 2050,
            pickupLocation = LocalizedText("Resmi SAW Taksi Durağı", "Official SAW Taxi Rank"),
            tollNotes = LocalizedText("Avrasya Tüneli kullanılırsa geçiş ücreti (~156–225 ₺) eklenir; Sultanahmet'e en hızlı yoldur.", "Eurasia Tunnel toll (~156–225 TRY) is added if used; fastest route to Old City."),
            safetyTips =
              listOf(
                LocalizedText("Sultanahmet içi bazı sokaklar araç trafiğine kapalı olabilir; otel yakınındaki ana caddede inebilirsiniz.", "Some Old City streets are pedestrianized; taxi drops off at the nearest street."),
              ),
          ),
        driverPhraseTr = "Merhaba, Sultanahmet'teki otelime gitmek istiyorum. Avrasya Tüneli'nden gidebiliriz, lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Sultanahmet. We can use the Eurasia Tunnel, please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, Sultanahmet'e gitmek için Marmaray'dan sonra hangi tramvaya binmeliyim?",
        transitStaffPhraseEn = "Excuse me, which tram should I take after Marmaray to reach Sultanahmet?",
      ),
      TouristRoute(
        id = "ist_taksim",
        hubId = "ist_ist",
        city = "İstanbul",
        airportCode = "IST",
        airportName = LocalizedText("İstanbul Havalimanı", "Istanbul Airport"),
        destinationName = LocalizedText("Taksim & Şişli", "Taksim & Şişli"),
        destinationDistrict = "Beyoğlu",
        popularHotelsExample = "Hilton İstanbul Bosphorus, Sofitel Taksim, Marmara Pera",
        summaryBadge = LocalizedText("M11 Metro (48 dk) veya Havaist (65 dk)", "M11 Metro (48 min) or Havaist (65 min)"),
        metro =
          MetroOption(
            available = true,
            lineCode = "M11 + M2",
            lineName = LocalizedText("M11 Havalimanı Metrosu → Gayrettepe → M2 Metro", "M11 Airport Metro → Gayrettepe → M2 Metro"),
            durationMinutes = "48–55",
            fareTry = 60,
            cardPurchaseNote =
              LocalizedText(
                "Terminal çıkışı karşısındaki M11 Metro istasyonu Biletmatiklerinden İstanbulkart alın veya temassız kart okutun.",
                "Buy İstanbulkart at the M11 station Biletmatik kiosks across from the terminal exit, or tap contactless bank card.",
              ),
            frequency = LocalizedText("Her 20 dakikada bir (M11)", "Every 20 minutes (M11)"),
            operatingHours = LocalizedText("06:00 – 00:00", "06:00 – 00:00"),
            boardingPoint =
              LocalizedText(
                "Gelen Yolcu 9–11 numaralı kapılardan çıkıp karşıdaki M11 Metro yeraltı girişine yürüyün (4 dk).",
                "Exit Arrivals Gates 9–11 and walk across the plaza to the M11 Metro underground entrance (4 min walk).",
              ),
            requirements =
              listOf(
                LocalizedText("İstanbulkart veya temassız Visa/Mastercard gerekir.", "İstanbulkart or contactless Visa/Mastercard required."),
                LocalizedText("M11 son durağı Gayrettepe'de yürüyen bantla M2 metro hattına (Yenikapı yönü) geçilir.", "At Gayrettepe final stop, follow the moving walkways to M2 Metro (Yenikapı direction)."),
              ),
            stops =
              listOf(
                TransitStop("İstanbul Havalimanı (M11)", isBoarding = true),
                TransitStop("Kâğıthane (M7 aktarması)"),
                TransitStop(
                  "Gayrettepe",
                  note = LocalizedText("M2 Metro (Yenikapı yönü) aktarması — 4 durak sonra Taksim", "Transfer to M2 Metro (Yenikapı direction) — 4 stops to Taksim"),
                  isTransfer = true,
                ),
                TransitStop("Şişli–Mecidiyeköy / Osmanbey"),
                TransitStop(
                  "Taksim (M2)",
                  note = LocalizedText("Taksim Meydanı çıkışı — burada inin", "Taksim Square exit — get off here"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Şişli/Nişantaşı otellerinde kalıyorsanız Osmanbey veya Şişli durağında inin; Taksim için bir-iki durak daha devam edin.",
                "Get off at Şişli or Osmanbey for Nişantaşı/Şişli hotels; continue to Taksim stop for Beyoğlu.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "HVİST-16",
                  operator = "Havaist",
                  routeTitle = LocalizedText("İstanbul Havalimanı – Taksim (Direkt Lüks Otobüs)", "Istanbul Airport – Taksim (Direct Coach)"),
                  boardingPlatform =
                    LocalizedText("-2. Kat Ulaşım Katı, Havaist Peron 16 (Taksim)", "Level -2 Transportation Floor, Havaist Bay 16 (Taksim)"),
                  durationText = LocalizedText("65–90 dakika", "65–90 minutes"),
                  frequencyText = LocalizedText("Her 30 dakikada bir (7/24)", "Every 30 minutes (24/7)"),
                  fareTry = 275,
                  cardRequirement = LocalizedText("Bilet -2. kattaki gişeden, Havaist uygulamasından veya temassız kredi kartıyla araçta alınır.", "Pay by credit card on board, at Level -2 ticket desk, or via Havaist app."),
                  keyStops =
                    listOf(
                      TransitStop("İstanbul Havalimanı (-2. Kat Peron 16)", isBoarding = true),
                      TransitStop("Nurtepe Viyadük / Piyalepaşa"),
                      TransitStop(
                        "Taksim (Abdülhak Hamit Cd. / Point Hotel)",
                        note = LocalizedText("Taksim otelleri için son durak", "Final stop for Taksim hotels"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "Gece 00:00'dan sonra metro kapalıyken 7/24 çalışan Havaist en güvenli ve konforlu seçenektir.",
                "After midnight when the metro is closed, 24/7 Havaist coaches are the best choice.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 40.0,
            durationNormal = LocalizedText("40–50 dakika", "40–50 minutes"),
            durationRushHour = LocalizedText("60–80 dakika", "60–80 minutes"),
            fareMinTry = 1350,
            fareMaxTry = 1750,
            pickupLocation = LocalizedText("Gelen Yolcu Katı resmi taksi sırası (Kapı 9 önü)", "Official taxi rank outside Arrivals Door 9"),
            tollNotes = LocalizedText("Kuzey Marmara Otoyolu kullanılırsa küçük otoyol ücreti eklenebilir.", "Small highway toll may apply if taking Kuzey Marmara Highway."),
            safetyTips =
              listOf(
                LocalizedText("Sarı taksi (ekonomik) ile Turkuaz/Siyah taksi arasında %15–%70 fiyat farkı vardır; bütçe için Sarı taksi seçin.", "Choose Yellow taxis for standard fare; Turquoise (+15%) and Black VIP (+70%) cost more."),
              ),
          ),
        driverPhraseTr = "Merhaba, Taksim'deki otelime gitmek istiyorum. Sarı taksi tarifesinden taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Taksim. Please turn on the standard yellow taximeter.",
        transitStaffPhraseTr = "Affedersiniz, Taksim'e giden Havaist otobüsü kaç numaralı perondan kalkıyor?",
        transitStaffPhraseEn = "Excuse me, which bay does the Havaist bus to Taksim depart from?",
      ),
      TouristRoute(
        id = "ist_sultanahmet",
        hubId = "ist_ist",
        city = "İstanbul",
        airportCode = "IST",
        airportName = LocalizedText("İstanbul Havalimanı", "Istanbul Airport"),
        destinationName = LocalizedText("Sultanahmet & Fatih (Tarihi Yarımada)", "Sultanahmet & Old City (Fatih)"),
        destinationDistrict = "Fatih",
        popularHotelsExample = "Sultanahmet Palace, Orientbank Hotel, DoubleTree Old Town",
        summaryBadge = LocalizedText("Havaist HVİST-12 (Aksaray) + T1 Tram", "Havaist HVİST-12 (Aksaray) + T1 Tram"),
        metro =
          MetroOption(
            available = true,
            lineCode = "M11 + M2 + T1",
            lineName = LocalizedText("M11 → Gayrettepe (M2) → Vezneciler / Laleli (T1)", "M11 → Gayrettepe (M2) → Vezneciler (T1)"),
            durationMinutes = "65–75",
            fareTry = 80,
            cardPurchaseNote = LocalizedText("İstanbulkart veya temassız banka kartı gerekir.", "İstanbulkart or contactless bank card required."),
            frequency = LocalizedText("Her 20 dakikada bir (M11)", "Every 20 minutes (M11)"),
            operatingHours = LocalizedText("06:00 – 00:00", "06:00 – 00:00"),
            boardingPoint = LocalizedText("IST M11 Metro istasyonu (terminal çıkışı karşısı)", "IST M11 Metro station across from arrivals"),
            requirements =
              listOf(
                LocalizedText("İstanbulkart veya temassız kart gerekir.", "İstanbulkart or contactless card required."),
                LocalizedText("Vezneciler durağından çıkıp 4 dk yürüyerek Laleli-İstanbul Üniv. T1 tramvayına binin.", "Exit at Vezneciler and walk 4 min to Laleli T1 tram stop."),
              ),
            stops =
              listOf(
                TransitStop("İstanbul Havalimanı (M11)", isBoarding = true),
                TransitStop("Gayrettepe (M2 Yenikapı yönü aktarması)", isTransfer = true),
                TransitStop("Vezneciler (M2) → Laleli T1 Tramvayı", isTransfer = true),
                TransitStop(
                  "Sultanahmet / Beyazıt / Çemberlitaş (T1)",
                  note = LocalizedText("Tarihi Yarımada otelinizin yakınındaki durakta inin", "Get off at the tram stop closest to your Old City hotel"),
                  isDestinationGetOff = true,
                ),
              ),
            hotelArrivalTip =
              LocalizedText(
                "Beyazıt, Çemberlitaş, Sultanahmet ve Gülhane duraklarının tamamı Tarihi Yarımada otellerine yakındır; otelinizin adına göre T1 haritasını kontrol edin.",
                "Beyazıt, Çemberlitaş, Sultanahmet, and Gülhane stops all serve Old City hotels.",
              ),
          ),
        bus =
          BusOption(
            lines =
              listOf(
                BusLineDetail(
                  code = "HVİST-12",
                  operator = "Havaist",
                  routeTitle = LocalizedText("İstanbul Havalimanı – Aksaray / Beyazıt Meydanı", "Istanbul Airport – Aksaray / Beyazıt Square"),
                  boardingPlatform = LocalizedText("-2. Kat Ulaşım Katı, Havaist Peronu", "Level -2 Transportation Floor, Havaist Bay"),
                  durationText = LocalizedText("70–95 dakika", "70–95 minutes"),
                  frequencyText = LocalizedText("Her 30–40 dakikada bir (7/24)", "Every 30–40 minutes (24/7)"),
                  fareTry = 275,
                  cardRequirement = LocalizedText("Kredi kartı veya Havaist QR bilet ile ödenir.", "Pay via credit card on board or Havaist QR ticket."),
                  keyStops =
                    listOf(
                      TransitStop("İstanbul Havalimanı (-2. Kat)", isBoarding = true),
                      TransitStop("Ayvansaray / Ulubatlı"),
                      TransitStop(
                        "Aksaray Metro / Beyazıt Meydanı (Son Durak)",
                        note = LocalizedText("Burada inip T1 Tramvayına (Kabataş yönü) geçerek 2-3 durakta Sultanahmet'e ulaşın", "Get off here and take T1 Tram (Kabataş dir.) 2-3 stops to Sultanahmet"),
                        isDestinationGetOff = true,
                      ),
                    ),
                ),
              ),
            generalTip =
              LocalizedText(
                "HVİST-12 Aksaray/Beyazıt hattı Tarihi Yarımada'ya en yakın otobüs noktasıdır.",
                "HVİST-12 to Aksaray/Beyazıt drops you right at the edge of the Old City tram line.",
              ),
          ),
        taxi =
          TaxiOption(
            distanceKm = 46.0,
            durationNormal = LocalizedText("45–60 dakika", "45–60 minutes"),
            durationRushHour = LocalizedText("65–90 dakika", "65–90 minutes"),
            fareMinTry = 1520,
            fareMaxTry = 1950,
            pickupLocation = LocalizedText("IST Gelen Yolcu Taksi Sırası", "IST Arrivals Taxi Rank"),
            tollNotes = LocalizedText("Kuzey Marmara otoyolu kullanılırsa küçük geçiş ücreti eklenebilir.", "Small highway toll may apply if using Kuzey Marmara."),
            safetyTips =
              listOf(
                LocalizedText("Yaya bölgesi olan Sultanahmet sokaklarında taksiler en yakın caddede bırakır.", "Taxis drop off at the closest accessible street near pedestrianized Sultanahmet."),
              ),
          ),
        driverPhraseTr = "Merhaba, Sultanahmet'teki otelime gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
        driverPhraseEn = "Hello, I want to go to my hotel in Sultanahmet. Please turn on the taximeter.",
        transitStaffPhraseTr = "Affedersiniz, Aksaray veya Beyazıt'a giden Havaist nereden kalkıyor?",
        transitStaffPhraseEn = "Excuse me, where does the Havaist bus to Aksaray / Beyazıt depart?",
      ),
    )
}
