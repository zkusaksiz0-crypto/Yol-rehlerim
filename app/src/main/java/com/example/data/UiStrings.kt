package com.example.data

object UiStrings {
  fun tabRoutes(lang: AppLanguage) =
    LocalizedText("Rotalar", "Routes", "Routen", "路线", "المسارات", "Маршруты", "Itinéraires").get(lang)

  fun tabNearby(lang: AppLanguage) =
    LocalizedText("Çevrem", "Nearby", "In der Nähe", "周边", "بالقرب", "Рядом", "À proximité").get(lang)

  fun tabTaxi(lang: AppLanguage) =
    LocalizedText("Taksi", "Taxi", "Taxi", "出租车", "تاكسي", "Такси", "Taxi").get(lang)

  fun tabGuide(lang: AppLanguage) =
    LocalizedText("Rehberim", "Guide", "Ratgeber", "指南", "دليلي", "Гид", "Guide").get(lang)

  fun heroTitle(lang: AppLanguage) =
    LocalizedText(
      tr = "Türkiye Havalimanı & Şehir Ulaşım Rehberi",
      en = "Turkey Airport-to-Hotel Transit Guide",
      de = "Türkei Flughafen-zu-Hotel Reiseführer",
      zh = "土耳其机场至酒店交通指南",
      ar = "دليل المواصلات من المطار إلى الفندق في تركيا",
      ru = "Гид по транспорту из аэропорта в отель в Турции",
      fr = "Guide de transport aéroport-hôtel en Turquie",
    ).get(lang)

  fun heroSubtitle(lang: AppLanguage) =
    LocalizedText(
      tr = "Metro hatları, otobüs numaraları, inilecek duraklar ve ortalama taksi ücretleri.",
      en = "Exact metro lines, bus numbers, get-off stops, card rules & realistic taxi fares.",
      de = "Metrolinien, Busnummern, Ausstiegshaltestellen & geschätzte Taxipreise.",
      zh = "地铁线路、公交车次、下车站、交通卡及出租车参考车费。",
      ar = "خطوط المترو وأرقام الحافلات ومحطات النزول ومتوسط أجرة التاكسي.",
      ru = "Линии метро, номера автобусов, остановки выхода и тарифы такси.",
      fr = "Lignes de métro, bus, arrêts de descente et tarifs de taxi estimés.",
    ).get(lang)

  fun searchPlaceholder(lang: AppLanguage) =
    LocalizedText(
      tr = "Havalimanı, semt veya otel ara (örn: SAW, Pendik, Taksim)",
      en = "Search airport, district, or hotel (e.g. SAW, Pendik, Taksim)",
      de = "Flughafen, Bezirk oder Hotel suchen (z.B. SAW, Pendik)",
      zh = "搜索机场、区域或酒店（如 SAW、Pendik、Taksim）",
      ar = "ابحث عن المطار أو المنطقة أو الفندق (مثل SAW، Pendik)",
      ru = "Поиск аэропорта, района или отеля (напр. SAW, Pendik)",
      fr = "Rechercher un aéroport, quartier ou hôtel (ex. SAW, Pendik)",
    ).get(lang)

  fun allAirports(lang: AppLanguage) =
    LocalizedText("Tümü", "All Airports", "Alle", "全部", "الكل", "Все", "Tous").get(lang)

  fun featuredHeader(lang: AppLanguage) =
    LocalizedText(
      tr = "ÖRNEK ROTA REHBERİ · İSTANBUL ANADOLU",
      en = "FEATURED ROUTE GUIDE · ISTANBUL ASIAN SIDE",
      de = "EMPFOHLENE ROUTE · ISTANBUL ASIEN",
      zh = "推荐路线 · 伊斯坦布尔亚洲区",
      ar = "مسار مميز · إسطنبول الجانب الآسيوي",
      ru = "ПОПУЛЯРНЫЙ МАРШРУТ · СТАМБУЛ",
      fr = "ITINÉRAIRE VEDETTE · ISTANBUL ASIE",
    ).get(lang)

