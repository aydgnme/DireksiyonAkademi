package me.aydgn.direksiyonakademi.app.db

import me.aydgn.direksiyonakademi.db.DireksiyonAkademiDb

fun seedDatabase(db: DireksiyonAkademiDb) {
    val categoryCount = db.categoryQueries.count().executeAsOne()
    if (categoryCount > 0) return

    seedCategories(db)
    seedQuestions(db)
}

private fun seedCategories(db: DireksiyonAkademiDb) {
    db.categoryQueries.insert("traffic_environment", "Trafik ve Cevre Bilgisi", "Kurallar, isaretler ve guvenli trafik.", "DirectionsCar", "0xFF2563EB", "0xFFDBEAFE", 0)
    db.categoryQueries.insert("first_aid", "Ilk Yardim", "Kaza aninda temel mudahale bilgileri.", "LocalHospital", "0xFFE11D48", "0xFFFFE4E6", 1)
    db.categoryQueries.insert("vehicle_technical", "Motor ve Arac Teknigi", "Arac bakimi ve temel teknik bilgiler.", "Settings", "0xFFEA580C", "0xFFFFF7ED", 2)
    db.categoryQueries.insert("traffic_etiquette", "Trafik Adabi", "Saygili ve sorumlu surus davranislari.", "Handshake", "0xFF059669", "0xFFD1FAE5", 3)
}

