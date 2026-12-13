package com.example.data

object ExchangeAndCardsData {

  val transitCards: List<CityTransitCardInfo> =
    listOf(
      CityTransitCardInfo(
        cityKey = "istanbul",
        cityLabel = LocalizedText("İstanbul", "Istanbul", "Istanbul", "伊斯坦布尔", "إسطنبول", "Стамбул", "Istanbul"),
        cardName = "İstanbulkart",
        cardApproxCostTry = 130,
        howToObtain =
          LocalizedText(
            tr = "Havalimanı Metro/otobüs çıkışındaki sarı veya mavi Biletmatik cihazlarından nakit ya da kredi kartıyla 'Anonim İstanbulkart' (~130 ₺ kart bedeli + bakiye) alınabilir. Ayrıca turnike ve otobüslerde temassız Visa/Mastercard da geçer (ücret biraz daha yüksektir).",
            en = "Buy an Anonymous İstanbulkart at yellow/blue Biletmatik kiosks at airport metro & bus exits (~130 TRY card fee + top-up; cash or card). Contactless Visa/Mastercard also works at turnstiles for slightly higher fares.",
            de = "Kaufen Sie eine anonyme İstanbulkart an den gelben/blauen Biletmatik-Automaten am Flughafen (~130 TRY Pfand + Guthaben). Kontaktlose Visa/Mastercard funktioniert ebenfalls.",
            zh = "可在机场地铁/公交出口的黄/蓝色 Biletmatik 自动售卡机购买不记名 İstanbulkart（卡费约 130 ₺ + 充值）。也可直接刷非接触式 Visa/Mastercard 银行卡。",
            ar = "يمكنك شراء بطاقة İstanbulkart مجهولة الهوية من أجهزة Biletmatik الصفراء أو الزرقاء عند مخارج المطار (~130 ليرة + رصيد)، كما تعمل بطاقات Visa/Mastercard اللاتلامسية.",
            ru = "Купите анонимную карту İstanbulkart в жёлтых/синих автоматах Biletmatik у выхода из аэропорта (~130 TRY + пополнение). Также принимаются бесконтактные Visa/Mastercard.",
            fr = "Achetez une İstanbulkart anonyme aux bornes jaunes/bleues Biletmatik à la sortie de l'aéroport (~130 TRY + solde). Les cartes sans contact Visa/Mastercard fonctionnent aussi.",
          ),
        digitalAppName = "İstanbulkart Mobil",
        digitalFeatures =
          LocalizedText(
            tr = "Fiziksel kart almadan telefonunuzla QR kod okutup metro, Marmaray, otobüs ve vapurdan geçebilir; banka kartıyla bakiye yükleyebilirsiniz.",
            en = "Board metro, Marmaray, buses, and ferries via phone QR code without carrying a physical card, and top up online via bank card.",
            de = "Per QR-Code am Handy ohne physische Karte durch Metro, Marmaray, Bus und Fähre fahren und Guthaben laden.",
            zh = "无需实体卡，直接在手机上使用二维码乘坐地铁、马尔马拉铁路、公交和渡轮，并可在线充值。",
            ar = "ادفع عبر رمز QR من هاتفك في المترو ومرمراي والحافلات والعبارات دون الحاجة لبطاقة بلاستيكية.",
            ru = "Проходите через турникеты метро, Marmaray, автобусов и паромов по QR-коду с телефона без пластиковой карты.",
            fr = "Passez les portiques du métro, Marmaray, bus et ferries par QR code sans carte physique et rechargez en ligne.",
          ),
        playStorePackageId = "com.belbim.istanbulkart",
      ),
      CityTransitCardInfo(
        cityKey = "antalya",
        cityLabel = LocalizedText("Antalya", "Antalya", "Antalya", "安塔利亚", "أنطاليا", "Анталья", "Antalya"),
        cardName = "AntalyaKart",
        cardApproxCostTry = 100,
        howToObtain =
          LocalizedText(
            tr = "Antalya Havalimanı AntRay tramvay istasyonundaki Antalyakart otomatlarından veya merkezdeki yetkili büfelerden temin edilir. Araç içi validatörlerde temassız Visa/Mastercard da doğrudan geçerlidir.",
            en = "Available at Antalyakart vending kiosks at Antalya Airport AntRay station and city kiosks. Contactless Visa/Mastercard bank cards also work directly on trams and buses.",
            de = "Erhältlich an Antalyakart-Automaten an der Flughafen-AntRay-Station. Kontaktlose Visa/Mastercard funktioniert direkt.",
            zh = "可在安塔利亚机场 AntRay 有轨电车站的 Antalyakart 售卡机购买；也可直接在电车和公交刷 Visa/Mastercard。",
            ar = "متوفرة في أجهزة Antalyakart بمحطة ترام المطار وأكشاك المدينة. كما تقبل الحافلات والترام البطاقات البنكية اللاتلامسية.",
            ru = "Продаётся в автоматах Antalyakart на станции трамвая AntRay в аэропорту. В транспорте также работают бесконтактные Visa/Mastercard.",
            fr = "Disponible aux bornes Antalyakart de la station AntRay de l'aéroport. Les cartes sans contact Visa/Mastercard fonctionnent directement.",
          ),
        digitalAppName = "Antalyakart Mobil",
        digitalFeatures =
          LocalizedText(
            tr = "QR/NFC ile biniş, anlık otobüs/AntRay varış süreleri ve online TL bakiye yükleme sunar.",
            en = "Supports mobile QR/NFC boarding, live bus/AntRay arrival times, and online balance top-ups.",
            de = "Bietet QR/NFC-Zugang, Live-Ankunftszeiten und Online-Aufladung.",
            zh = "支持手机扫码/NFC乘车、实时公交与电车到站查询及在线充值。",
            ar = "يدعم الصعود عبر QR/NFC ومواعيد وصول الحافلات والترام مباشرة والشحن عبر الإنترنت.",
            ru = "Оплата по QR/NFC, расписание автобусов и AntRay в реальном времени, пополнение баланса.",
            fr = "Accès par QR/NFC, horaires en direct des bus/AntRay et recharge en ligne.",
          ),
        playStorePackageId = "kentkart.mobile.antalyakart",
      ),
      CityTransitCardInfo(
        cityKey = "ankara",
        cityLabel = LocalizedText("Ankara", "Ankara", "Ankara", "安卡拉", "أنقرة", "Анкара", "Ankara"),
        cardName = "Ankarakart / Başkentkart",
        cardApproxCostTry = 120,
        howToObtain =
          LocalizedText(
            tr = "Kızılay ve Ankara metro istasyonlarındaki Kiosk cihazlarından veya EGO gişelerinden fiziksel Ankarakart alabilirsiniz. Metro ve EGO otobüslerinde temassız banka/kredi kartı da geçerlidir.",
            en = "Buy an Ankarakart from kiosks or EGO desks inside metro stations like Kızılay. Contactless bank cards also tap directly at Ankara metro and EGO bus validators.",
            de = "Kaufen Sie eine Ankarakart an Kiosken in Metro-Stationen wie Kızılay. Kontaktlose Bankkarten werden ebenfalls akzeptiert.",
            zh = "可在 Kızılay 等地铁站自助机或 EGO 柜台购买 Ankarakart，也可直接使用非接触式银行卡刷卡乘车。",
            ar = "تُشترى Ankarakart من أكشاك محطات المترو مثل كيزيلاي، كما يمكن الدفع مباشرة بالبطاقات البنكية اللاتلامسية.",
            ru = "Ankarakart продаётся в киосках и кассах на станциях метро (например, Kızılay). Бесконтактные банковские карты также принимаются.",
            fr = "Achetez une Ankarakart aux guichets/bornes du métro (ex. Kızılay). Les cartes bancaires sans contact passent directement.",
          ),
        digitalAppName = "EGO Cep'te",
        digitalFeatures =
          LocalizedText(
            tr = "Ankara'da tüm EGO otobüsleri, metro/Ankaray hatları, anlık durak süreleri ve mobil NFC/bakiye işlemleri için resmi uygulamadır.",
            en = "Official Ankara transit app for live EGO bus tracking, metro/Ankaray routes, and mobile card balance/NFC.",
            de = "Offizielle Ankara-App für EGO-Bus-Tracking, Metro/Ankaray-Linien und Kartenaufladung.",
            zh = "安卡拉官方交通应用，提供实时 EGO 公交追踪、地铁线路查询与手机卡管理。",
            ar = "التطبيق الرسمي لمواصلات أنقرة لمتابعة حافلات EGO لحظياً وخطوط المترو وإدارة البطاقة.",
            ru = "Официальное приложение Анкары для отслеживания автобусов EGO, схем метро и пополнения карты.",
            fr = "Application officielle d'Ankara pour le suivi des bus EGO, lignes de métro et solde mobile.",
          ),
        playStorePackageId = "com.ego.android",
      ),
      CityTransitCardInfo(
        cityKey = "izmir",
        cityLabel = LocalizedText("İzmir", "Izmir", "Izmir", "伊兹密尔", "إزمير", "Измир", "Izmir"),
        cardName = "İzmirim Kart",
        cardApproxCostTry = 100,
        howToObtain =
          LocalizedText(
            tr = "Adnan Menderes Havalimanı İZBAN istasyonundaki Biletmatik cihazlarından veya gişelerden İzmirim Kart alınabilir. İZBAN'da giriş-çıkışta kart okutulduğu için bakiye yüksek tutulmalıdır (temassız banka kartı da çalışır).",
            en = "Buy İzmirim Kart at Biletmatik kiosks inside İzmir Airport İZBAN station. Keep sufficient balance because İZBAN taps on both entry and exit (contactless Visa/Mastercard also supported).",
            de = "Erhältlich an Biletmatik-Automaten am Flughafen-İZBAN-Bahnhof. Wegen Ein-/Auschecken genügend Guthaben aufladen.",
            zh = "可在伊兹密尔机场 İZBAN 车站的 Biletmatik 购卡。İZBAN 进出站均需刷卡，请保留充足余额（也支持非接触银行卡）。",
            ar = "تُشترى من أجهزة Biletmatik في محطة İZBAN بالمطار. يُنصح بوجود رصيد كافٍ لأن قطار İZBAN يخصم عند الدخول والخروج.",
            ru = "Покупается в автоматах Biletmatik на станции İZBAN в аэропорту. Держите достаточный баланс (списание при входе и выходе).",
            fr = "Disponible aux bornes Biletmatik de la gare İZBAN de l'aéroport. Gardez un solde suffisant pour l'entrée et la sortie.",
          ),
        digitalAppName = "İzmirim Kart - Dijital Kart",
        digitalFeatures =
          LocalizedText(
            tr = "Uygulama içinde ücretsiz sanal/dijital İzmirim Kart oluşturup QR kod ile İZBAN, Metro, Tramvay, ESHOT ve vapura binebilirsiniz.",
            en = "Create a free digital İzmirim Kart in-app and ride İZBAN, Metro, Tram, buses, and ferries using QR code.",
            de = "Digitale İzmirim Kart direkt in der App erstellen und per QR-Code nutzen.",
            zh = "在应用内免费开通电子 İzmirim Kart，刷二维码即可乘坐 İZBAN、地铁、电车、公交和渡轮。",
            ar = "أنشئ بطاقة رقمية مجانية داخل التطبيق واستقل المترو والترام وİZBAN والعبارات برمز QR.",
            ru = "Создайте бесплатную цифровую карту в приложении и оплачивайте проезд по QR-коду.",
            fr = "Créez une carte numérique gratuite dans l'app et voyagez par QR code.",
          ),
        playStorePackageId = "com.asis.izmirimkart",
      ),
    )