  fun featuredDesc(lang: AppLanguage) =
    LocalizedText(
      tr = "Pendik'teki otelinize M4 Metro, MR60/E-9/132H otobüsleri veya taksi ile tüm detaylar.",
      en = "Compare M4 Metro, MR60/E-9/132H buses, get-off stops, and taxi fares to Pendik.",
      de = "M4 Metro, Busse MR60/E-9/132H, Haltestellen und Taxipreise nach Pendik.",
      zh = "查看前往 Pendik 酒店的 M4 地铁、MR60/E-9/132H 公交下车站及出租车费。",
      ar = "قارن بين مترو M4 وحافلات MR60/E-9 ومحطات النزول وأجرة التاكسي إلى بنديك.",
      ru = "Метро M4, автобусы MR60/E-9/132H, остановки и такси до отелей Пендика.",
      fr = "Comparez métro M4, bus MR60/E-9, arrêts et tarifs taxi vers Pendik.",
    ).get(lang)

  fun routesCountLabel(count: Int, lang: AppLanguage): String =
    LocalizedText(
      tr = "Havalimanından Otele Rotalar ($count)",
      en = "Airport to Hotel Routes ($count)",
      de = "Flughafen-Hotel-Routen ($count)",
      zh = "机场至酒店路线 ($count)",
      ar = "مسارات المطار إلى الفندق ($count)",
      ru = "Маршруты из аэропорта ($count)",
      fr = "Trajets aéroport-hôtel ($count)",
    ).get(lang)

  fun noRoutesFound(lang: AppLanguage) =
    LocalizedText("Eşleşen rota bulunamadı", "No matching routes found", "Keine Routen gefunden", "未找到匹配路线", "لم يتم العثور على مسارات", "Маршруты не найдены", "Aucun itinéraire trouvé").get(lang)

  fun metroRail(lang: AppLanguage) =
    LocalizedText("Metro / Ray", "Metro / Rail", "Metro / Bahn", "地铁 / 轨道", "مترو / قطار", "Метро / ЖД", "Métro / Rail").get(lang)

  fun busLabel(lang: AppLanguage) =
    LocalizedText("Otobüs", "Bus", "Bus", "公交巴士", "حافلة", "Автобус", "Bus").get(lang)

  fun taxiLabel(lang: AppLanguage) =
    LocalizedText("Taksi", "Taxi", "Taxi", "出租车", "تاكسي", "Такси", "Taxi").get(lang)

  fun minutesShort(lang: AppLanguage) =
    LocalizedText("dk", "min", "Min", "分钟", "د", "мин", "min").get(lang)

  fun compareTransport(lang: AppLanguage) =
    LocalizedText(
      tr = "Ulaşım Seçeneğini Karşılaştır",
      en = "Compare Transport Options",
      de = "Verkehrsmittel vergleichen",
      zh = "比较交通方式",
      ar = "قارن خيارات المواصلات",
      ru = "Сравнить варианты проезда",
      fr = "Comparer les transports",
    ).get(lang)

  fun whatYouNeedMetro(lang: AppLanguage) =
    LocalizedText(
      tr = "Metroyla Gitmek İçin Ne Gerekli?",
      en = "What You Need to Ride the Metro",
      de = "Was Sie für die Metro brauchen",
      zh = "乘坐地铁需要准备什么？",
      ar = "ما الذي تحتاجه لركوب المترو؟",
      ru = "Что нужно для проезда в метро?",
      fr = "Ce qu'il faut pour prendre le métro",
    ).get(lang)

  fun boardingAtAirport(lang: AppLanguage) =
    LocalizedText(
      tr = "Havalimanında Nereden Binilir?",
      en = "Where to Board at Airport",
      de = "Einstieg am Flughafen",
      zh = "机场上车地点",
      ar = "أين تركب من المطار؟",
      ru = "Где сесть в аэропорту",
      fr = "Où monter à l'aéroport",
    ).get(lang)

  fun stopsAndGetOff(lang: AppLanguage) =
    LocalizedText(
      tr = "Durak Sırası ve İneceğiniz Durak",
      en = "Stations & Where to Get Off",
      de = "Haltestellen & Ausstieg",
      zh = "站点顺序及下车站",
      ar = "المحطات ومحطة النزول",
      ru = "Станции и где выходить",
      fr = "Stations et arrêt de descente",
    ).get(lang)

  fun getOffBadge(lang: AppLanguage) =
    LocalizedText("İNİLECEK DURAK", "GET OFF", "AUSSTEIGEN", "在此下车", "انزل هنا", "ВЫХОД ЗДЕСЬ", "DESCENDRE").get(lang)

  fun transferBadge(lang: AppLanguage) =
    LocalizedText("AKTARMA", "TRANSFER", "UMSTIEG", "换乘", "تحويل", "ПЕРЕСАДКА", "CORRESPONDANCE").get(lang)

  fun durationLabel(lang: AppLanguage) =
    LocalizedText("Süre", "Duration", "Dauer", "时长", "المدة", "Время", "Durée").get(lang)