private fun seedQuestions(db: DireksiyonAkademiDb) {
    val q = db.questionQueries

    // Trafik ve Cevre Bilgisi (15 soru)
    q.insert("traffic_environment", "Duraklamak yasaktir isareti ne anlama gelir?", "Park etmek yasaktir", "Duraklamak yasaktir", "Yol ver", "Giris yasaktir", 1, "Duraklamak yasaktir isareti, aracin kisa sureli dahi olsa duraklamasini yasaklar.")
    q.insert("traffic_environment", "Kirmizi isikta hangi hareket dogrudur?", "Saga donulebilir", "Sola donulebilir", "Durulmalidir", "Yavas gecilir", 2, "Kirmizi isikta mutlaka durulmalidir. Aksi belirtilmediace saga dahi donulemez.")
    q.insert("traffic_environment", "Yaya gecidi isaretinde surucu ne yapmalidir?", "Hizlanir", "Korna calar", "Yavalsar ve yayalara yol verir", "Durmadan gecer", 2, "Yaya gecidinde yayalara her zaman yol verilmelidir.")
    q.insert("traffic_environment", "Okul bolgelerinde azami hiz siniri kac km/h'dir?", "20", "30", "40", "50", 1, "Okul bolgelerinde azami hiz siniri 30 km/h'dir.")
    q.insert("traffic_environment", "Dondurulmus yolda takip mesafesi nasil olmalidir?", "Normal mesafe", "Yarim mesafe", "Iki kat mesafe", "Uc kat mesafe", 2, "Dondurulmus yolda takip mesafesi en az iki katina cikarilmalidir.")
    q.insert("traffic_environment", "Gecis ustunlugu olan arac hangisidir?", "Taksi", "Otobus", "Ambulans", "Ticari arac", 2, "Ambulans, itfaiye ve polis araclari gecis ustunlugune sahiptir.")
    q.insert("traffic_environment", "Tek yonlu yolda U donusu yapmak yasak midir?", "Evet", "Hayir", "Sadece geceleri", "Sadece sehir disinda", 0, "Tek yonlu yolda U donusu yapmak yasaktir.")
    q.insert("traffic_environment", "Trafik lambasi sari yandiginda ne yapilmalidir?", "Hizlanip gecilir", "Duraklanir", "Guvenli sekilde durulur", "Geriye gidilir", 2, "Sari isik, guvenli sekilde durulmasi gerektigini bildirir.")
    q.insert("traffic_environment", "Yol ver isareti hangi sekildedir?", "Daire", "Kare", "Uc ucgen", "Ters ucgen", 3, "Yol ver isareti ters ucgen seklindedir.")
    q.insert("traffic_environment", "Yerlesim yeri icinde azami hiz siniri kac km/h'dir?", "30", "40", "50", "60", 2, "Yerlesim yeri icinde azami hiz siniri 50 km/h'dir.")
    q.insert("traffic_environment", "Otoyolda azami hiz siniri kac km/h'dir?", "100", "110", "120", "130", 2, "Otoyolda azami hiz siniri 120 km/h'dir.")
    q.insert("traffic_environment", "Hangi durumda sollama yapmak yasaktir?", "Duz yolda", "Gorusun acik oldugu yerde", "Tepe ustunde", "Genis yolda", 2, "Tepe ustu, viraj ve gorusun kisitli oldugu yerlerde sollama yasaktir.")
    q.insert("traffic_environment", "Emniyet seridi ne icin kullanilir?", "Sollama icin", "Park etmek icin", "Zorunlu duruslarda", "Hizlanma icin", 2, "Emniyet seridi sadece zorunlu hallerde kullanilir.")
    q.insert("traffic_environment", "Kavsakta donmek isteyen surucu oncelikle ne yapmalidir?", "Korna calar", "Sinyal verir", "Hizlanir", "Aniden doner", 1, "Kavsakta donmeden once mutlaka sinyal verilmelidir.")
    q.insert("traffic_environment", "Hangi arac plakasi beyaz zeminlidir?", "Resmi arac", "Ticari arac", "Hususi arac", "Diplomatik arac", 2, "Hususi (ozel) araclarin plakasi beyaz zeminlidir.")

    // Ilk Yardim (12 soru)
    q.insert("first_aid", "Bilinci kapali kisiye ilk yapilmasi gereken nedir?", "Su vermek", "Hava yolu acikligi saglamak", "Suni solunum", "Kalp masaji", 1, "Bilinci kapali kisiye ilk once hava yolu acikligi saglanmalidir.")
    q.insert("first_aid", "Kalp masajinda gogsun kac cm bastirilmasi gerekir?", "2-3 cm", "4-5 cm", "5-6 cm", "7-8 cm", 2, "Yetiskinlerde gogus 5-6 cm bastirilmalidir.")
    q.insert("first_aid", "Suni solunum ile kalp masaji orani nedir?", "1/5", "1/10", "2/30", "1/15", 2, "Tek kurtaricida 2 solunum ve 30 basi orani uygulanir.")
    q.insert("first_aid", "Agir kanama durumunda ilk ne yapilmalidir?", "Turnike uygulanir", "Basincli pansuman yapilir", "Su dokulerek temizlenir", "Yaraya dokunulmaz", 1, "Agir kanamada once basincli pansuman uygulanmalidir.")
    q.insert("first_aid", "Sok durumundaki hastaya ne yapilmalidir?", "Su verilir", "Bacaklari yukari kaldirilir", "Oturtulur", "Yurumesi saglanir", 1, "Sok durumunda hastanin bacaklari yukari kaldirilmalidir.")
    q.insert("first_aid", "Kirik suphelenen uzva ne yapilir?", "Ovulur", "Hareket ettirilir", "Tespit (atel) uygulanir", "Sicak kompres yapilir", 2, "Kirik suphelenen uzva tespit (atel) uygulanir ve hareket ettirilmez.")
    q.insert("first_aid", "Yanik durumunda ilk ne yapilmalidir?", "Yag surmek", "Buz uygulamak", "Serin su ile sogutmak", "Dis macunu surmek", 2, "Yanik alanina 15-20 dakika serin su tutulmalidir.")
    q.insert("first_aid", "112 ne zaman aranir?", "Sadece trafik kazalarinda", "Her acil durumda", "Sadece yanginlarda", "Mesai saatlerinde", 1, "112 her turlu acil durumda aranmalidir.")
    q.insert("first_aid", "Kanamanin turlerinden biri degildir?", "Atar damar kanamasi", "Toplardamar kanamasi", "Kilcal damar kanamasi", "Sinir kanamasi", 3, "Kanama turleri: atar damar, toplardamar ve kilcal damar kanamasidir.")
    q.insert("first_aid", "Bayilan kisiye ne yapilmalidir?", "Yuzune su serpilir", "Acik havaya cikarilir ve bacaklari yukari kaldirilir", "Kahve iciirlir", "Ayaga kaldirilir", 1, "Bayilan kisi yatirtlip bacaklari yukari kaldirilmali ve hava almasi saglanmalidir.")
    q.insert("first_aid", "Bogulma tehlikesi olan kisiye hangi manevra uygulanir?", "Kalp masaji", "Heimlich manevrasi", "Suni solunum", "Trendelenburg pozisyonu", 1, "Bogulma tehlikesinde Heimlich manevrasi uygulanir.")
    q.insert("first_aid", "Trafik kazasinda ilk yapilmasi gereken nedir?", "Kazaliyi tasimak", "Olay yerini guvenli hale getirmek", "Trafigi yonlendirmek", "Fotograf cekmek", 1, "Once olay yeri guvenligi saglanir, sonra yaralilarla ilgilenilir.")

    // Motor ve Arac Teknigi (10 soru)
    q.insert("vehicle_technical", "Fren balatasi ne ise yarar?", "Hizlanma saglar", "Fren diskine surtunarak araci yavalatir", "Motor sogutma yapar", "Vites degistirir", 1, "Fren balatasi fren diskine surtunarak araci yavaslatir ve durdurur.")
    q.insert("vehicle_technical", "Motor yagi ne siklikla kontrol edilmelidir?", "Yilda bir", "Ayda bir", "Her yolculuk oncesi", "Hic gerekmez", 1, "Motor yagi duzenli olarak en az ayda bir kontrol edilmelidir.")
    q.insert("vehicle_technical", "Lastik hava basinci ne zaman kontrol edilmelidir?", "Lastikler sicakken", "Lastikler sogukken", "Yagmurda", "Fark etmez", 1, "Lastik hava basinci lastikler sogukken kontrol edilmelidir.")
    q.insert("vehicle_technical", "Aku ne ise yarar?", "Yakit depolar", "Elektrik enerjisi depolar", "Yag depolar", "Hava filtreler", 1, "Aku aracin elektrik enerjisini depolar ve motor calistirmada kullanilir.")
    q.insert("vehicle_technical", "Radyator ne ise yarar?", "Motoru isitir", "Motoru sogutur", "Yakit tasir", "Hava filtreler", 1, "Radyator motorun asiri isinmasini onleyerek sogutur.")
    q.insert("vehicle_technical", "ABS fren sistemi ne saglar?", "Daha hizli fren", "Fren sirasinda tekerleklerin kilitlenmesini onler", "Otomatik park", "Yakit tasarrufu", 1, "ABS, fren sirasinda tekerleklerin kilitlenmesini onleyerek direksiyonu kontrol etmeyi saglar.")
    q.insert("vehicle_technical", "Debriyaj ne zaman kullanilir?", "Fren yaparken", "Vites degistirirken", "Sinyal verirken", "Far yakarken", 1, "Debriyaj vites degistirirken kullanilir.")
    q.insert("vehicle_technical", "Aracin rot ayari bozulursa ne olur?", "Motor durur", "Lastikler duzensiz asinir", "Farlar sonar", "Klima calismaz", 1, "Rot ayari bozuldugunda lastikler duzensiz ve erken asinir.")
    q.insert("vehicle_technical", "Katalitik konvertor ne ise yarar?", "Motoru sogutur", "Egzoz gazlarindaki zararli maddeleri azaltir", "Yakit tasarrufu saglar", "Ses azaltir", 1, "Katalitik konvertor egzoz gazlarindaki zararli maddeleri daha az zararli hale donusturur.")
    q.insert("vehicle_technical", "Dizel ve benzinli motor arasindaki temel fark nedir?", "Renk farki", "Atesle yani yakit turu ve yanma sekli", "Boyut farki", "Fark yoktur", 1, "Dizel motorlar sikistirma ile, benzinli motorlar buji ile atesleme yapar.")

    // Trafik Adabi (10 soru)
    q.insert("traffic_etiquette", "Okul bolgelerinde nasil davranilmalidir?", "Normal hizda gidilir", "Dikkatli ve yavas gidilir", "Korna calinir", "Hizlanilir", 1, "Okul bolgelerinde mutlaka yavaslanmali ve dikkatli olunmalidir.")
    q.insert("traffic_etiquette", "Gece surus sirasinda karsidan arac geliyorsa ne yapilmalidir?", "Uzun far yakilir", "Kisa fara gecilir", "Farlar kapatilir", "Hizlanilir", 1, "Karsi yonden arac geldiginde kisa fara gecilmelidir.")
    q.insert("traffic_etiquette", "Ambulansa yol vermek zorunlu mudur?", "Hayir", "Evet", "Sadece sehir icinde", "Sadece otoyolda", 1, "Ambulans, itfaiye gibi gecis ustunluklu araclara yol vermek zorunludur.")
    q.insert("traffic_etiquette", "Trafikte sinirlendiginde ne yapilmalidir?", "Korna calinir", "Sakin kalinir ve kurallara uyulur", "Hizlanilir", "Diger surucuye bagirtilir", 1, "Trafikte sakin kalmak hem sizin hem de diger suriculerin guvenligini saglar.")
    q.insert("traffic_etiquette", "Yagmurlu havada yaya kenarinda nasil gecilmelidir?", "Hizla gecilir", "Yavaslanir ve su sicratilmaz", "Korna calinarak gecilir", "Normal hizla gecilir", 1, "Yagmurlu havada yayalara su sicratmamak icin yavaslanmalidir.")
    q.insert("traffic_etiquette", "Park ederken engelli yerine park etmek uygun mudur?", "Kisa sureligine evet", "Hayir, kesinlikle yasaktir", "Gece saatlerinde olur", "Bos oldugunda olur", 1, "Engelli park yerine izinsiz park etmek kesinlikle yasaktir.")
    q.insert("traffic_etiquette", "Uzun yolda yorgunluk hissedildiginde ne yapilmalidir?", "Camlar acilir", "Muzik acilir", "Mola verilir", "Kahve icilir", 2, "Yorgunluk hissedildiginde en dogru davranis mola vermektir.")
    q.insert("traffic_etiquette", "Trafikte cep telefonu kullanmak neden tehlikelidir?", "Pil biter", "Dikkat dagilir ve kaza riski artar", "Telefon bozulur", "Ceza kesilir sadece", 1, "Cep telefonu kullanimi dikkati dagitir ve kaza riskini ciddi olcude artirir.")
    q.insert("traffic_etiquette", "Emniyet kemeri takmak zorunlu mudur?", "Sadece on koltukta", "Evet, tum koltuklarda", "Sadece sehir disinda", "Hayir", 1, "Emniyet kemeri tum koltuklarda takma zorunlulugu vardir.")
    q.insert("traffic_etiquette", "Alkol alarak arac kullanmak neden tehlikelidir?", "Yakit tuketimi artar", "Refleksler yavaaslar ve karar verme bozulur", "Arac yipranir", "Sigortayi etkiler sadece", 1, "Alkol refleksleri yavaslatir, gorusu bozar ve karar vermeyi olumsuz etkiler.")
}
