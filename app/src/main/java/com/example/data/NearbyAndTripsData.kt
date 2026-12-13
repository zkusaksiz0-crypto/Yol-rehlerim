package com.example.data

object NearbyAndTripsData {

  val hotelAreas: List<HotelArea> =
    listOf(
      HotelArea(
        id = "pendik",
        city = "İstanbul",
        name = LocalizedText("Pendik (Merkez & Sahil)", "Pendik (Center & Coast)"),
        landmarkAnchor = LocalizedText("Pendik YHT / Sahil çevresi otelleri", "Hotels near Pendik YHT / Marina"),
      ),
      HotelArea(
        id = "kadikoy",
        city = "İstanbul",
        name = LocalizedText("Kadıköy & Moda", "Kadıköy & Moda"),
        landmarkAnchor = LocalizedText("Rıhtım, Çarşı & Moda otelleri", "Pier, Market & Moda hotels"),
      ),
      HotelArea(
        id = "taksim",
        city = "İstanbul",
        name = LocalizedText("Taksim & Beyoğlu", "Taksim & Beyoğlu"),
        landmarkAnchor = LocalizedText("Taksim Meydanı & İstiklal otelleri", "Taksim Square & İstiklal hotels"),
      ),
      HotelArea(
        id = "sultanahmet",
        city = "İstanbul",
        name = LocalizedText("Sultanahmet & Sirkeci", "Sultanahmet & Sirkeci"),
        landmarkAnchor = LocalizedText("Tarihi Yarımada otelleri", "Old City hotels"),
      ),
      HotelArea(
        id = "antalya_kaleici",
        city = "Antalya",
        name = LocalizedText("Antalya Kaleiçi", "Antalya Kaleiçi"),
        landmarkAnchor = LocalizedText("Kaleiçi & Muratpaşa otelleri", "Old Town & Center hotels"),
      ),
      HotelArea(
        id = "ankara_kizilay",
        city = "Ankara",
        name = LocalizedText("Ankara Kızılay", "Ankara Kızılay"),
        landmarkAnchor = LocalizedText("Kızılay & Kavaklıdere otelleri", "Kızılay & Çankaya hotels"),
      ),
      HotelArea(
        id = "izmir_alsancak",
        city = "İzmir",
        name = LocalizedText("İzmir Alsancak", "Izmir Alsancak"),
        landmarkAnchor = LocalizedText("Kordon & Alsancak otelleri", "Waterfront & Alsancak hotels"),
      ),
    )