  fun fareLabel(lang: AppLanguage) =
    LocalizedText("Ücret", "Fare", "Fahrpreis", "票价", "الأجرة", "Цена", "Tarif").get(lang)

  fun showToDriverHeader(lang: AppLanguage) =
    LocalizedText(
      tr = "Şoföre veya Görevliye Göster (Sesli Kart)",
      en = "Show to Driver / Staff (Voice Card)",
      de = "Dem Fahrer zeigen (Sprachkarte)",
      zh = "向司机或工作人员展示（语音卡）",
      ar = "اعرضه للسائق أو الموظف (بطاقة صوتية)",
      ru = "Показать водителю (голосовая карта)",
      fr = "Montrer au chauffeur (carte vocale)",
    ).get(lang)

  fun speakTurkishBtn(lang: AppLanguage) =
    LocalizedText("Sesli Oku", "Speak Turkish", "Vorlesen", "土耳其语播报", "نطق تركي", "Озвучить", "Lire en turc").get(lang)

  fun fullScreenBtn(lang: AppLanguage) =
    LocalizedText("Büyüt", "Full Screen", "Vollbild", "全屏", "ملء الشاشة", "На весь экран", "Plein écran").get(lang)

  fun nearbyTitle(lang: AppLanguage) =
    LocalizedText(
      tr = "Otel Çevresi & Şehir Gezisi",
      en = "Around Hotel & City Trips",
      de = "Umgebung & Stadtausflüge",
      zh = "酒店周边与市区出行",
      ar = "حول الفندق ورحلات المدينة",
      ru = "Рядом с отелем и поездки",
      fr = "Autour de l'hôtel et visites",
    ).get(lang)

  fun nearbySubtitle(lang: AppLanguage) =
    LocalizedText(
      tr = "1–1,5 km yürüme mesafesindeki mekanlar, güven/yorum kontrolü ve diğer semtlere en kolay ulaşım.",
      en = "Walkable spots within 1–1.5 km, live rating & trust check, and easiest district transit.",
      de = "Ziele in 1–1,5 km Gehweite, Bewertungs-Check & einfache Weiterfahrt.",
      zh = "1–1.5 公里步行好去处、餐厅信誉与评分查询，以及前往其他区最便捷交通。",
      ar = "أماكن على بُعد 1–1.5 كم مشياً، فحص الموثوقية والتقييمات، وأسهل المواصلات.",
      ru = "Места в 1–1,5 км пешком, проверка отзывов и удобный транспорт в другие районы.",
      fr = "Lieux à 1–1,5 km à pied, vérification des avis et trajets inter-quartiers.",
    ).get(lang)

  fun selectHotelAreaLabel(lang: AppLanguage) =
    LocalizedText(
      tr = "Konakladığınız Bölgeyi Seçin",
      en = "Where Is Your Hotel?",
      de = "Wo liegt Ihr Hotel?",
      zh = "选择您的酒店所在区域",
      ar = "اختر منطقة فندقك",
      ru = "Где расположен ваш отель?",
      fr = "Où se situe votre hôtel ?",
    ).get(lang)

  fun diningTrustHeader(lang: AppLanguage) =
    LocalizedText(
      tr = "Güvenilirlik, İlk Yemek & Canlı Puanlar (5★)",
      en = "Trust, First-Meal Safety & Live Ratings (5★)",
      de = "Vertrauen, Erstbesuch & Live-Bewertungen (5★)",
      zh = "餐厅信誉、首餐建议与实时评分 (5★)",
      ar = "الموثوقية وأول وجبة والتقييمات المباشرة (5★)",
      ru = "Надёжность, первый обед и живой рейтинг (5★)",
      fr = "Fiabilité, premier repas et avis en direct (5★)",
    ).get(lang)

  fun liveRatingPlatformNote(lang: AppLanguage) =
    LocalizedText(
      tr = "Yemeksepeti, GetirYemek ve Google Haritalar'daki güncel 5 yıldız ortalamasını ve yorumları tek dokunuşla açıp karşılaştırın:",
      en = "Open and compare live 5-star averages & recent reviews on Yemeksepeti, GetirYemek, and Google Maps:",
      de = "Aktuelle 5-Sterne-Bewertungen & Kommentare auf Yemeksepeti, GetirYemek und Google Maps ansehen:",
      zh = "一键打开 Yemeksepeti、GetirYemek 和 Google 地图查看真实五星评分与最新食客评价：",
      ar = "افتح وقارن التقييم من 5 نجوم والتعليقات مباشرة على Yemeksepeti وGetirYemek وخرائط Google:",
      ru = "Откройте актуальные оценки из 5 звёзд и отзывы на Yemeksepeti, GetirYemek и Google Картах:",
      fr = "Consultez les notes sur 5 étoiles et avis en direct sur Yemeksepeti, GetirYemek et Google Maps :",
    ).get(lang)

