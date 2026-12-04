package com.example.data.cards

import com.example.model.TabuCard
import com.example.model.TabuCategory

private fun card(
    id: String,
    category: TabuCategory,
    word: String,
    f1: String,
    f2: String,
    f3: String,
    f4: String,
    f5: String
) = TabuCard(id = id, word = word, forbiddenWords = listOf(f1, f2, f3, f4, f5), category = category)

object CardsBatch6 {
    val cards: List<TabuCard> = buildList {
        // ==================== 1. GENEL KÜLTÜR (+15 -> 60) ====================
        val gk = TabuCategory.GENEL_KULTUR
        add(card("gk46", gk, "HUKUK", "Adalet", "Mahkeme", "Kanun", "Avukat", "Hakim"))
        add(card("gk47", gk, "ARŞİV", "Belge", "Tarih", "Saklamak", "Dosya", "Kayıt"))
        add(card("gk48", gk, "DERGİ", "Sayfa", "Aylık", "Okumak", "Kapak", "Yazı"))
        add(card("gk49", gk, "SEÇİM", "Oy", "Sandık", "Parti", "Demokrasi", "Aday"))
        add(card("gk50", gk, "MÜHENDİSLİK", "Tasarım", "İnşaat", "Hesap", "Teknik", "Proje"))
        add(card("gk51", gk, "SEMPOZYUM", "Konferans", "Konuşmacı", "Bilim", "Toplantı", "Sunum"))
        add(card("gk52", gk, "REFERANDUM", "Halk Oylaması", "Evet", "Hayır", "Sandık", "Karar"))
        add(card("gk53", gk, "SİGORTA", "Güvence", "Kaza", "Poliçe", "Hasar", "Ödemek"))
        add(card("gk54", gk, "GÜMRÜK", "Sınır", "İthalat", "Vergi", "Kontrol", "Mal"))
        add(card("gk55", gk, "BÜTÇE", "Gelir", "Gider", "Para", "Plan", "Hesap"))
        add(card("gk56", gk, "TÖREN", "Kutlama", "Resmi", "Açılış", "Bayram", "Program"))
        add(card("gk57", gk, "KONSOLOSLUK", "Vize", "Yurt Dışı", "Elçilik", "Pasaport", "Devlet"))
        add(card("gk58", gk, "PROTESTO", "Yürüyüş", "Tepki", "Pankart", "Meydan", "Ses"))
        add(card("gk59", gk, "İSTATİSTİK", "Veri", "Grafik", "Oran", "Sayı", "Anket"))
        add(card("gk60", gk, "TELİF HAKKI", "Eser", "İzin", "Sahip", "Kopya", "Yasal"))

        // ==================== 2. TEKNOLOJİ (+15 -> 60) ====================
        val tk = TabuCategory.TEKNOLOJI
        add(card("tk46", tk, "ANAKART", "Bilgisayar", "Parça", "İşlemci", "Bağlantı", "Devre"))
        add(card("tk47", tk, "SABİT DİSK", "Depolama", "Hafıza", "Dosya", "SSD", "Bilgisayar"))
        add(card("tk48", tk, "GÜVENLİK DUVARI", "Koruma", "Ağ", "Saldırı", "İnternet", "Engel"))
        add(card("tk49", tk, "BULUT BİLİŞİM", "Sunucu", "İnternet", "Veri", "Uzaktan", "Sistem"))
        add(card("tk50", tk, "DOKUNMATİK EKRAN", "Parmak", "Telefon", "Kaydırmak", "Cam", "Dokunmak"))
        add(card("tk51", tk, "KABLOSUZ ŞARJ", "Pil", "Enerji", "Kablo", "Telefon", "Ped"))
        add(card("tk52", tk, "YÜZ TANIMA", "Kamera", "Kilit", "Güvenlik", "Telefon", "Biyometrik"))
        add(card("tk53", tk, "AKILLI EV", "Otomasyon", "Işık", "Telefon", "Kontrol", "Sensör"))
        add(card("tk54", tk, "SUNUCU", "Server", "Veri", "Web", "Bilgisayar", "Ağ"))
        add(card("tk55", tk, "GÜNCELLEME", "Sürüm", "Yeni", "Yazılım", "İndirmek", "Telefon"))
        add(card("tk56", tk, "YAPAY SİNİR AĞI", "Makine", "Öğrenme", "Beyin", "Veri", "Model"))
        add(card("tk57", tk, "OTOMASYON", "Makine", "Otomatik", "Fabrika", "Sistem", "İnsan"))
        add(card("tk58", tk, "SENSÖR", "Algılamak", "Işık", "Hareket", "Cihaz", "Ölçmek"))
        add(card("tk59", tk, "KODLAMA", "Program", "Yazmak", "Dil", "Bilgisayar", "Geliştirici"))
        add(card("tk60", tk, "LİTYUM PİL", "Batarya", "Şarj", "Enerji", "Telefon", "Elektrik"))

        // ==================== 3. SPOR (+15 -> 60) ====================
        val sp = TabuCategory.SPOR
        add(card("sp46", sp, "FİLE", "Ağ", "Voleybol", "Tenis", "Top", "Gol"))
        add(card("sp47", sp, "HAKEM", "Düdük", "Kart", "Karar", "Maç", "Faul"))
        add(card("sp48", sp, "ANTRENMAN", "İdman", "Çalışmak", "Koşmak", "Hazırlık", "Saha"))
        add(card("sp49", sp, "SARI KART", "Uyarı", "Faul", "Hakem", "Futbol", "Ceza"))
        add(card("sp50", sp, "SMAÇ", "Basketbol", "Pota", "Zıplamak", "Top", "Sayı"))
        add(card("sp51", sp, "ÜÇLÜK", "Basketbol", "Çizgi", "Şut", "Sayı", "Uzak"))
        add(card("sp52", sp, "SERVİS", "Voleybol", "Tenis", "Başlatmak", "Top", "Atış"))
        add(card("sp53", sp, "ATLETİZM", "Koşu", "Atlama", "Pist", "Olimpiyat", "Yarış"))
        add(card("sp54", sp, "GÜLLE ATMA", "Ağır", "Demir", "Top", "Fırlatmak", "Mesafe"))
        add(card("sp55", sp, "SIRIKLA ATLAMA", "Yüksek", "Çubuk", "Çıta", "Minder", "Zıplamak"))
        add(card("sp56", sp, "BUZ HOKEYİ", "Paten", "Sopa", "Disk", "Kale", "Soğuk"))
        add(card("sp57", sp, "SU TOPU", "Havuz", "Yüzmek", "Kale", "Takım", "Atmak"))
        add(card("sp58", sp, "MİLLİ TAKIM", "Ülke", "Forma", "Ay Yıldız", "Turnuva", "Bayrak"))
        add(card("sp59", sp, "ŞAMPİYONLAR LİGİ", "Avrupa", "Kupa", "Futbol", "Final", "Kulüp"))
        add(card("sp60", sp, "BAYRAK YARIŞI", "Değişim", "Koşu", "Takım", "Çubuk", "Hız"))

        // ==================== 4. TARİH (+15 -> 60) ====================
        val tr = TabuCategory.TARIH
        add(card("tr46", tr, "SÜMERLER", "Mezopotamya", "Yazı", "Tekerlek", "Uygarlık", "İlk"))
        add(card("tr47", tr, "HAMMURABİ", "Kanun", "Babil", "Kral", "Kısas", "Taş"))
        add(card("tr48", tr, "BÜYÜK İSKENDER", "Makedonya", "İmparator", "Fetih", "Komutan", "Asya"))
        add(card("tr49", tr, "SEZAR", "Roma", "İmparator", "Brütüs", "Senato", "Suikast"))
        add(card("tr50", tr, "KLEOPATRA", "Mısır", "Kraliçe", "Nil", "Güzellik", "Firavun"))
        add(card("tr51", tr, "MOĞOLLAR", "Cengiz Han", "Atlı", "Asya", "İmparatorluk", "Bozkır"))
        add(card("tr52", tr, "HAÇLI SEFERLERİ", "Orta Çağ", "Kudüs", "Savaş", "Avrupa", "Şövalye"))
        add(card("tr53", tr, "COĞRAFİ KEŞİFLER", "Gemi", "Amerika", "Denizci", "Yeni Dünya", "Pusula"))
        add(card("tr54", tr, "REFORM", "Kilise", "Avrupa", "Din", "Değişim", "Luther"))
        add(card("tr55", tr, "TANZİMAT", "Ferman", "Osmanlı", "Islahat", "Gülhane", "1839"))
        add(card("tr56", tr, "PLEVNE SAVUNMASI", "Gazi Osman Paşa", "Tuna", "Savaş", "Kale", "Rusya"))
        add(card("tr57", tr, "SAKARYA MEYDAN MUHAREBESİ", "Atatürk", "Kurtuluş", "Ankara", "Zafer", "Ordu"))
        add(card("tr58", tr, "BÜYÜK TAARRUZ", "30 Ağustos", "Zafer", "Dumlupınar", "İzmir", "Kurtuluş"))
        add(card("tr59", tr, "HARF DEVRİMİ", "Alfabe", "Latin", "Okuma", "Yazma", "1928"))
        add(card("tr60", tr, "MUDANYA ATEŞKESİ", "Barış", "Antlaşma", "Bursa", "İsmet İnönü", "Savaş"))

        // ==================== 5. COĞRAFYA (+15 -> 60) ====================
        val cg = TabuCategory.COGRAFYA
        add(card("cg46", cg, "BOĞAZ", "Deniz", "Geçit", "Dar", "Su", "Gemi"))
        add(card("cg47", cg, "KÖRFEZ", "Deniz", "Kara", "Girinti", "Kıyı", "Liman"))
        add(card("cg48", cg, "PLATO", "Yüksek", "Düzlük", "Akarsu", "Anadolu", "Arazi"))
        add(card("cg49", cg, "OBRUK", "Çukur", "Konya", "Yer Altı", "Kireç", "Çökme"))
        add(card("cg50", cg, "FAY HATTI", "Deprem", "Kırık", "Yer Kabuğu", "Sarsıntı", "Tehlike"))
        add(card("cg51", cg, "İKLİM", "Hava", "Sıcaklık", "Yağış", "Bölge", "Mevsim"))
        add(card("cg52", cg, "STEP", "Bozkır", "Bitki", "İç Anadolu", "Ot", "Kurak"))
        add(card("cg53", cg, "MAKİ", "Akdeniz", "Çalı", "Bitki", "Zeytin", "Yeşil"))
        add(card("cg54", cg, "TUNDRA", "Soğuk", "Kutup", "Donmuş", "Yosun", "Kuzey"))
        add(card("cg55", cg, "SAVAN", "Afrika", "Ot", "Aslan", "Sıcak", "Ağaç"))
        add(card("cg56", cg, "ALPLER", "Dağ", "Avrupa", "İsviçre", "Kar", "Kayak"))
        add(card("cg57", cg, "AND DAĞLARI", "Güney Amerika", "Uzun", "Sıradağ", "Peru", "Zirve"))
        add(card("cg58", cg, "HİMALAYALAR", "Asya", "Yüksek", "Tibet", "Kar", "Dağ"))
        add(card("cg59", cg, "KIZILDENİZ", "Mısır", "Mercan", "Deniz", "Sıcak", "Süveyş"))
        add(card("cg60", cg, "CİBELİTARIK", "Boğaz", "İspanya", "Fas", "Atlas", "Akdeniz"))

        // ==================== 6. YEMEK (+15 -> 60) ====================
        val ym = TabuCategory.YEMEK
        add(card("ym46", ym, "BEYTİ", "Kebap", "Lavaş", "Yoğurt", "Sos", "Et"))
        add(card("ym47", ym, "ALİNAZİK", "Patlıcan", "Yoğurt", "Kıyma", "Gaziantep", "Sarımsak"))
        add(card("ym48", ym, "HÜNKAR BEĞENDİ", "Patlıcan", "Püre", "Et", "Osmanlı", "Kaşar"))
        add(card("ym49", ym, "TAVUK SOTE", "Biber", "Domates", "Tava", "Beyaz Et", "Soğan"))
        add(card("ym50", ym, "PİLAV", "Pirinç", "Tereyağı", "Tane", "Nohut", "Yemek"))
        add(card("ym51", ym, "KISIR", "Bulgur", "Marul", "Limon", "Nar Ekşisi", "Salata"))
        add(card("ym52", ym, "MÜCVER", "Kabak", "Kızartma", "Dereotu", "Yumurta", "Yoğurt"))
        add(card("ym53", ym, "POĞAÇA", "Fırın", "Hamur", "Peynir", "Kahvaltı", "Sıcak"))
        add(card("ym54", ym, "AÇMA", "Hamur", "Yumuşak", "Pastane", "Zeytin", "Kahvaltı"))
        add(card("ym55", ym, "KATMER", "Fıstık", "Kaymak", "Gaziantep", "Hamur", "Tatlı"))
        add(card("ym56", ym, "GÜLLAÇ", "Ramazan", "Süt", "Nar", "Ceviz", "Tatlı"))
        add(card("ym57", ym, "REVANİ", "İrmik", "Şerbet", "Kek", "Tatlı", "Portakal"))
        add(card("ym58", ym, "TRİLEÇE", "Sütlü", "Karamel", "Kek", "Tatlı", "Balkan"))
        add(card("ym59", ym, "EZOGELİN ÇORBASI", "Mercimek", "Bulgur", "Nane", "Kırmızı", "Sıcak"))
        add(card("ym60", ym, "PAÇANGA BÖREĞİ", "Pastırma", "Kaşar", "Yufka", "Kızartma", "Biber"))

        // ==================== 7. HAYVANLAR (+15 -> 60) ====================
        val hy = TabuCategory.HAYVANLAR
        add(card("hy46", hy, "KAPLAN", "Çizgili", "Turuncu", "Kedi", "Orman", "Yırtıcı"))
        add(card("hy47", hy, "LEOPAR", "Benekli", "Ağaç", "Vahşi", "Hızlı", "Kedi"))
        add(card("hy48", hy, "AYI", "Bal", "Kış Uykusu", "Orman", "Pençe", "İri"))
        add(card("hy49", hy, "ŞAHİN", "Kuş", "Avcı", "Göz", "Uçmak", "Keskin"))
        add(card("hy50", hy, "PELİKAN", "Gaga", "Balık", "Kese", "Su", "Beyaz"))
        add(card("hy51", hy, "DEVE KUŞU", "Büyük", "Yumurta", "Koşmak", "Uçamaz", "Uzun Boyun"))
        add(card("hy52", hy, "AKREP", "Zehirli", "Kuyruk", "Çöl", "İğne", "Burç"))
        add(card("hy53", hy, "ISTAKOZ", "Deniz", "Kıskaç", "Kırmızı", "Kabuklu", "Okyanus"))
        add(card("hy54", hy, "YENGEÇ", "Yan", "Kıskaç", "Plaj", "Deniz", "Kabuk"))
        add(card("hy55", hy, "DENİZ YILDIZI", "Beş Kol", "Okyanus", "Kum", "Renkli", "Su"))
        add(card("hy56", hy, "MİRKET", "Dik", "Afrika", "Gözcü", "Çöl", "Sürü"))
        add(card("hy57", hy, "PORSUK", "Çizgili", "Orman", "Yuva", "Kazmak", "Gece"))
        add(card("hy58", hy, "GELİNCİK", "Küçük", "Hızlı", "İnce", "Kürk", "Avcı"))
        add(card("hy59", hy, "KÖKÜS BÖCEĞİ", "Böcek", "Kabuk", "Doğa", "Kanat", "Küçük"))
        add(card("hy60", hy, "YUSUFÇUK", "Kanat", "Göl", "Helikopter", "İnce", "Uçmak"))

        // ==================== 8. FİLMLER VE DİZİLER (+15 -> 60) ====================
        val fd = TabuCategory.FILMLER_DIZILER
        add(card("fd46", fd, "YEŞİL YOL", "Hapishane", "Mucize", "Tom Hanks", "Dev", "Dram"))
        add(card("fd47", fd, "DÖVÜŞ KULÜBÜ", "Brad Pitt", "Kural", "Sabun", "Gizli", "Film"))
        add(card("fd48", fd, "KARA ŞÖVALYE", "Joker", "Gotham", "Süper Kahraman", "Nolan", "Suç"))
        add(card("fd49", fd, "HAYAT GÜZELDİR", "İtalya", "Baba", "Oğul", "Savaş", "Oyun"))
        add(card("fd50", fd, "CAN DOSTUM", "Tekerlekli Sandalye", "Bakıcı", "Fransa", "Dostluk", "Komedi"))
        add(card("fd51", fd, "TRUMAN SHOW", "Kamera", "Canlı Yayın", "Sahte", "Jim Carrey", "Ada"))
        add(card("fd52", fd, "AKIL OYUNLARI", "Matematik", "Dahi", "Nobel", "Şizofreni", "Russell Crowe"))
        add(card("fd53", fd, "RECEP İVEDİK", "Komedi", "Şahan", "Gömlek", "Sakal", "Seri"))
        add(card("fd54", fd, "DÜĞÜN DERNEK", "Sivas", "Komedi", "Ahmet Kural", "Murat Cemcir", "Halay"))
        add(card("fd55", fd, "AROG", "Cem Yılmaz", "Taş Devri", "Dinozor", "Komedi", "Futbol"))
        add(card("fd56", fd, "ÇUKUR", "Mahalle", "Aile", "İstanbul", "Dizi", "Aksiyon"))
        add(card("fd57", fd, "MUHTEŞEM YÜZYIL", "Kanuni", "Hürrem", "Saray", "Osmanlı", "Dizi"))
        add(card("fd58", fd, "KARDEŞ PAYI", "Komedi", "Tesisatçı", "Dizi", "İcat", "Kardeş"))
        add(card("fd59", fd, "GİBİ", "Yılmaz", "İlkkan", "Komedi", "Absürt", "Dizi"))
        add(card("fd60", fd, "THE OFFICE", "Ofis", "Kağıt", "Patron", "Komedi", "Kamera"))

        // ==================== 9. OYUNLAR (+15 -> 60) ====================
        val oy = TabuCategory.OYUNLAR
        add(card("oy46", oy, "PUBG", "Paraşüt", "Ada", "Silah", "Alan", "Hayatta Kalma"))
        add(card("oy47", oy, "CALL OF DUTY", "Asker", "Savaş", "Silah", "FPS", "Görev"))
        add(card("oy48", oy, "GOD OF WAR", "Kratos", "Balta", "Mitoloji", "Tanrı", "Oğul"))
        add(card("oy49", oy, "THE WITCHER", "Geralt", "Canavar", "Kılıç", "Büyü", "RPG"))
        add(card("oy50", oy, "RED DEAD REDEMPTION", "Kovboy", "At", "Vahşi Batı", "Silah", "Rockstar"))
        add(card("oy51", oy, "ROBLOX", "Blok", "Çocuk", "Sunucu", "Avatar", "Online"))
        add(card("oy52", oy, "BRAWL STARS", "Mobil", "Karakter", "Kupa", "Savaş", "Supercell"))
        add(card("oy53", oy, "NEED FOR SPEED", "Araba", "Yarış", "Polis", "Nitro", "Modifiye"))
        add(card("oy54", oy, "THE SIMS", "Ev", "Hayat", "Aile", "Simülasyon", "Karakter"))
        add(card("oy55", oy, "FALL GUYS", "Engel", "Yarış", "Renkli", "Düşmek", "Taç"))
        add(card("oy56", oy, "CLASH OF CLANS", "Köy", "Klan", "Saldırı", "Duvar", "İksir"))
        add(card("oy57", oy, "SUBWAY SURFERS", "Tren", "Koşmak", "Altın", "Polis", "Kaykay"))
        add(card("oy58", oy, "ASSASSIN'S CREED", "Suikastçı", "Tarih", "Çatı", "Gizli", "Sıçrama"))
        add(card("oy59", oy, "PORTAL", "Silah", "Geçit", "Bulmaca", "Mavi", "Turuncu"))
        add(card("oy60", oy, "ELDEN RING", "Zor", "Patron", "Kılıç", "Açık Dünya", "Fantastik"))

        // ==================== 10. GÜNLÜK YAŞAM (+15 -> 60) ====================
        val gy = TabuCategory.GUNLUK_YASAM
        add(card("gy46", gy, "SÜPÜRGE", "Temizlik", "Toz", "Ev", "Çekmek", "Yer"))
        add(card("gy47", gy, "BULAŞIK MAKİNESİ", "Tabak", "Bardak", "Mutfak", "Yıkamak", "Deterjan"))
        add(card("gy48", gy, "TOST MAKİNESİ", "Ekmek", "Kaşar", "Sıcak", "Kahvaltı", "Bastırmak"))
        add(card("gy49", gy, "SU ISITICISI", "Kaynamak", "Çay", "Kettle", "Elektrik", "Sıcak"))
        add(card("gy50", gy, "ASKILIK", "Mont", "Kıyafet", "Dolap", "Asmak", "Giriş"))
        add(card("gy51", gy, "AYAKKABILIK", "Kapı", "Terlik", "Bot", "Raf", "Ev"))
        add(card("gy52", gy, "ÇÖP KUTUSU", "Atık", "Poşet", "Kapak", "Atmak", "Temizlik"))
        add(card("gy53", gy, "DUŞ BAŞLIĞI", "Banyo", "Su", "Yıkanmak", "Sıcak", "Fıskiye"))
        add(card("gy54", gy, "DİŞ MACUNU", "Fırça", "Nane", "Beyaz", "Köpük", "Ağız"))
        add(card("gy55", gy, "ŞAMPUAN", "Saç", "Banyo", "Köpük", "Yıkamak", "Şişe"))
        add(card("gy56", gy, "SAÇ KURUTMA MAKİNESİ", "Sıcak", "Hava", "Fön", "Islak", "Banyo"))
        add(card("gy57", gy, "ÇALAR SAAT", "Sabah", "Uyanmak", "Zil", "Komodin", "Erken"))
        add(card("gy58", gy, "GECE LAMBASI", "Karanlık", "Yatak", "Loş", "Işık", "Uyumak"))
        add(card("gy59", gy, "KAPI ZİLİ", "Misafir", "Basmak", "Ses", "Giriş", "Açmak"))
        add(card("gy60", gy, "POSTA KUTUSU", "Fatura", "Mektup", "Apartman", "Anahtar", "Kağıt"))

        // ==================== 11. ZOR KELİMELER (+15 -> 60) ====================
        val zk = TabuCategory.ZOR_KELIMELER
        add(card("zk46", zk, "EPİSTEMOLOJİ", "Bilgi", "Felsefe", "Kuram", "Kaynak", "Doğruluk"))
        add(card("zk47", zk, "ONTOLOJİ", "Varlık", "Felsefe", "Gerçeklik", "İnceleme", "Kavram"))
        add(card("zk48", zk, "SOLİPSİZM", "Ben", "Zihin", "Yalnız", "Varlık", "Felsefe"))
        add(card("zk49", zk, "DİYALEKTİK", "Tez", "Antitez", "Sentez", "Çelişki", "Tartışma"))
        add(card("zk50", zk, "AMORTİSMAN", "Değer", "Yıpranma", "Muhasebe", "Masraf", "Süre"))
        add(card("zk51", zk, "STAGFLASYON", "Durgunluk", "Ekonomi", "Fiyat", "İşsizlik", "Kriz"))
        add(card("zk52", zk, "KONSENSÜS", "Uzlaşma", "Ortak", "Karar", "Fikir", "Anlaşma"))
        add(card("zk53", zk, "POLARİZASYON", "Kutuplaşma", "Ayrışma", "Uç", "Toplum", "Karşıt"))
        add(card("zk54", zk, "SPEKÜLASYON", "Tahmin", "Borsa", "Kazanç", "Söylenti", "Risk"))
        add(card("zk55", zk, "PROAKTİF", "Önceden", "Hareket", "Önlem", "Sorun", "Girişken"))
        add(card("zk56", zk, "EGZİSTANSİYALİZM", "Varoluşçuluk", "Özgürlük", "Anlam", "Sartre", "Felsefe"))
        add(card("zk57", zk, "MÜTEŞEBBİS", "Girişim", "İş", "Kurmak", "Risk", "Yatırım"))
        add(card("zk58", zk, "MÜSTEMLEKE", "Sömürge", "Ülke", "Toprak", "Yönetim", "Tarih"))
        add(card("zk59", zk, "TEOKRASİ", "Din", "Devlet", "Yönetim", "Kural", "Rejim"))
        add(card("zk60", zk, "MERİTOKRASİ", "Liyakat", "Yetenek", "Başarı", "Yönetim", "Adalet"))

        // ==================== 12. EĞLENCELİ KELİMELER (+15 -> 60) ====================
        val ek = TabuCategory.EGLENCELI_KELIMELER
        add(card("ek46", ek, "BAHAR TEMİZLİĞİ", "Ev", "Cam", "Halı", "Yorulmak", "Dip Köşe"))
        add(card("ek47", ek, "TATİL VALİZİ", "Kıyafet", "Sığmamak", "Üstüne Oturmak", "Yaz", "Fermuar"))
        add(card("ek48", ek, "SABAH KAHVESİ", "Uyanmak", "Ayılmak", "Kupa", "İşe Gitmek", "Kafein"))
        add(card("ek49", ek, "MESAİ BİTİMİ", "Akşam", "Çıkmak", "Saat", "Ofis", "Mutluluk"))
        add(card("ek50", ek, "CUMA AKŞAMI", "Hafta Sonu", "Plan", "Tatil", "Dinlenmek", "Keyif"))
        add(card("ek51", ek, "PAZAR KAHVALTISI", "Uzun", "Aile", "Çay", "Sofra", "Geç"))
        add(card("ek52", ek, "KEDİ VİDEOSU", "İnternet", "Sevimli", "İzlemek", "Gülmek", "Telefon"))
        add(card("ek53", ek, "MİSAFİR TERLİĞİ", "Kapı", "Giymek", "Ev", "İkram", "Plastik"))
        add(card("ek54", ek, "KUMANDA KAVGASI", "Televizyon", "Kanal", "Kardeş", "Elinden Almak", "Koltuk"))
        add(card("ek55", ek, "SOĞUK SU ŞAKASI", "Duş", "Buz", "Bağırmak", "Islanmak", "Gülmek"))
        add(card("ek56", ek, "YEMEK SEÇMEK", "Sipariş", "Kararsız", "Aç", "Uygulama", "Menü"))
        add(card("ek57", ek, "KULAKLIK DÜĞÜMÜ", "Kablo", "Cep", "Karışmak", "Açmak", "Sinir"))
        add(card("ek58", ek, "UYKU MAHMURLUĞU", "Yeni Uyanmak", "Göz", "Anlamamak", "Sabah", "Yatak"))
        add(card("ek59", ek, "SEPETTE UNUTMAK", "Alışveriş", "İnternet", "İndirim", "Almak", "Uygulama"))
        add(card("ek60", ek, "FOTOĞRAF ÇEKİLİRKEN GÜLMEK", "Poz", "Kamera", "Kahkaha", "Bozulmak", "Tekrar"))

        // ==================== 13. ÇOCUKLAR İÇİN (ÜCRETSİZ +25 -> 60) ====================
        val ck = TabuCategory.COCUKLAR
        add(card("ck36", ck, "KARDAN KALE", "Kar", "Kış", "Duvar", "Oynamak", "Soğuk"))
        add(card("ck37", ck, "UÇAN DAİRE", "Uzay", "Yuvarlak", "Işık", "Gökyüzü", "Uzaylı"))
        add(card("ck38", ck, "RENKLİ TEBEŞİR", "Tahta", "Okul", "Yazmak", "Çizmek", "Toz"))
        add(card("ck39", ck, "KÜÇÜK BALIK", "Akvaryum", "Su", "Yüzmek", "Turuncu", "Yem"))
        add(card("ck40", ck, "OYUN PARKI", "Kaymak", "Sallanmak", "Çocuk", "Bahçe", "Eğlence"))
        add(card("ck41", ck, "ÇOCUK KİTABI", "Resimli", "Okumak", "Sayfa", "Uyku", "Hikaye"))
        add(card("ck42", ck, "KIRTASİYE", "Defter", "Kalem", "Çanta", "Okul", "Almak"))
        add(card("ck43", ck, "DİŞ PERİSİ", "Yastık", "Süt Dişi", "Gece", "Para", "Hediye"))
        add(card("ck44", ck, "RENKLİ ŞEMSİYE", "Yağmur", "Islanmak", "Açmak", "Bulut", "Gökyüzü"))
        add(card("ck45", ck, "ÇİKOLATALI SÜT", "İçmek", "Bardak", "Kahverengi", "Tatlı", "Sabah"))
        add(card("ck46", ck, "MEYVE SUYU", "Pipet", "Kutu", "Portakal", "Vişne", "İçmek"))
        add(card("ck47", ck, "KÜÇÜK KUZU", "Mee", "Beyaz", "Yün", "Çiftlik", "Ot"))
        add(card("ck48", ck, "CİVCİV", "Sarı", "Yumurta", "Cik", "Tavuk", "Küçük"))
        add(card("ck49", ck, "KIRMIZI ELMA", "Meyve", "Isırmak", "Ağaç", "Vitamin", "Tatlı"))
        add(card("ck50", ck, "MİNİK KAPI", "Ev", "Girmek", "Açmak", "Küçük", "Oyuncak"))
        add(card("ck51", ck, "TAHTA BLOK", "Kule", "Dizmek", "Yıkılmak", "Oyuncak", "Şekil"))
        add(card("ck52", ck, "KÖPÜK BALONCUK", "Üflemek", "Sabun", "Uçmak", "Patlamak", "Renkli"))
        add(card("ck53", ck, "KAĞIT UÇAK", "Katlamak", "Atmak", "Uçmak", "Defter", "Sınıf"))
        add(card("ck54", ck, "KAĞIT GEMİ", "Katlamak", "Su", "Yüzmek", "Yağmur", "Beyaz"))
        add(card("ck55", ck, "RÜZGAR GÜLÜ", "Dönmek", "Üflemek", "Renkli", "Çubuk", "Hava"))
        add(card("ck56", ck, "OYUNCAK ARABA", "Tekerlek", "Sürmek", "Halı", "Hızlı", "Yarış"))
        add(card("ck57", ck, "BEBEK EVİ", "Oda", "Oyuncak", "Küçük", "Masa", "Oynamak"))
        add(card("ck58", ck, "YILDIZ ÇIKARTMA", "Aferin", "Defter", "Yapıştırmak", "Öğretmen", "Altın"))
        add(card("ck59", ck, "RENKLİ MANDALİNA", "Turuncu", "Soymak", "Kış", "Dilim", "Meyve"))
        add(card("ck60", ck, "GÜLÜMSEME", "Mutlu", "Yüz", "Diş", "Sevinç", "Kahkaha"))
    }
}