  val nearbyVenues: List<NearbyVenue> =
    listOf(
      // --- PENDİK (1 - 1.5 km walkable) ---
      NearbyVenue(
        id = "pendik_sahil",
        areaId = "pendik",
        name = "Pendik Sahil & İDO Parkı",
        category = VenueCategory.LEISURE,
        distanceKm = 0.6,
        walkMinutes = 8,
        priceTier = "Ücretsiz",
        description =
          LocalizedText(
            "Marmara Denizi kenarında uzun yürüyüş yolu, gün batımı bankları ve akşam canlı atmosfer.",
            "Seaside promenade along the Marmara Sea with sunset benches and lively evening strolls.",
          ),
        walkingTip =
          LocalizedText(
            "Pendik YHT garının alt geçidinden denize doğru 5-8 dk yürüyün.",
            "Walk 5–8 min south toward the sea via the Pendik YHT station underpass.",
          ),
        askLocalPhraseTr = "Affedersiniz, Pendik Sahil yürüyüş yoluna nasıl yürüyebilirim?",
      ),
      NearbyVenue(
        id = "pendik_marina",
        areaId = "pendik",
        name = "Marintürk Pendik Marina (Restoran & AVM)",
        category = VenueCategory.DINING,
        distanceKm = 1.3,
        walkMinutes = 16,
        priceTier = "₺₺",
        description =
          LocalizedText(
            tr = "Yat limanı manzaralı balık restoranları, dünya mutfağı ve akşam oturulabilecek açık hava terasları.",
            en = "Yacht marina waterfront with seafood restaurants, international dining, and open-air terraces.",
            de = "Yachthafen mit Fischrestaurants, internationaler Küche und offenen Terrassen.",
            zh = "游艇码头海滨餐饮区，提供海鲜餐厅、国际美食及露天观景座位。",
            ar = "مرسى يخوت يضم مطاعم مأكولات بحرية ومأكولات عالمية وتراسات مفتوحة.",
            ru = "Яхтенная марина с рыбными ресторанами, международной кухней и открытыми террасами.",
            fr = "Marina avec restaurants de fruits de mer, cuisine internationale et terrasses.",
          ),
        walkingTip =
          LocalizedText(
            tr = "Sahil yolundan doğuya doğru düz yürüyerek ~15 dakikada giriş kapısına ulaşırsınız.",
            en = "Walk east directly along the coastal promenade for ~15 min to the marina entrance.",
            de = "Spazieren Sie ca. 15 Min. direkt nach Osten entlang der Strandpromenade.",
            zh = "沿着海滨大道向东步行约15分钟即可到达码头入口。",
            ar = "امشِ شرقاً مباشرة على طول الكورنيش لمدة 15 دقيقة إلى مدخل المرسى.",
            ru = "Идите прямо на восток вдоль набережной около 15 минут до входа в марину.",
            fr = "Marchez 15 min vers l'est le long de la promenade côtière.",
          ),
        askLocalPhraseTr = "Affedersiniz, Pendik Marina ne tarafta kalıyor?",
        trustCheckNote =
          LocalizedText(
            tr = "Kurumsal marina işletmeleri — menülerde TL fiyatlar net yazar, kredi kartı ve fiş standarttır.",
            en = "Established marina venues — clear TRY prices on menus, cards & itemized receipts standard.",
            de = "Etablierte Marina-Lokale – klare TRY-Preise auf Speisekarten, Kartenzahlung Standard.",
            zh = "正规游艇码头商圈餐厅——菜单明码标价，支持信用卡和正规小票。",
            ar = "مطاعم مرسى رسمية — أسعار واضحة بالليرة، والدفع بالبطاقة والفاتورة قياسي.",
            ru = "Официальные рестораны марины — понятные цены в лирах, оплата картой и чеки.",
            fr = "Restaurants établis — prix affichés en TRY, cartes bancaires et reçus standards.",
          ),
        firstMealTip =
          LocalizedText(
            tr = "Türkiye'de ilk akşam için ızgara levrek/çipura, mercimek çorbası veya meze tabağı güvenle seçilebilir.",
            en = "Great first meal in Turkey: grilled sea bass (levrek), lentil soup, or fresh meze.",
            de = "Tolles erstes Essen: Gegrillter Wolfsbarsch (Levrek), Linsensuppe oder frische Meze.",
            zh = "土耳其首餐推荐：烤海鲈鱼（Levrek）、扁豆汤或清爽前菜拼盘。",
            ar = "وجبة أولى رائعة: سمك قاروص مشوي أو شوربة عدس أو مقبلات طازجة.",
            ru = "Отличный первый ужин: сибас на гриле (леврек), чечевичный суп или мезе.",
            fr = "Idéal pour un premier repas : bar grillé (levrek), soupe de lentilles ou mezze.",
          ),
        searchQueryForPlatforms = "Pendik Marina restoranlar Istanbul",
      ),
      NearbyVenue(
        id = "pendik_carsi_lokanta",
        areaId = "pendik",
        name = "Pendik Çarşı Kebap & Esnaf Lokantaları",
        category = VenueCategory.DINING,
        distanceKm = 0.4,
        walkMinutes = 5,
        priceTier = "₺–₺₺",
        description =
          LocalizedText(
            tr = "Geleneksel Türk ev yemekleri, döner, pide ve lahmacun için yerel halkın tercih ettiği çarşı sokakları.",
            en = "Pedestrian market streets packed with authentic Turkish home-cooking, döner, pide, and kebabs.",
            de = "Fußgängerzone mit traditioneller türkischer Hausmannskost, Döner, Pide und Kebap.",
            zh = "本地人常去的步行美食街，汇集正宗土耳其家常菜、烤肉卷、比萨饼（Pide）和烤串。",
            ar = "شوارع سوق للمشاة مليئة بالمأكولات التركية المنزلية والشاورما والبيتي والكباب.",
            ru = "Пешеходные улочки с домашней турецкой кухней, донером, пиде и кебабами.",
            fr = "Rues piétonnes animées avec cuisine turque authentique, döner, pide et kebabs.",
          ),
        walkingTip =
          LocalizedText(
            tr = "Gazipaşa Caddesi ve Batı Mahallesi ara sokakları otellere 5 dk mesafededir.",
            en = "Head straight into Gazipaşa Street next to Pendik train station.",
            de = "Gehen Sie direkt in die Gazipaşa-Straße neben dem Bahnhof Pendik.",
            zh = "直接前往 Pendik 火车站旁的 Gazipaşa 街即可。",
            ar = "اتجه مباشرة إلى شارع غازي باشا بجانب محطة قطار بنديك.",
            ru = "Идите на улицу Газипаша рядом со станцией Пендик.",
            fr = "Rendez-vous directement rue Gazipaşa, à côté de la gare de Pendik.",
          ),
        askLocalPhraseTr = "Merhaba, burada geleneksel Türk yemeği ve kebap nerede yiyebilirim?",
        trustCheckNote =
          LocalizedText(
            tr = "Yerel halkın günlük yediği güvenilir çarşı; turist tuzağı değildir, vitrinde yemekleri görerek seçebilirsiniz.",
            en = "Trusted local market street (not a tourist trap); you can see freshly cooked dishes & prices upfront.",
            de = "Vertrauenswürdige lokale Straße – keine Touristenfalle, Preise und Gerichte offen sichtbar.",
            zh = "当地居民日常用餐区（非游客高价区），可看菜点餐、价格透明。",
            ar = "شارع محلي موثوق وليس فخاً سياحياً؛ الأسعار والأطباق الطازجة معروضة بوضوح.",
            ru = "Надёжная местная улица (не туристическая ловушка); блюда и цены видны заранее.",
            fr = "Quartier local fiable (pas un piège à touristes) ; plats et prix visibles devant vous.",
          ),
        firstMealTip =
          LocalizedText(
            tr = "İlk yemek için yoğun ve sirkülasyonu hızlı esnaf lokantalarında taze İskender, kuru fasulye-pilav veya pide önerilir.",
            en = "First-meal pick: choose busy turnover spots for fresh döner/İskender, pide, or stew & rice.",
            de = "Tipp für das erste Essen: Wählen Sie gut besuchte Lokale für frischen Döner oder Pide.",
            zh = "首餐建议：选择客流大的老店，推荐点现烤旋转烤肉（Döner）、土耳其烤饼（Pide）或炖菜配米饭。",
            ar = "نصيحة للوجبة الأولى: اختر المطاعم المزدحمة لضمان طزاجة الدونر والبيتي والأرز.",
            ru = "Для первого обеда выбирайте оживлённые заведения: свежий искендер, пиде или рагу с рисом.",
            fr = "Premier repas : choisissez les adresses animées pour un döner frais ou un pide.",
          ),
        searchQueryForPlatforms = "Pendik Carsi Gazipasa kebap restoran",
      ),
      NearbyVenue(
        id = "pendik_kafe_kahve",
        areaId = "pendik",
        name = "Sahil Çay Bahçeleri & Üçüncü Dalga Kafeler",
        category = VenueCategory.CAFE,
        distanceKm = 0.8,
        walkMinutes = 10,
        priceTier = "₺",
        description =
          LocalizedText(
            tr = "Türk çayı, Türk kahvesi ve tatlı eşliğinde deniz manzaralı dinlenme noktaları.",
            en = "Waterfront tea gardens and modern coffee shops serving Turkish tea, coffee, and baklava.",
            de = "Teegärten am Meer und moderne Cafés mit türkischem Tee, Kaffee und Baklava.",
            zh = "海滨茶园与精品咖啡馆，可品尝土耳其红茶、咖啡与巴克拉瓦甜点。",
            ar = "حدائق شاي مطلة على البحر ومقاهٍ حديثة تقدم الشاي والقهوة التركية والبقلاوة.",
            ru = "Чайные сады у моря и современные кофейни с турецким кофе и пахлавой.",
            fr = "Jardins de thé face à la mer et cafés modernes avec thé turc et baklava.",
          ),
        walkingTip =
          LocalizedText(
            tr = "Sahil bulvarı boyunca yürürken marina tarafına doğru sıralanmıştır.",
            en = "Lined along the coastal boulevard heading toward the marina.",
            de = "Entlang des Küstenboulevards Richtung Marina.",
            zh = "沿海岸大道往游艇码头方向分布。",
            ar = "تنتشر على طول شارع الكورنيش باتجاه المرسى.",
            ru = "Расположены вдоль приморского бульвара в сторону марины.",
            fr = "Alignés le long du boulevard côtier vers la marina.",
          ),
        askLocalPhraseTr = "Affedersiniz, sahilde güzel bir kafe veya çay bahçesi nerede?",
        trustCheckNote =
          LocalizedText(
            tr = "Aile ve gençlerin yoğun gittiği güvenli sahil kafeleri; çay ve kahve fiyatları uygundur.",
            en = "Safe, family-friendly coastal cafes with affordable tea/coffee prices.",
            de = "Sichere, familienfreundliche Strandcafés mit fairen Preisen.",
            zh = "适合家庭和游客的安全海滨咖啡馆，茶饮价格亲民。",
            ar = "مقاهٍ ساحلية آمنة ومناسبة للعائلات بأسعار معقولة.",
            ru = "Безопасные семейные кафе на набережной с доступными ценами.",
            fr = "Cafés côtiers sûrs et familiaux aux tarifs abordables.",
          ),
        firstMealTip =
          LocalizedText(
            tr = "İlk mola için simit + kaşarlı tost + ince belli bardakta Türk çayı veya Türk kahvesi deneyin.",
            en = "Try classic Turkish tea in a tulip glass with simit sesame bread or Turkish coffee.",
            de = "Probieren Sie türkischen Tee im Tulpenglas mit Simit oder türkischen Kaffee.",
            zh = "推荐尝试郁金香杯土耳其红茶配芝麻圈（Simit），或经典土耳其咖啡。",
            ar = "جرّب الشاي التركي الكلاسيكي مع السميت أو القهوة التركية.",
            ru = "Попробуйте классический турецкий чай в стаканчике с симитом или турецкий кофе.",
            fr = "Essayez le thé turc avec un simit au sésame ou un café turc.",
          ),
        searchQueryForPlatforms = "Pendik Sahil kafe tatli",
      ),
      // --- KADIKÖY ---
      NearbyVenue(
        id = "kadikoy_carsi",
        areaId = "kadikoy",
        name = "Kadıköy Balık Pazarı & Çarşısı",
        category = VenueCategory.DINING,
        distanceKm = 0.5,
        walkMinutes = 6,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "İstanbul'un en ünlü gurme sokaklarından biri: midye, meze, kokoreç, pide ve tarihi esnaf lokantaları.",
            "Istanbul's iconic foodie market: street food, meze taverns, pide, and historic eateries.",
          ),
        walkingTip =
          LocalizedText(
            "Boğa Heykeli'nden veya Rıhtım'dan Güneşli Bahçe Sokağı'na yürüyün.",
            "Walk 5–6 min from the Bull Statue or Kadıköy Pier into Güneşli Bahçe Street.",
          ),
        askLocalPhraseTr = "Affedersiniz, Kadıköy Balık Pazarı nerede?",
        trustCheckNote =
          LocalizedText(
            "Çok popüler yerel gurme çarşısı; meşhur mekanlarda menü fiyatlarını kontrol ederek rahatça oturabilirsiniz.",
            "Iconic local food market; stick to busy established spots with visible menus.",
          ),
        firstMealTip =
          LocalizedText(
            "İlk yemek için Çiya Sofrası / esnaf lokantaları veya taze balık ekmek güvenli ve çok sevilen seçimlerdir.",
            "Great first meal: Anatolian home-style dishes or fresh grilled fish sandwiches.",
          ),
        searchQueryForPlatforms = "Kadikoy Balik Pazari restoranlar",
      ),
      NearbyVenue(
        id = "kadikoy_moda_sahil",
        areaId = "kadikoy",
        name = "Moda Sahil Parkı & Çay Bahçeleri",
        category = VenueCategory.LEISURE,
        distanceKm = 1.2,
        walkMinutes = 15,
        priceTier = "₺",
        description =
          LocalizedText(
            "Tarihi yarımada ve adalar manzaralı çim alanlar, yürüyüş parkuru ve gün batımı noktası.",
            "Beloved seaside park overlooking the Old City skyline and Princes' Islands.",
          ),
        walkingTip =
          LocalizedText(
            "Bahariye Caddesi'nden Moda yönüne yürüyerek denize inebilirsiniz.",
            "Stroll down Bahariye Avenue straight to the Moda waterfront.",
          ),
        askLocalPhraseTr = "Affedersiniz, Moda Sahil'e nasıl yürüyebilirim?",
      ),
      NearbyVenue(
        id = "kadikoy_kahve_sokagi",
        areaId = "kadikoy",
        name = "Moda & Caferağa Kahve Durakları",
        category = VenueCategory.CAFE,
        distanceKm = 0.7,
        walkMinutes = 9,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Butik kahveciler, tatlıcılar ve sanat galerileriyle dolu sakin sokaklar.",
            "Trendy specialty coffee shops, bakeries, and leafy boutique streets.",
          ),
        walkingTip =
          LocalizedText(
            "Moda Caddesi ve Nail Bey Sokağı çevresinde yoğunlaşmıştır.",
            "Centered around Moda Avenue and Nail Bey Street.",
          ),
        askLocalPhraseTr = "Affedersiniz, Moda Caddesi ne tarafta?",
        trustCheckNote =
          LocalizedText(
            "Gençlerin ve turistlerin en güvenli kahve semti; kredi kartı her yerde geçer.",
            "Very safe, vibrant cafe neighborhood; credit cards accepted everywhere.",
          ),
        firstMealTip =
          LocalizedText(
            "Dondurma, kruvasan veya Türk kahvesi + cheesecake için ideal ara sokak kafeleri.",
            "Ideal for specialty coffee, artisan pastries, or famous Moda ice cream.",
          ),
        searchQueryForPlatforms = "Moda Kadikoy kafe tatli",
      ),
      // --- TAKSİM ---
      NearbyVenue(
        id = "taksim_istiklal",
        areaId = "taksim",
        name = "İstiklal Caddesi & Çiçek Pasajı",
        category = VenueCategory.DINING,
        distanceKm = 0.4,
        walkMinutes = 5,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Tarihi pasajlarda akşam yemeği, sokak lezzetleri ve 24 saat canlı yürüyüş caddesi.",
            "Historic pedestrian avenue packed with restaurants, passages, desserts, and street music.",
          ),
        walkingTip =
          LocalizedText(
            "Taksim Meydanı'ndan nostaljik tramvay raylarını takip ederek yürüyün.",
            "Follow the red nostalgic tram tracks from Taksim Square.",
          ),
        askLocalPhraseTr = "Affedersiniz, İstiklal Caddesi ve Çiçek Pasajı nerede?",
        trustCheckNote =
          LocalizedText(
            "Turistik bölge olduğu için siparişte mutlaka yazılı menü isteyin; kuver/servis ücreti olup olmadığını sorun.",
            "High-tourism zone: always ask for a printed menu with prices before ordering and check if cover charge applies.",
          ),
        firstMealTip =
          LocalizedText(
            "İstiklal'deki köklü muhallebiciler, börekçiler ve bilinen döner markaları ilk yemek için en güvenilir seçenektir.",
            "Stick to established bakeries, pudding shops, or well-reviewed kebab houses.",
          ),
        searchQueryForPlatforms = "Istiklal Caddesi Taksim restoran",
      ),
      NearbyVenue(
        id = "taksim_galata",
        areaId = "taksim",
        name = "Galata Kulesi & Karaköy Terasları",
        category = VenueCategory.LEISURE,
        distanceKm = 1.4,
        walkMinutes = 18,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Tarihi Galata Kulesi çevresindeki tasarım dükkânları, akşam terasları ve canlı kafeler.",
            "Iconic medieval tower district with rooftop lounges, indie shops, and lively evening squares.",
          ),
        walkingTip =
          LocalizedText(
            "İstiklal Caddesi sonundan (Tünel) Galip Dede Caddesi boyunca yokuş aşağı 6 dk yürüyün.",
            "Walk down Galip Dede Street from the Tünel end of İstiklal Avenue.",
          ),
        askLocalPhraseTr = "Affedersiniz, Galata Kulesi'ne nasıl yürüyebilirim?",
      ),
      // --- SULTANAHMET ---
      NearbyVenue(
        id = "sultanahmet_meydan",
        areaId = "sultanahmet",
        name = "Sultanahmet Köftecileri & Tarihi Meydan",
        category = VenueCategory.DINING,
        distanceKm = 0.5,
        walkMinutes = 6,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Ayasofya ve Sultanahmet Camii'nin hemen karşısında meşhur köfteciler ve Osmanlı mutfağı.",
            "Famous historic meatball houses and Ottoman cuisine steps from Hagia Sophia.",
          ),
        walkingTip =
          LocalizedText(
            "Divanyolu Caddesi boyunca tramvay raylarının yanında sıralanır.",
            "Located along Divanyolu Avenue right beside the T1 tram line.",
          ),
        askLocalPhraseTr = "Affedersiniz, Divanyolu Caddesi ve Sultanahmet Meydanı ne tarafta?",
        trustCheckNote =
          LocalizedText(
            "Tarihi mekanlarda dışarıdaki davetçilere dikkat edin; köklü tarihi köftecilerde fiyatlar nettir.",
            "Watch out for street touts; classic historic Sultanahmet köfte houses display clear prices.",
          ),
        firstMealTip =
          LocalizedText(
            "Tarihi Sultanahmet Köftecisi tarzı mekanlarda ızgara köfte, piyaz ve irmik helvası klasik ilk yemektir.",
            "Classic safe first meal: grilled Turkish meatballs (köfte), bean salad, and ayran.",
          ),
        searchQueryForPlatforms = "Sultanahmet kofteci restoran Fatih",
      ),
      NearbyVenue(
        id = "sultanahmet_gulhane",
        areaId = "sultanahmet",
        name = "Gülhane Parkı & Boğaz Manzaralı Çay Bahçesi",
        category = VenueCategory.CAFE,
        distanceKm = 0.8,
        walkMinutes = 10,
        priceTier = "₺",
        description =
          LocalizedText(
            "Topkapı Sarayı surları içinde asırlık ağaçlar altında yürüyüş ve Sarayburnu çay bahçesi.",
            "Historic royal park below Topkapı Palace walls leading to a scenic Bosphorus tea terrace.",
          ),
        walkingTip =
          LocalizedText(
            "Ayasofya yanından Soğukçeşme Sokağı'nı geçerek ana kapıdan ücretsiz girin.",
            "Enter free via the main gate past Hagia Sophia and Soğukçeşme Street.",
          ),
        askLocalPhraseTr = "Affedersiniz, Gülhane Parkı girişi nerede?",
        trustCheckNote =
          LocalizedText(
            "Belediye işletmesi olan BELTUR kafeleri çok uygun fiyatlı ve güvenilirdir.",
            "Municipal BELTUR park cafes offer fixed, budget-friendly prices.",
          ),
        firstMealTip =
          LocalizedText(
            "Boğaz'a karşı Türk kahvesi veya demleme çay molası için idealdir.",
            "Perfect spot for Turkish tea or coffee overlooking the Bosphorus.",
          ),
        searchQueryForPlatforms = "Gulhane Parki kafe Sultanahmet",
      ),
      // --- ANTALYA KALEİÇİ ---
      NearbyVenue(
        id = "antalya_yat_limani",
        areaId = "antalya_kaleici",
        name = "Kaleiçi Tarihi Yat Limanı & Falezler",
        category = VenueCategory.LEISURE,
        distanceKm = 0.6,
        walkMinutes = 8,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Osmanlı taş sokaklarından inilen antik liman, tekne turları ve gün batımı restoranları.",
            "Ancient Roman-Ottoman harbor with cliffside views, sunset bars, and boat tours.",
          ),
        walkingTip =
          LocalizedText(
            "Saat Kulesi'nden aşağı inen taş sokakları takip edin (asansör de mevcuttur).",
            "Follow the stone alleys down from Clock Tower or take the panoramic cliff elevator.",
          ),
        askLocalPhraseTr = "Affedersiniz, Kaleiçi Yat Limanı'na nasıl inebilirim?",
      ),
      NearbyVenue(
        id = "antalya_piyaz_dining",
        areaId = "antalya_kaleici",
        name = "Kaleiçi Bahçe Restoranları & Antalya Piyazı",
        category = VenueCategory.DINING,
        distanceKm = 0.4,
        walkMinutes = 5,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Turunç ağaçları altında avlularda Akdeniz mezeleri, taze balık ve tahinli Antalya piyazı.",
            "Courtyard garden restaurants under citrus trees serving fresh seafood and Antalya piyaz.",
          ),
        walkingTip =
          LocalizedText(
            "Hesapçı Sokak ve Tuzcular Mahallesi içinde yürüyerek keşfedebilirsiniz.",
            "Explore Hesapçı Street inside the pedestrian Old Town.",
          ),
        askLocalPhraseTr = "Affedersiniz, Hesapçı Sokak ne tarafta?",
        trustCheckNote =
          LocalizedText(
            "Butik avlu restoranları; balık siparişinde kilo fiyatı yerine porsiyon fiyatını önceden teyit edin.",
            "Boutique garden restaurants; for whole fish, confirm price per portion vs per kilo upfront.",
          ),
        firstMealTip =
          LocalizedText(
            "Tahinli Antalya piyazı, şiş köfte ve zeytinyağlı mezeler taze ve hafiftir.",
            "Light & delicious first meal: Antalya tahini piyaz, grilled skewers, and olive-oil mezes.",
          ),
        searchQueryForPlatforms = "Antalya Kaleici restoranlar Hesapci",
      ),
      // --- ANKARA KIZILAY ---
      NearbyVenue(
        id = "ankara_tunali",
        areaId = "ankara_kizilay",
        name = "Tunalı Hilmi Caddesi & Kuğulu Park",
        category = VenueCategory.LEISURE,
        distanceKm = 1.4,
        walkMinutes = 18,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Kuğulu Park çevresindeki popüler kafeler, kitapçılar ve akşam yemek mekanları.",
            "Leafy park with swans surrounded by Ankara's liveliest cafes, bistros, and boutiques.",
          ),
        walkingTip =
          LocalizedText(
            "Atatürk Bulvarı'ndan güneye (Çankaya yönü) yürüyerek Kuğulu Park'a ulaşırsınız.",
            "Walk south down Atatürk Boulevard toward Kavaklıdere.",
          ),
        askLocalPhraseTr = "Affedersiniz, Kuğulu Park ve Tunalı Hilmi ne tarafta?",
      ),
      // --- İZMİR ALSANCAK ---
      NearbyVenue(
        id = "izmir_kordon",
        areaId = "izmir_alsancak",
        name = "Kordonboyu & Kıbrıs Şehitleri Caddesi",
        category = VenueCategory.DINING,
        distanceKm = 0.5,
        walkMinutes = 6,
        priceTier = "₺₺",
        description =
          LocalizedText(
            "Ege Denizi kıyısında gün batımı çimleri, meşhur İzmir boyozu, kumru ve deniz ürünleri.",
            "Aegean waterfront promenade famous for sunset lawns, meze taverns, and local kumru sandwiches.",
          ),
        walkingTip =
          LocalizedText(
            "Cumhuriyet Meydanı'ndan sahil şeridine çıkarak Alsancak İskele'ye doğru yürüyün.",
            "Step straight onto the seaside promenade heading toward Alsancak Ferry Pier.",
          ),
        askLocalPhraseTr = "Affedersiniz, Kordon ve Kıbrıs Şehitleri Caddesi nerede?",
        trustCheckNote =
          LocalizedText(
            "Kordon boyunca aile işletmeleri ve bilinen meyhane/kafeler sıralanır; menüler dışarıda asılıdır.",
            "Established waterfront cafes and taverns with menus displayed outside.",
          ),
        firstMealTip =
          LocalizedText(
            "İzmir'e özel sıcak kumru sandviçi veya ızgara çipura ilk öğün için harikadır.",
            "Try İzmir's famous hot kumru sandwich or fresh Aegean sea bream.",
          ),
        searchQueryForPlatforms = "Izmir Alsancak Kordon restoran",
      ),
    )

  val districtTrips: List<DistrictTrip> =
    listOf(
      // --- FROM PENDİK ---
      DistrictTrip(
        id = "pendik_to_kadikoy",
        fromAreaId = "pendik",
        toDistrictName = LocalizedText("Kadıköy & Moda (Çarşı / Sahil / Barlar Sokağı)", "Kadıköy & Moda (Food Market / Pier)"),
        popularSpots = "Kadıköy Balık Pazarı, Moda Sahili, Bahariye Caddesi, Moda Kafeleri",
        easiestWayBadge = LocalizedText("EN KOLAY: M4 Metrosu veya Marmaray", "EASIEST: M4 Metro or Marmaray Rail"),
        recommendedTransitSummary =
          LocalizedText(
            "Pendik Metro istasyonundan M4 hattına binip aktarmasız son durak Kadıköy'de inin (~35 dk). Alternatif olarak Pendik YHT/Marmaray istasyonundan Marmaray'a (Halkalı yönü) binip Söğütlüçeşme veya Ayrılık Çeşmesi'nde inebilirsiniz (~26 dk).",
            "Take M4 Metro straight from Pendik station to the final stop 'Kadıköy' (zero transfers, ~35 min). Or take Marmaray train (Halkalı direction) to Söğütlüçeşme or Ayrılık Çeşmesi (~26 min).",
          ),
        transitDuration = LocalizedText("26–35 dakika", "26–35 minutes"),
        transitFareTry = 27,
        transitLineBadges = listOf("M4 Metro", "Marmaray"),
        boardingStop = "Pendik (M4 Metro) / Pendik (Marmaray)",
        getOffStop = "Kadıköy (M4 Son Durak) / Ayrılık Çeşmesi",
        transferNote =
          LocalizedText(
            "M4 Metrosu ile giderken aktarma yoktur! Marmaray kullanırsanız Söğütlüçeşme'de inip Kadıköy çarşısına 10 dk yürüyebilirsiniz.",
            "Zero transfers on M4 Metro! On Marmaray, exit at Söğütlüçeşme and walk 10 min into Kadıköy.",
          ),
        busAlternative =
          LocalizedText(
            "Otobüsle: Pendik Sahil/Çarşı'dan 16D veya E-9 (E-5 üzerinden) ile Kadıköy Rıhtım'a ~50–65 dakikada gidebilirsiniz.",
            "By Bus: Take İETT 16D (coastal road) or E-9 (E-5 highway) to Kadıköy Pier (~50–65 min).",
          ),
        taxiDuration = LocalizedText("35–50 dakika", "35–50 minutes"),
        taxiFareMinTry = 920,
        taxiFareMaxTry = 1220,
        driverPhraseTr = "Merhaba, Kadıköy Rıhtım'a / Moda'ya gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
      ),
      DistrictTrip(
        id = "pendik_to_sultanahmet",
        fromAreaId = "pendik",
        toDistrictName = LocalizedText("Sultanahmet & Kapalıçarşı (Tarihi Yarımada)", "Sultanahmet & Grand Bazaar (Old City)"),
        popularSpots = "Ayasofya, Sultanahmet Camii, Topkapı Sarayı, Yerebatan Sarnıcı",
        easiestWayBadge = LocalizedText("EN KOLAY: Marmaray (Deniz Altından Direkt!)", "EASIEST: Marmaray Undersea Train (Direct!)"),
        recommendedTransitSummary =
          LocalizedText(
            "Pendik YHT/Marmaray istasyonundan Halkalı yönü Marmaray trenine binin ve boğazın altından geçerek Sirkeci durağında inin (~42 dk). Sirkeci'den T1 tramvayına binip 2 durak sonra Sultanahmet'te inin.",
            "Board Marmaray (Halkalı direction) at Pendik station, cross under the Bosphorus, and get off at 'Sirkeci' (~42 min). Take T1 Tram 2 stops up to 'Sultanahmet'.",
          ),
        transitDuration = LocalizedText("48–55 dakika", "48–55 minutes"),
        transitFareTry = 58,
        transitLineBadges = listOf("Marmaray", "T1 Tram"),
        boardingStop = "Pendik (Marmaray)",
        getOffStop = "Sirkeci → Sultanahmet (T1)",
        transferNote =
          LocalizedText(
            "Sirkeci Marmaray'dan çıkınca hemen karşıdaki T1 Tramvay (Bağcılar yönü) durağına geçin; 2. durak Sultanahmet'tir.",
            "Exit Sirkeci Marmaray and board T1 Tram (Bağcılar direction) for 2 stops to Sultanahmet.",
          ),
        busAlternative =
          LocalizedText(
            "Doğrudan belediye otobüsü yoktur; Marmaray deniz altı tüneliyle köprü trafiğine girmeden en kolay yoldur.",
            "No direct bus across the Bosphorus; Marmaray undersea rail is by far the fastest route.",
          ),
        taxiDuration = LocalizedText("45–75 dakika", "45–75 minutes"),
        taxiFareMinTry = 1450,
        taxiFareMaxTry = 1900,
        driverPhraseTr = "Merhaba, Sultanahmet Meydanı'na gitmek istiyorum. Avrasya Tüneli'nden gidebiliriz.",
      ),
      DistrictTrip(
        id = "pendik_to_bagdat",
        fromAreaId = "pendik",
        toDistrictName = LocalizedText("Bağdat Caddesi & Suadiye (Alışveriş & Yemek)", "Bağdat Avenue & Suadiye (Shopping & Dining)"),
        popularSpots = "Suadiye Sahili, Bağdat Caddesi Kafeleri, Şaşkınbakkal",
        easiestWayBadge = LocalizedText("EN KOLAY: Marmaray (Sadece 18 dk!)", "EASIEST: Marmaray Train (Only 18 min!)"),
        recommendedTransitSummary =
          LocalizedText(
            "Pendik Marmaray istasyonundan Halkalı yönüne binip 6 durak sonra 'Suadiye' veya 'Erenköy' durağında inin. Bağdat Caddesi sadece 3 dk yürüme mesafesindedir.",
            "Take Marmaray (Halkalı direction) from Pendik for 6 stops and exit at 'Suadiye' or 'Erenköy'. Bağdat Avenue is a 3-minute walk south.",
          ),
        transitDuration = LocalizedText("18–22 dakika", "18–22 minutes"),
        transitFareTry = 27,
        transitLineBadges = listOf("Marmaray"),
        boardingStop = "Pendik (Marmaray)",
        getOffStop = "Suadiye / Erenköy",
        transferNote = null,
        busAlternative =
          LocalizedText(
            "Sahilden 16D veya 4 numaralı İETT otobüsüyle de Bağdat Caddesi'ne ~35 dakikada ulaşabilirsiniz.",
            "Buses 16D or 4 also run along the coastal avenue in ~35 min.",
          ),
        taxiDuration = LocalizedText("22–35 dakika", "22–35 minutes"),
        taxiFareMinTry = 620,
        taxiFareMaxTry = 820,
        driverPhraseTr = "Merhaba, Suadiye Bağdat Caddesi'ne gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
      ),
      DistrictTrip(
        id = "pendik_to_taksim",
        fromAreaId = "pendik",
        toDistrictName = LocalizedText("Taksim & İstiklal Caddesi", "Taksim & İstiklal Avenue"),
        popularSpots = "Taksim Meydanı, İstiklal Caddesi, Galata Kulesi",
        easiestWayBadge = LocalizedText("EN KOLAY: Marmaray + M2 Metro", "EASIEST: Marmaray + M2 Metro"),
        recommendedTransitSummary =
          LocalizedText(
            "Pendik'ten Marmaray (Halkalı yönü) ile 'Yenikapı' durağında inin (~47 dk). Yenikapı istasyonundan çıkmadan M2 Metro (Hacıosman yönü) ile 4 durakta 'Taksim' durağında inin.",
            "Take Marmaray from Pendik to 'Yenikapı' (~47 min), then transfer underground to M2 Metro (Hacıosman direction) for 4 stops to 'Taksim'.",
          ),
        transitDuration = LocalizedText("58–65 dakika", "58–65 minutes"),
        transitFareTry = 65,
        transitLineBadges = listOf("Marmaray", "M2 Metro"),
        boardingStop = "Pendik (Marmaray)",
        getOffStop = "Taksim (M2 Metro)",
        transferNote =
          LocalizedText(
            "Yenikapı büyük bir aktarma merkezidir; yeşil 'M2 Hacıosman' tabelalarını takip edin.",
            "At Yenikapı hub, stay underground and follow green 'M2 Hacıosman' signs.",
          ),
        busAlternative =
          LocalizedText(
            "Alternatif olarak M4/16D ile Kadıköy'e gidip Kadıköy'den Kabataş vapuru + F1 Füniküler ile manzaralı şekilde Taksim'e çıkabilirsiniz.",
            "Scenic option: Go to Kadıköy, take the Bosphorus ferry to Kabataş, then F1 Funicular up to Taksim.",
          ),
        taxiDuration = LocalizedText("45–75 dakika", "45–75 minutes"),
        taxiFareMinTry = 1480,
        taxiFareMaxTry = 1950,
        driverPhraseTr = "Merhaba, Taksim Meydanı'na gitmek istiyorum. Lütfen taksimetreyi açar mısınız?",
      ),
      // --- FROM KADIKÖY ---
      DistrictTrip(
        id = "kadikoy_to_karakoy",
        fromAreaId = "kadikoy",
        toDistrictName = LocalizedText("Karaköy & Galata Kulesi (Vapur Keyfi)", "Karaköy & Galata Tower (Ferry)"),
        popularSpots = "Galata Köprüsü, Karaköy Kafeleri, Galataport, Galata Kulesi",
        easiestWayBadge = LocalizedText("EN KOLAY: Şehir Hatları Vapuru (20 dk)", "EASIEST: Bosphorus Ferry (20 min)"),
        recommendedTransitSummary =
          LocalizedText(
            "Kadıköy Rıhtım'daki 'Karaköy / Eminönü' iskelesinden İstanbulkart okutarak vapura binin (~20 dk manzaralı yolculuk). Karaköy iskelesinden Galata Kulesi'ne yürüyüş veya tarihi Tünel füniküleri 5 dk sürer.",
            "Tap İstanbulkart at Kadıköy 'Karaköy/Eminönü' ferry pier for a scenic 20-min boat ride across the Bosphorus.",
          ),
        transitDuration = LocalizedText("20 dakika", "20 minutes"),
        transitFareTry = 30,
        transitLineBadges = listOf("Vapur / Ferry"),
        boardingStop = "Kadıköy İskelesi",
        getOffStop = "Karaköy İskelesi",
        transferNote = null,
        busAlternative =
          LocalizedText("Ayrılık Çeşmesi'nden Marmaray ile Sirkeci'ye geçip yürümek de mümkündür.", "Marmaray to Sirkeci also works in late hours."),
        taxiDuration = LocalizedText("30–50 dakika", "30–50 minutes"),
        taxiFareMinTry = 580,
        taxiFareMaxTry = 780,
        driverPhraseTr = "Merhaba, Karaköy Galata Kulesi yakınına gitmek istiyorum.",
      ),
      // --- FROM TAKSİM ---
      DistrictTrip(
        id = "taksim_to_sultanahmet",
        fromAreaId = "taksim",
        toDistrictName = LocalizedText("Sultanahmet & Kapalıçarşı", "Sultanahmet & Grand Bazaar"),
        popularSpots = "Ayasofya, Topkapı Sarayı, Kapalıçarşı",
        easiestWayBadge = LocalizedText("EN KOLAY: F1 Füniküler + T1 Tramvay", "EASIEST: F1 Funicular + T1 Tram"),
        recommendedTransitSummary =
          LocalizedText(
            "Taksim Metro içinden F1 Kabataş Fünikülerine binip Kabataş'ta inin (3 dk), hemen karşıdaki T1 Tramvayına (Bağcılar yönü) binerek Sultanahmet durağında inin.",
            "Take F1 Funicular from Taksim to Kabataş (3 min), then board T1 Tram (Bağcılar dir.) directly to Sultanahmet.",
          ),
        transitDuration = LocalizedText("25–30 dakika", "25–30 minutes"),
        transitFareTry = 54,
        transitLineBadges = listOf("F1 Füniküler", "T1 Tram"),
        boardingStop = "Taksim (F1)",
        getOffStop = "Sultanahmet (T1)",
        transferNote = LocalizedText("Kabataş'ta fünikülerden çıkınca tramvay durağı 30 metre ileridedir.", "T1 tram stop is 30 meters outside Kabataş funicular exit."),
        busAlternative = LocalizedText("M2 Metro ile Vezneciler'e inip Kapalıçarşı yönüne 8 dk yürüyebilirsiniz.", "Or take M2 Metro to Vezneciler and walk 8 min to Grand Bazaar."),
        taxiDuration = LocalizedText("18–30 dakika", "18–30 minutes"),
        taxiFareMinTry = 280,
        taxiFareMaxTry = 400,
        driverPhraseTr = "Merhaba, Sultanahmet Meydanı'na gitmek istiyorum.",
      ),
      // --- FROM SULTANAHMET ---
      DistrictTrip(
        id = "sultanahmet_to_kadikoy",
        fromAreaId = "sultanahmet",
        toDistrictName = LocalizedText("Kadıköy & Asya Yakası", "Kadıköy & Asian Side"),
        popularSpots = "Kadıköy Çarşı, Moda Sahili, Boğa Heykeli",
        easiestWayBadge = LocalizedText("EN KOLAY: Eminönü Vapuru veya Marmaray", "EASIEST: Eminönü Ferry or Marmaray"),
        recommendedTransitSummary =
          LocalizedText(
            "T1 Tramvayı ile 3 durak Eminönü'ne inip 'Kadıköy Vapuru'na binin (~20 dk manzaralı) veya Sirkeci Marmaray'dan Ayrılık Çeşmesi'ne geçin.",
            "Take T1 Tram 3 stops to Eminönü and hop on the Kadıköy ferry (20 min scenic crossing).",
          ),
        transitDuration = LocalizedText("25–32 dakika", "25–32 minutes"),
        transitFareTry = 54,
        transitLineBadges = listOf("T1 Tram", "Vapur / Ferry"),
        boardingStop = "Sultanahmet (T1) → Eminönü",
        getOffStop = "Kadıköy İskelesi",
        transferNote = null,
        busAlternative = LocalizedText("Vapur saatleri 07:00–23:00 arasıdır; gece için Marmaray kullanın.", "Ferries run 07:00–23:00; use Marmaray late at night."),
        taxiDuration = LocalizedText("30–50 dakika", "30–50 minutes"),
        taxiFareMinTry = 550,
        taxiFareMaxTry = 760,
        driverPhraseTr = "Merhaba, Kadıköy Rıhtım'a gitmek istiyorum.",
      ),
      // --- FROM ANTALYA KALEİÇİ ---
      DistrictTrip(
        id = "antalya_to_konyaalti",
        fromAreaId = "antalya_kaleici",
        toDistrictName = LocalizedText("Konyaaltı Sahili & Beach Park", "Konyaaltı Beach & Akvaryum"),
        popularSpots = "Konyaaltı Plajı, Antalya Akvaryum, Cam Piramit",
        easiestWayBadge = LocalizedText("EN KOLAY: Nostaljik Tramvay T2 veya KL08", "EASIEST: T2 Nostalgic Tram or Bus KL08"),
        recommendedTransitSummary =
          LocalizedText(
            "Kalekapısı veya Selekler durağından T2 Nostaljik Tramvay'a binip Müze son durağında inin (~18 dk) veya KL08 otobüsüyle doğrudan sahil boyuna gidin.",
            "Board T2 Nostalgic Tram from Kalekapısı to Müze (~18 min) or take Bus KL08 right along Konyaaltı Beach.",
          ),
        transitDuration = LocalizedText("18–25 dakika", "18–25 minutes"),
        transitFareTry = 25,
        transitLineBadges = listOf("T2 Tram", "KL08 Otobüs"),
        boardingStop = "Kalekapısı",
        getOffStop = "Müze / Beach Park",
        transferNote = null,
        busAlternative = LocalizedText("KL08 ve KC06 otobüsleri tüm sahil şeridi boyunca sık geçer.", "Buses KL08 and KC06 run frequently along the entire beach."),
        taxiDuration = LocalizedText("12–18 dakika", "12–18 minutes"),
        taxiFareMinTry = 230,
        taxiFareMaxTry = 310,
        driverPhraseTr = "Merhaba, Konyaaltı Sahili'ne gitmek istiyorum.",
      ),
      // --- FROM ANKARA KIZILAY ---
      DistrictTrip(
        id = "ankara_to_anitkabir",
        fromAreaId = "ankara_kizilay",
        toDistrictName = LocalizedText("Anıtkabir (Anıttepe)", "Anıtkabir Mausoleum"),
        popularSpots = "Anıtkabir Müzesi, Aslanlı Yol, Tandoğan",
        easiestWayBadge = LocalizedText("EN KOLAY: Ankaray (A1) Metrosu (6 dk!)", "EASIEST: Ankaray (A1) Metro (6 min!)"),
        recommendedTransitSummary =
          LocalizedText(
            "Kızılay metro istasyonundan Ankaray (AŞTİ yönü) hattına binip 2 durak sonra 'Anadolu / Anıtkabir' durağında inin; çıkıştan 7 dk yürüyerek Tandoğan kapısına ulaşırsınız.",
            "Take Ankaray A1 Metro (AŞTİ dir.) from Kızılay for 2 stops and exit at 'Anadolu / Anıtkabir'; walk 7 min to the entrance gate.",
          ),
        transitDuration = LocalizedText("12–15 dakika", "12–15 minutes"),
        transitFareTry = 26,
        transitLineBadges = listOf("Ankaray A1"),
        boardingStop = "Kızılay (Ankaray)",
        getOffStop = "Anadolu / Anıtkabir",
        transferNote = null,
        busAlternative = LocalizedText("Kızılay'dan taksi sadece 6-8 dakika sürer.", "A taxi from Kızılay takes just 6–8 minutes."),
        taxiDuration = LocalizedText("8–12 dakika", "8–12 minutes"),
        taxiFareMinTry = 140,
        taxiFareMaxTry = 190,
        driverPhraseTr = "Merhaba, Anıtkabir Tandoğan kapısına gitmek istiyorum.",
      ),
      // --- FROM İZMİR ALSANCAK ---
      DistrictTrip(
        id = "izmir_to_karsiyaka",
        fromAreaId = "izmir_alsancak",
        toDistrictName = LocalizedText("Karşıyaka & Bostanlı (Vapur)", "Karşıyaka & Bostanlı (Ferry)"),
        popularSpots = "Karşıyaka Çarşısı, Bostanlı Sahil & Gün Batımı Terası",
        easiestWayBadge = LocalizedText("EN KOLAY: Alsancak Vapuru (15 dk!)", "EASIEST: Alsancak Ferry (15 min!)"),
        recommendedTransitSummary =
          LocalizedText(
            "Alsancak Vapur İskelesi'nden İzmirim Kart veya temassız kart ile Karşıyaka veya Bostanlı vapuruna binin; 15 dakikada körfezin karşı kıyısındasınız.",
            "Tap İzmirim Kart or contactless bank card at Alsancak Ferry Pier for a 15-min crossing to Karşıyaka or Bostanlı.",
          ),
        transitDuration = LocalizedText("15–20 dakika", "15–20 minutes"),
        transitFareTry = 25,
        transitLineBadges = listOf("İzdeniz Vapur"),
        boardingStop = "Alsancak İskelesi",
        getOffStop = "Karşıyaka / Bostanlı İskelesi",
        transferNote = null,
        busAlternative = LocalizedText("İZBAN ile de Halkapınar üzerinden Karşıyaka'ya geçilebilir.", "İZBAN suburban rail also connects Alsancak/Halkapınar to Karşıyaka."),
        taxiDuration = LocalizedText("25–35 dakika", "25–35 minutes"),
        taxiFareMinTry = 450,
        taxiFareMaxTry = 600,
        driverPhraseTr = "Merhaba, Karşıyaka İskelesi'ne gitmek istiyorum.",
      ),
    )

  fun getVenuesForArea(areaId: String, category: VenueCategory): List<NearbyVenue> {
    return nearbyVenues.filter { venue ->
      venue.areaId == areaId && (category == VenueCategory.ALL || venue.category == category)
    }
  }

  fun getTripsFromArea(areaId: String): List<DistrictTrip> {
    return districtTrips.filter { it.fromAreaId == areaId }
  }
}