  fun taxiCalcTitle(lang: AppLanguage) =
    LocalizedText("Taksi Ücreti Hesaplayıcı", "Taxi Fare Estimator", "Taxipreis-Rechner", "出租车费计算器", "حاسبة أجرة التاكسي", "Калькулятор такси", "Calculateur de taxi").get(lang)

  fun savedGuideTitle(lang: AppLanguage) =
    LocalizedText("Kayıtlı Rotalar ve İniş Rehberi", "Saved Routes & Arrival Guide", "Gespeicherte Routen & Checkliste", "已保存路线与入境清单", "المسارات المحفوظة ودليل الوصول", "Сохранённые маршруты и памятка", "Trajets enregistrés et guide").get(lang)

  fun languagePickerTitle(lang: AppLanguage) =
    LocalizedText("Uygulama Dili", "App Language", "App-Sprache", "应用语言", "لغة التطبيق", "Язык приложения", "Langue de l'application").get(lang)

  fun systemLanguageAutoLabel(lang: AppLanguage) =
    LocalizedText(
      tr = "Telefon Dili (Otomatik)",
      en = "Phone Language (Auto)",
      de = "Telefonsprache (Auto)",
      zh = "跟随手机系统语言（自动）",
      ar = "لغة الهاتف (تلقائي)",
      ru = "Язык телефона (Авто)",
      fr = "Langue du téléphone (Auto)",
    ).get(lang)

  fun nearbyTabAll(lang: AppLanguage) =
    LocalizedText("Tümü", "All", "Alle", "全部", "الكل", "Все", "Tout").get(lang)

  fun nearbyTabWalk(lang: AppLanguage) =
    LocalizedText("1–1.5 km Çevre", "1–1.5 km Walk", "1–1,5 km", "步行圈", "مشي", "Рядом", "À pied").get(lang)

  fun nearbyTabTrips(lang: AppLanguage) =
    LocalizedText("Semt Gezileri", "District Trips", "Ausflüge", "跨区出行", "رحلات", "Районы", "Quartiers").get(lang)

  fun nearbyTabExchange(lang: AppLanguage) =
    LocalizedText("Döviz & Kurlar", "Exchange & FX", "Wechselstuben", "换汇与汇率", "الصرافة", "Обмен валют", "Change & Taux").get(lang)

  fun liveRatesTitle(lang: AppLanguage) =
    LocalizedText(
      tr = "Güncel Canlı Döviz Kurları (TRY)",
      en = "Live Currency Exchange Rates (TRY)",
      de = "Aktuelle Live-Wechselkurse (TRY)",
      zh = "实时外汇汇率 (土耳其里拉 TRY)",
      ar = "أسعار الصرف المباشرة (TRY)",
      ru = "Актуальные курсы валют (TRY)",
      fr = "Taux de change en direct (TRY)",
    ).get(lang)

  fun refreshLabel(lang: AppLanguage) =
    LocalizedText("Yenile", "Refresh", "Aktualisieren", "刷新", "تحديث", "Обновить", "Actualiser").get(lang)

  fun exchangeSpreadNote(lang: AppLanguage) =
    LocalizedText(
      tr = "Not: Aşağıdaki değerler canlı piyasa referans kurudur. Pendik veya şehir içi döviz bürolarının gişe 'Alış' fiyatı bu kura çok yakın olup (~%0,5–1,5 makas) şubenin anlık tabelasına göre değişir.",
      en = "Note: Values below show live market reference rates. Street exchange bureau cash 'Buy (Alış)' prices are typically 0.5%–1.5% lower and depend on each office's live board.",
      de = "Hinweis: Dies sind Live-Marktreferenzkurse. Der Schalter-Ankaufskurs ('Alış') liegt meist 0,5–1,5 % darunter.",
      zh = "提示：以下为实时市场参考汇率。市区兑换点柜台实际“买入价 (Alış)”通常略低约 0.5%–1.5%，以门店实时牌价为准。",
      ar = "ملاحظة: الأرقام أدناه هي أسعار السوق المرجعية المباشرة. سعر الشراء الفعلي في مكاتب الصرافة (Alış) يكون أقل عادة بنسبة 0.5%–1.5% حسب لوحة المكتب.",
      ru = "Примечание: указан живой рыночный курс. Наличный курс покупки («Alış») в обменниках обычно ниже на 0,5%–1,5% и зависит от конкретного табло.",
      fr = "Note : taux de référence du marché en direct. Le prix d'achat au guichet (« Alış ») est généralement inférieur de 0,5 à 1,5 %.",
    ).get(lang)