  fun getTransitCardByCityKey(cityKey: String): CityTransitCardInfo =
    transitCards.find { it.cityKey == cityKey } ?: transitCards.first()

  fun getTransitCardForHubOrArea(id: String): CityTransitCardInfo {
    val lower = id.lowercase()
    return when {
      lower.contains("ayt") || lower.contains("antalya") -> getTransitCardByCityKey("antalya")
      lower.contains("esb") || lower.contains("ankara") -> getTransitCardByCityKey("ankara")
      lower.contains("adb") || lower.contains("izmir") -> getTransitCardByCityKey("izmir")
      else -> getTransitCardByCityKey("istanbul")
    }
  }

  val exchangeBureaus: List<ExchangeBureauInfo> =
    listOf(
      // Pendik
      ExchangeBureauInfo(
        id = "pendik_carsi_doviz",
        areaId = "pendik",
        name = "Pendik Çarşı & Gazipaşa Cd. Döviz Büroları",
        districtNote =
          LocalizedText(
            tr = "Pendik YHT ve M4 metro çıkışına 4–7 dk yürüme mesafesinde (Batı / Doğu Mah. çarşı içi yetkili A grubu döviz büroları).",
            en = "4–7 min walk from Pendik YHT & M4 Metro exit along the central Pendik market streets (licensed Type-A exchange offices).",
            de = "4–7 Min. zu Fuß vom Bahnhof Pendik YHT/M4 im zentralen Einkaufsviertel (lizenzierte Wechselstuben).",
            zh = "距离 Pendik 高铁站和 M4 地铁口步行 4–7 分钟，位于中心商业街的持牌正规兑换点。",
            ar = "على بُعد 4–7 دقائق مشياً من محطة Pendik ومترو M4 داخل السوق المركزي (مكاتب صرافة مرخصة).",
            ru = "4–7 минут пешком от вокзала Pendik YHT и метро M4 в центре района (лицензированные обменники).",
            fr = "À 4–7 min à pied de la gare Pendik YHT/M4 dans les rues commerçantes (bureaux agréés).",
          ),
        weekdayHours = LocalizedText("09:00 – 19:00", "09:00 – 19:00", "09:00 – 19:00", "09:00 – 19:00", "09:00 – 19:00", "09:00 – 19:00", "09:00 – 19:00"),
        saturdayHours = LocalizedText("09:30 – 17:30", "09:30 – 17:30", "09:30 – 17:30", "09:30 – 17:30", "09:30 – 17:30", "09:30 – 17:30", "09:30 – 17:30"),
        sundayHours = LocalizedText("Çoğu büro kapalı (Acil için SAW 7/24)", "Mostly closed (Use SAW 24/7)", "Meist geschlossen (SAW 24/7)", "多数周日休息（可去 SAW 机场 24 小时柜台）", "مغلق غالباً (مطار صبيحة 24/7)", "Обычно закрыто (SAW 24/7)", "Souvent fermé (SAW 24h/24)"),
        commissionTip =
          LocalizedText(
            tr = "Havalimanına göre çok daha düşük makasla alım yaparlar. İşlem öncesi LED tabeladaki 'Alış (Buy)' kurunu ve 'Komisyonsuz / No Commission' ibaresini kontrol edin; yüksek tutarda pasaport isteyebilirler.",
            en = "Much tighter spread than airport desks. Check the LED board 'Alış (Buy)' rate & 'No Commission' sign before handing cash; bring passport for larger amounts.",
            de = "Deutlich bessere Kurse als am Flughafen. Auf 'Alış (Buy)' und 'No Commission' auf der Tafel achten; Reisepass mitnehmen.",
            zh = "汇率点差比机场划算得多。换汇前请看清电子屏上的 'Alış (买入价)' 和 'No Commission（无手续费）'，大额换汇需携带护照。",
            ar = "سعر أفضل بكثير من المطار. تحقق من سعر الشراء (Alış) وعبارة بدون عمولة على اللوحة قبل التبديل وأحضر جواز السفر.",
            ru = "Выгоднее аэропорта. Смотрите на табло колонку «Alış (Покупка)» и надпись «No Commission»; для крупных сумм нужен паспорт.",
            fr = "Taux bien meilleurs qu'à l'aéroport. Vérifiez le taux 'Alış (Achat)' et 'No Commission' sur le panneau ; passeport parfois demandé.",
          ),
        mapsQuery = "Pendik Döviz Bürosu İstanbul",
      ),
      ExchangeBureauInfo(
        id = "pendik_saw_24h",
        areaId = "pendik",
        name = "Sabiha Gökçen Havalimanı (SAW) 7/24 Döviz",
        districtNote =
          LocalizedText(
            tr = "Pendik otellerine 15–20 dk (M4 Metro ile 4 durak) uzaklıkta, Pazar ve gece dahil kesintisiz açık gişeler.",
            en = "Inside SAW terminal (15–20 min / 4 metro stops from Pendik); open nonstop including nights and Sundays.",
            de = "Im Terminal SAW (4 Metro-Stationen von Pendik); rund um die Uhr auch sonntags geöffnet.",
            zh = "位于萨比哈机场航站楼内（距 Pendik 4 站地铁），全年 24 小时含周日照常营业。",
            ar = "داخل مطار صبيحة (4 محطات مترو من بنديك)؛ يعمل 24 ساعة حتى يوم الأحد.",
            ru = "В терминале SAW (4 остановки метро от Пендика); работает круглосуточно без выходных.",
            fr = "Dans le terminal SAW (4 stations de métro depuis Pendik) ; ouvert 24h/24 et le dimanche.",
          ),
        weekdayHours = LocalizedText("00:00 – 24:00 (7/24)", "00:00 – 24:00 (24/7)", "24/7 geöffnet", "24 小时营业", "24/7 مفتوح دائماً", "Круглосуточно 24/7", "Ouvert 24h/24"),
        saturdayHours = LocalizedText("00:00 – 24:00 (7/24)", "00:00 – 24:00 (24/7)", "24/7 geöffnet", "24 小时营业", "24/7 مفتوح دائماً", "Круглосуточно 24/7", "Ouvert 24h/24"),
        sundayHours = LocalizedText("00:00 – 24:00 (7/24)", "00:00 – 24:00 (24/7)", "24/7 geöffnet", "24 小时营业", "24/7 مفتوح دائماً", "Круглосуточно 24/7", "Ouvert 24h/24"),
        is24Hours = true,
        commissionTip =
          LocalizedText(
            tr = "Havalimanı döviz gişelerinde makas daha geniştir — gece inişinde sadece taksi/kart için küçük miktar (50–100 $/€) bozdurup kalanını Pendik Çarşı'da bozdurun.",
            en = "Airport desks have wider spreads — exchange just $50–100 for transit/first night, then change the rest in central Pendik.",
            de = "Flughafenschalter haben höhere Spannen — nur 50–100 $/€ für den Start wechseln, den Rest in Pendik.",
            zh = "机场汇率点差较大——建议仅兑换 50–100 美元/欧元用于打车和首晚，大额次日去 Pendik 市区兑换。",
            ar = "أسعار المطار أقل تنافسية — بدّل 50–100 دولاراً فقط للمواصلات ثم بدّل الباقي في سوق بنديك.",
            ru = "Курс в аэропорту менее выгодный — поменяйте 50–100 $/€ на первое время, остальное в центре Пендика.",
            fr = "Taux plus larges à l'aéroport — changez juste 50–100 $/€ au début, puis le reste au centre de Pendik.",
          ),
        mapsQuery = "Sabiha Gökçen Havalimanı Döviz",
      ),
      // Kadıköy
      ExchangeBureauInfo(
        id = "kadikoy_alti_yol",
        areaId = "kadikoy",
        name = "Kadıköy Altıyol & Söğütlüçeşme Döviz Büroları",
        districtNote =
          LocalizedText(
            tr = "Boğa Heykeli ve Söğütlüçeşme Caddesi boyunca yan yana yüksek rekabetli döviz büroları.",
            en = "High-competition exchange offices lined along Söğütlüçeşme St & Altıyol Bull Statue.",
            de = "Wettbewerbsstarke Wechselstuben entlang der Söğütlüçeşme-Straße & Altıyol.",
            zh = "位于 Kadıköy 公牛雕像与 Söğütlüçeşme 大街沿线，多家汇兑商竞争充分、汇率优。",
            ar = "مكاتب صرافة متنافسة بأسعار ممتازة على شارع Söğütlüçeşme وتمثال الثور.",
            ru = "Обменники с высокой конкуренцией и хорошим курсом вдоль улицы Söğütlüçeşme и у статуи Быка.",
            fr = "Bureaux de change compétitifs le long de Söğütlüçeşme et près de la statue du Taureau.",
          ),
        weekdayHours = LocalizedText("09:00 – 19:30", "09:00 – 19:30", "09:00 – 19:30", "09:00 – 19:30", "09:00 – 19:30", "09:00 – 19:30", "09:00 – 19:30"),
        saturdayHours = LocalizedText("09:30 – 18:30", "09:30 – 18:30", "09:30 – 18:30", "09:30 – 18:30", "09:30 – 18:30", "09:30 – 18:30", "09:30 – 18:30"),
        sundayHours = LocalizedText("Bazı şubeler 11:00 – 17:00 açık", "Selected shops open 11:00 – 17:00", "Einzelne 11:00 – 17:00", "部分门店周日 11:00 – 17:00 营业", "بعض الفروع 11:00 – 17:00", "Отдельные пункты 11:00 – 17:00", "Certains ouverts 11:00 – 17:00"),
        commissionTip =
          LocalizedText(
            tr = "İstanbul Anadolu yakasının en rekabetçi kurlarından biridir; 2-3 komşu tabelayı karşılaştırıp girin.",
            en = "Among the sharpest rates on the Asian side; compare 2–3 neighboring LED boards before stepping in.",
            de = "Sehr gute Kurse auf der asiatischen Seite; 2–3 Tafeln vergleichen.",
            zh = "伊斯坦布尔亚洲区汇率最划算的地段之一，可先对比相邻两三家的招牌汇率。",
            ar = "من أفضل الأسعار في الجانب الآسيوي؛ قارن بين لوحتين أو ثلاث قبل الدخول.",
            ru = "Один из лучших курсов в азиатской части — сравните 2–3 соседних табло.",
            fr = "Parmi les meilleurs taux de la rive asiatique ; comparez 2–3 enseignes voisines.",
          ),
        mapsQuery = "Kadıköy Altıyol Döviz Bürosu İstanbul",
      ),
      // Taksim
      ExchangeBureauInfo(
        id = "taksim_istiklal",
        areaId = "taksim",
        name = "Taksim Meydanı & İstiklal Cd. Döviz Büroları",
        districtNote =
          LocalizedText(
            tr = "Meydan çıkışı ve İstiklal Caddesi başındaki yetkili döviz noktaları.",
            en = "Licensed exchange offices around Taksim Square and the upper İstiklal Avenue.",
            de = "Wechselstuben am Taksim-Platz und Anfang der İstiklal-Straße.",
            zh = "位于塔克西姆广场出口及独立大街入口处的持牌兑换点。",
            ar = "مكاتب صرافة مرخصة في ساحة تقسيم وبداية شارع الاستقلال.",
            ru = "Обменники на площади Таксим и в начале улицы Истикляль.",
            fr = "Bureaux agréés place Taksim et en haut de l'avenue İstiklal.",
          ),
        weekdayHours = LocalizedText("09:00 – 21:00", "09:00 – 21:00", "09:00 – 21:00", "09:00 – 21:00", "09:00 – 21:00", "09:00 – 21:00", "09:00 – 21:00"),
        saturdayHours = LocalizedText("09:30 – 21:00", "09:30 – 21:00", "09:30 – 21:00", "09:30 – 21:00", "09:30 – 21:00", "09:30 – 21:00", "09:30 – 21:00"),
        sundayHours = LocalizedText("10:30 – 19:30 (Turistik bürolar)", "10:30 – 19:30 (Selected offices)", "10:30 – 19:30", "10:30 – 19:30（部分营业）", "10:30 – 19:30", "10:30 – 19:30", "10:30 – 19:30"),
        commissionTip =
          LocalizedText(
            tr = "Taksim'de ilk 100 metredeki bürolar bazen daha düşük kur verebilir; 100 m içerideki ara sokak büroları daha iyi Alış fiyatı sunar.",
            en = "Side-street bureaus 100 m off Taksim Square typically offer noticeably better rates than square-front booths.",
            de = "Wechselstuben in den Seitenstraßen 100 m entfernt bieten oft bessere Kurse.",
            zh = "距广场 100 米的支巷兑换点汇率通常比广场正门窗口更好，注意避开隐性手续费。",
            ar = "المكاتب في الشوارع الجانبية بعد 100 متر غالباً ما تعطي سعراً أفضل من أكشاك الساحة.",
            ru = "В переулках в 100 метрах от площади курс обычно ощутимо выгоднее.",
            fr = "Les bureaux dans les rues adjacentes à 100 m offrent souvent de meilleurs taux.",
          ),
        mapsQuery = "Taksim Döviz Bürosu İstanbul",
      ),
      // Sultanahmet
      ExchangeBureauInfo(
        id = "sultanahmet_kapalicarsi",
        areaId = "sultanahmet",
        name = "Kapalıçarşı & Sirkeci Döviz Büroları",
        districtNote =
          LocalizedText(
            tr = "Sultanahmet'ten tramvayla 2 durak (Çemberlitaş/Beyazıt) veya 10 dk yürüyüşle Türkiye'nin en yoğun döviz piyasası.",
            en = "2 tram stops or 10 min walk via Çemberlitaş — Turkey's sharpest cash exchange hub.",
            de = "2 Tram-Haltestellen entfernt beim Großen Basar — bester Kurs der Stadt.",
            zh = "乘电车 2 站或步行 10 分钟至大巴扎/Sirkeci，全土耳其点差最小、汇率最集中的现钞兑换区。",
            ar = "محطتا ترام أو 10 دقائق مشياً إلى البازار الكبير — أفضل مركز صرافة في تركيا.",
            ru = "2 остановки трамвая до Гранд-Базара и Сиркеджи — самый выгодный курс в стране.",
            fr = "À 2 arrêts de tram (Grand Bazar) — les taux les plus serrés de Turquie.",
          ),
        weekdayHours = LocalizedText("08:30 – 19:00", "08:30 – 19:00", "08:30 – 19:00", "08:30 – 19:00", "08:30 – 19:00", "08:30 – 19:00", "08:30 – 19:00"),
        saturdayHours = LocalizedText("09:00 – 18:00", "09:00 – 18:00", "09:00 – 18:00", "09:00 – 18:00", "09:00 – 18:00", "09:00 – 18:00", "09:00 – 18:00"),
        sundayHours = LocalizedText("Kapalıçarşı kapalı (Sirkeci/Divanyolu açık)", "Bazaar closed (Sirkeci booths open)", "Basar zu (Sirkeci offen)", "大巴扎休息（Sirkeci 沿街部分营业）", "البازار مغلق (سيركجي مفتوح)", "Базар закрыт (Сиркеджи открыт)", "Bazar fermé (Sirkeci ouvert)"),
        commissionTip =
          LocalizedText(
            tr = "Kapalıçarşı içindeki 'Döviz' tabelalı resmi bürolar komisyonsuz en yüksek TL Alış fiyatını verir.",
            en = "Official booths inside Grand Bazaar offer zero-commission rates very close to live market mid-rate.",
            de = "Offizielle Stände im Großen Basar zahlen sehr marktnah ohne Provision.",
            zh = "大巴扎内正规挂牌兑换点零手续费，买入价极为接近实时市场中间价。",
            ar = "المكاتب الرسمية داخل البازار الكبير بدون عمولة وبأسعار قريبة جداً من السوق العالمي.",
            ru = "Официальные обменники у Гранд-Базара работают без комиссии по максимально выгодному курсу.",
            fr = "Les bureaux officiels du Grand Bazar offrent des taux sans commission très proches du marché.",
          ),
        mapsQuery = "Kapalıçarşı Döviz Bürosu İstanbul",
      ),
      // Antalya
      ExchangeBureauInfo(
        id = "antalya_kapaliyol",
        areaId = "antalya_kaleici",
        name = "Kaleiçi & Kazım Özalp (Kapalıyol) Döviz",
        districtNote =
          LocalizedText(
            tr = "Kaleiçi Saat Kulesi ve Cumhuriyet Meydanı'na 3–6 dk yürüme mesafesinde merkez döviz büroları.",
            en = "3–6 min walk from Clock Tower & Cumhuriyet Square along Kapalıyol pedestrian street.",
            de = "3–6 Min. vom Uhrturm in der Fußgängerzone Kapalıyol.",
            zh = "距离钟楼广场步行 3–6 分钟，位于 Kapalıyol 步行街沿线。",
            ar = "على بُعد 3–6 دقائق مشياً من برج الساعة وساحة الجمهورية.",
            ru = "3–6 минут пешком от Часовой башни по пешеходной улице Капалыйол.",
            fr = "À 3–6 min à pied de la Tour de l'Horloge sur la rue piétonne Kapalıyol.",
          ),
        weekdayHours = LocalizedText("09:00 – 20:00", "09:00 – 20:00", "09:00 – 20:00", "09:00 – 20:00", "09:00 – 20:00", "09:00 – 20:00", "09:00 – 20:00"),
        saturdayHours = LocalizedText("09:30 – 19:30", "09:30 – 19:30", "09:30 – 19:30", "09:30 – 19:30", "09:30 – 19:30", "09:30 – 19:30", "09:30 – 19:30"),
        sundayHours = LocalizedText("10:30 – 18:00 (Yaz sezonu açık)", "10:30 – 18:00 (Tourist season)", "10:30 – 18:00", "10:30 – 18:00（旅游季营业）", "10:30 – 18:00", "10:30 – 18:00", "10:30 – 18:00"),
        commissionTip =
          LocalizedText(
            tr = "EUR, USD ve GBP çok yaygındır; ödeme yaparken kasada daima TL ödeyin (EUR/USD ile dükkân içi çeviri pahalıya gelir).",
            en = "USD, EUR & GBP widely accepted; always pay shop bills in TRY rather than letting stores convert cash at checkout.",
            de = "USD, EUR & GBP überall wechselbar; in Läden immer direkt in TRY zahlen.",
            zh = "美元、欧元和英镑兑换十分普遍；购物餐饮建议先换成里拉结算，避免商户私下折算汇率受损。",
            ar = "الدولار واليورو والإسترليني مقبولة على نطاق واسع؛ ادفع دائماً بالليرة في المتاجر.",
            ru = "В магазинах всегда выгоднее платить лирами, обменяв USD/EUR/GBP в обменнике.",
            fr = "USD, EUR et GBP courants ; payez toujours vos achats en TRY après avoir changé en bureau.",
          ),
        mapsQuery = "Antalya Kaleiçi Döviz Bürosu",
      ),
      // Ankara
      ExchangeBureauInfo(
        id = "ankara_izmir_cd",
        areaId = "ankara_kizilay",
        name = "Kızılay İzmir Caddesi & Tuna Cd. Döviz",
        districtNote =
          LocalizedText(
            tr = "Kızılay Metro çıkışından hemen 2–4 dk yürüyüşte Ankara'nın en bilindik döviz noktaları.",
            en = "2–4 min walk from Kızılay Metro exit along İzmir & Tuna streets.",
            de = "2–4 Min. vom U-Bahnhof Kızılay an der İzmir-Straße.",
            zh = "距离 Kızılay 地铁站出口步行 2–4 分钟，位于 İzmir 大街。",
            ar = "2–4 دقائق مشياً من مترو كيزيلاي في شارع إزمير.",
            ru = "2–4 минуты от метро Kızılay на улице Измир.",
            fr = "À 2–4 min du métro Kızılay sur la rue İzmir.",
          ),
        weekdayHours = LocalizedText("09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30"),
        saturdayHours = LocalizedText("09:30 – 16:30", "09:30 – 16:30", "09:30 – 16:30", "09:30 – 16:30", "09:30 – 16:30", "09:30 – 16:30", "09:30 – 16:30"),
        sundayHours = LocalizedText("Kapalı (AVM / Esenboğa 7/24)", "Closed (Malls / ESB Airport 24/7)", "Geschlossen (ESB 24/7)", "周日休息（可去商场或 ESB 机场）", "مغلق (المولات أو المطار 24/7)", "Закрыто (ТЦ или аэропорт ESB)", "Fermé (centres / aéroport ESB)"),
        commissionTip =
          LocalizedText(
            tr = "Ankara'da hafta sonu saatleri daha erkendir; Cumartesi öğleden sonra veya Pazar için Kızılay AVM/Esenboğa seçeneklerini kullanın.",
            en = "Ankara bureaus close earlier on weekends; exchange Friday/Saturday morning if paying cash over the weekend.",
            de = "Am Wochenende schließen Wechselstuben in Ankara früher.",
            zh = "安卡拉周末营业时间较短，如需现金建议在周五或周六上午兑换。",
            ar = "تغلق المكاتب مبكراً في عطلة نهاية الأسبوع بأنقرة.",
            ru = "В Анкаре обменники закрываются раньше в субботу и не работают в воскресенье.",
            fr = "Fermeture plus tôt le samedi à Ankara et fermé le dimanche.",
          ),
        mapsQuery = "Kızılay İzmir Caddesi Döviz Bürosu Ankara",
      ),
      // İzmir
      ExchangeBureauInfo(
        id = "izmir_alsancak_doviz",
        areaId = "izmir_alsancak",
        name = "Alsancak Kıbrıs Şehitleri & Konak Döviz",
        districtNote =
          LocalizedText(
            tr = "Alsancak Vapur İskelesi ve Kıbrıs Şehitleri Caddesi çevresinde kolay erişilebilir döviz büroları.",
            en = "Central exchange desks near Alsancak Ferry Pier and Kıbrıs Şehitleri pedestrian avenue.",
            de = "Zentrale Wechselstuben nahe Fähre Alsancak und Kıbrıs-Şehitleri-Straße.",
            zh = "位于 Alsancak 渡轮码头和步行街附近的中心兑换点。",
            ar = "مكاتب صرافة قرب رصيف السانجاك وشارع قبرص شهيتلري.",
            ru = "Обменники у причала Алсанджак и бульвара Кыбрыс Шехитлери.",
            fr = "Bureaux près de l'embarcadère d'Alsancak et de l'avenue Kıbrıs Şehitleri.",
          ),
        weekdayHours = LocalizedText("09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30", "09:00 – 18:30"),
        saturdayHours = LocalizedText("09:30 – 17:00", "09:30 – 17:00", "09:30 – 17:00", "09:30 – 17:00", "09:30 – 17:00", "09:30 – 17:00", "09:30 – 17:00"),
        sundayHours = LocalizedText("Çoğu kapalı (ADB Havalimanı 7/24)", "Mostly closed (ADB Airport 24/7)", "Meist zu (ADB 24/7)", "多数休息（ADB 机场 24 小时）", "مغلق غالباً (مطار ADB 24/7)", "Обычно закрыто (аэропорт ADB 24/7)", "Souvent fermé (aéroport ADB 24h/24)"),
        commissionTip =
          LocalizedText(
            tr = "Pasaportunuzun fotoğrafını veya kendisini yanınızda bulundurun; resmi makbuzunuzu saklayın.",
            en = "Keep your passport or photo ID handy and retain the official exchange slip.",
            de = "Reisepass bereithalten und Beleg aufbewahren.",
            zh = "请随身携带护照原件，换汇后保留正规水单收据。",
            ar = "أحضر جواز السفر واحتفظ بإيصال الصرف الرسمي.",
            ru = "Возьмите паспорт и сохраняйте официальную квитанцию обмена.",
            fr = "Gardez votre passeport sur vous et conservez le reçu officiel.",
          ),
        mapsQuery = "Alsancak Döviz Bürosu İzmir",
      ),
    )

  fun getBureausForArea(areaId: String): List<ExchangeBureauInfo> =
    exchangeBureaus.filter { it.areaId == areaId }
}