  fun converterLabel(lang: AppLanguage) =
    LocalizedText(
      tr = "Anlık Döviz → TL Hesaplayıcı",
      en = "Quick Currency → TRY Converter",
      de = "Schnellrechner Fremdwährung → TRY",
      zh = "实时外币 → 土耳其里拉换算",
      ar = "محول العملات المباشر ← ليرة",
      ru = "Конвертер валюты → TRY",
      fr = "Convertisseur devises → TRY",
    ).get(lang)

  fun bureausHeader(areaName: String, lang: AppLanguage) =
    LocalizedText(
      tr = "Döviz Büroları ve Saatleri ($areaName)",
      en = "Exchange Bureaus & Hours ($areaName)",
      de = "Wechselstuben & Öffnungszeiten ($areaName)",
      zh = "兑换点及营业时间 ($areaName)",
      ar = "مكاتب الصرافة وساعات العمل ($areaName)",
      ru = "Обменники и часы работы ($areaName)",
      fr = "Bureaux de change et horaires ($areaName)",
    ).get(lang)

  fun weekdaysLabel(lang: AppLanguage) =
    LocalizedText("Hafta içi", "Weekdays", "Mo–Fr", "工作日", "أيام العمل", "Будни", "Semaine").get(lang)

  fun saturdayLabel(lang: AppLanguage) =
    LocalizedText("Cumartesi", "Saturday", "Samstag", "周六", "السبت", "Суббота", "Samedi").get(lang)

  fun sundayLabel(lang: AppLanguage) =
    LocalizedText("Pazar", "Sunday", "Sonntag", "周日", "الأحد", "Воскресенье", "Dimanche").get(lang)

  fun openOnMapsBtn(lang: AppLanguage) =
    LocalizedText(
      tr = "Haritada Konum & Canlı Saatler",
      en = "Open Live Map & Hours",
      de = "Live-Karte & Zeiten öffnen",
      zh = "在地图中查看位置与营业状态",
      ar = "افتح الخريطة وساعات العمل",
      ru = "Открыть карту и часы работы",
      fr = "Voir carte et horaires en direct",
    ).get(lang)

  fun transitCardGuideTitle(cardName: String, lang: AppLanguage) =
    LocalizedText(
      tr = "Gerekli Ulaşım Kartı: $cardName",
      en = "Required Transit Card: $cardName",
      de = "Erforderliche Fahrkarte: $cardName",
      zh = "所需交通卡：$cardName",
      ar = "بطاقة المواصلات المطلوبة: $cardName",
      ru = "Необходимая карта: $cardName",
      fr = "Carte de transport requise : $cardName",
    ).get(lang)

  fun howToGetCardLabel(lang: AppLanguage) =
    LocalizedText(
      tr = "Nasıl Elde Edilir?",
      en = "How to Get It",
      de = "Wie bekomme ich sie?",
      zh = "如何获取？",
      ar = "كيف تحصل عليها؟",
      ru = "Как получить карту?",
      fr = "Comment l'obtenir ?",
    ).get(lang)

  fun digitalAppLabel(appName: String, lang: AppLanguage) =
    LocalizedText(
      tr = "Dijital Uygulama: $appName",
      en = "Digital App: $appName",
      de = "Digitale App: $appName",
      zh = "官方电子应用：$appName",
      ar = "التطبيق الرقمي: $appName",
      ru = "Мобильное приложение: $appName",
      fr = "Application officielle : $appName",
    ).get(lang)

  fun openPlayStoreBtn(appName: String, lang: AppLanguage) =
    LocalizedText(
      tr = "Google Play'de Aç: $appName",
      en = "Open in Google Play: $appName",
      de = "Bei Google Play öffnen: $appName",
      zh = "在 Google Play 打开：$appName",
      ar = "افتح في Google Play: $appName",
      ru = "Открыть в Google Play: $appName",
      fr = "Ouvrir sur Google Play : $appName",
    ).get(lang)
}
