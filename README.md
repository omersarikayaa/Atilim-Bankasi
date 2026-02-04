🏦 Atılım Bankası - Kurumsal Bankacılık ve Finansal Yönetim Sistemi
Geliştirici: Ömer Faruk Sarıkaya Teknoloji: Java (OOP), Custom File I/O, Design Patterns Sürüm: v2.0 (Enterprise Edition)

🎯 Projenin Amacı ve Vizyonu
Bu proje, bir bankanın sadece gişe işlemlerini değil; arka ofis (back-office), denetim, insan kaynakları, kredi tahsis ve yatırım yönetimi gibi karmaşık süreçlerini simüle etmek amacıyla geliştirdiğim kapsamlı bir otomasyon sistemidir.

Projede hazır bir veritabanı (SQL) kullanmak yerine, veri kalıcılığını ve ilişkisel bütünlüğü yönetmek adına kendi dosya tabanlı veritabanı mimarimi (Custom File System DB) tasarladım. Amaç, Nesne Yönelimli Programlama (OOP) prensiplerini gerçek hayat senaryolarına (Polimorfizm, Kalıtım, Encapsulation) en doğru şekilde uygulamaktır.

---

🏗️ Yazılım Mimarisi ve Paket Yapısı
Projeyi spagetti koddan uzak tutmak ve kurumsal bir standart yakalamak için Modüler Katmanlı Mimari kullandım. Kodları incelediğinizde göreceğiniz paket yapısının mantığı şöyledir:

```

atilimbankasi/

├── uygulama/       # Sisteme giriş noktası ve "BankaMotoru" (Brain)

├── calisan/        # Personel hiyerarşisi (Polimorfik yapı)

├── musteri/        # Müşteri segmentasyonu (VIP, Kurumsal, Bireysel)

├── karar/          # Kredi ve Kart Onay Motorları (Business Logic)

├── sube/           # Şube, ATM ve Ana Kasa likidite yönetimi

├── yatirim/        # Borsa, Hisse Senedi ve Portföy yönetim modülü

├── rapor/          # İstatistik ve Risk Analiz sınıfları

├── istisna/        # Custom Exception (Özel Hata) sınıfları

└── veritabani/     # .txt tabanlı veri saklama katmanı

```

---

🚀 Modüller ve Teknik Özellikler
Kodlarını ve ekran görüntülerini detaylıca inceleyerek, projenin öne çıkan 6 ana teknik modülünü şu şekilde dokümante ettim:

1. Rol Bazlı Yetkilendirme (RBAC) ve Personel Yönetimi

Sisteme giriş yapan kişinin rolüne (`instanceof` kontrolü ile) göre arayüz dinamik olarak değişir. `BankaMotoru` sınıfında göreceğiniz üzere her rolün kendi paneli vardır:

• Müfettiş: Şüpheli işlemleri (`supheliIslemKontrolu`) ve personeli denetler.

• Kredi Uzmanı: `OnayMotoru`nu kullanarak müşterinin risk skoruna göre kredi verir.

• İK Uzmanı: Personel performansını puanlar ve terfi süreçlerini yönetir.

• Operasyon Sorumlusu: Bankanın günlük işlem hacmini raporlar.

2. Akıllı Kredi ve Karar Destek Mekanizması (`karar` Paketi)

Kredi verme işlemi statik değildir. `AnalizMotoru` sınıfı müşteriyi inceler:

• Müşterinin Kredi Notu ve Gelir Durumu analiz edilir.

• Limit Aşım Kontrolü: İstenen tutar bankanın risk limitlerini aşıyorsa `LimitAsimException` fırlatılır ve işlem engellenir.

• Kredi türüne (Konut, Taşıt, Eğitim) göre faiz ve geri ödeme planı otomatik çıkarılır.

3. Yatırım ve Portföy Yönetimi (`yatirim` Paketi)

Bu modül, bankacılık sistemini basit bir para yatırma uygulamasından ayırır.

• Hisse Senedi Alım/Satım: Müşteriler (özellikle VIP) portföylerine hisse senedi (Örn: THYAO) ekleyebilir.

• Canlı Değerleme: `YatirimPortfoyu` sınıfı, anlık fiyat değişimlerine göre müşterinin toplam varlığını günceller.

• Risk Profili: Yatırım Danışmanı, müşterinin risk profilini (Agresif/Muhafazakar) belirleyerek yönlendirme yapar.

4. Güvenlik ve Denetim (Audit Trails)

Sistemde yapılan her işlem "iz bırakır".

• Loglama: `LogServisi` sınıfı, kritik işlemleri (Yüksek tutarlı EFT, Personel Silme vb.) tarih ve saat etiketiyle `sistem_loglari.txt` dosyasına yazar.

• Yönetici Paneli: Sistem Yöneticisi, bu logları inceleyerek güvenlik ihlallerini tespit edebilir.

5. Özel Hata Yönetimi (`istisna` Paketi)

Java'nın standart hataları yerine, senaryoya uygun kendi hatalarımı yazdım. Bu sayede kullanıcıya "Hata oluştu" demek yerine sorunu tam anlatabiliyorum:

• `BankaException`: Genel çatı hatası.

• `LimitAsimException`: Kredi veya nakit çekim limitleri aşıldığında tetiklenir.

• `GecersizVeriException`: Hatalı TC veya format girişlerinde devreye girer.

6. Dosya Tabanlı Veri Kalıcılığı (Custom Persistence)

Veritabanı bağlantısı (JDBC) kullanmak yerine, dosya okuma/yazma (I/O) yeteneklerimi göstermek için özel bir Parsing (Ayrıştırma) algoritması geliştirdim.

• Program açıldığında `musteriler.txt`, `calisanlar.txt`, `subeler.txt` okunur ve nesnelere dönüştürülür (Mapping).

• Program kapanırken veya işlem yapıldığında veriler güncellenerek tekrar dosyaya yazılır.

---

💻 Nasıl Çalıştırılır?
1. Projeyi IntelliJ IDEA ile açın.

2. `src` klasörü altındaki `veritabani` paketinde `.txt` dosyalarının olduğundan emin olun (İlk çalışmada otomatik oluşmazsa manuel eklenebilir).

3. uygulama paketindeki `AnaUygulama` (veya Main) sınıfını çalıştırın.

4. Konsol ekranındaki yönergeleri takip ederek Yönetici, Personel veya Müşteri olarak giriş yapın.

---

📊 Örnek Senaryo (User Story)
• Adım 1: Müşteri Temsilcisi sisteme girer, yeni bir müşteri oluşturur ve gelir bilgisini girer.

• Adım 2: Yatırım Danışmanı, bu müşterinin VIP statüsünde olduğunu görerek ona özel bir `YatirimPortfoyu` tanımlar ve hisse senedi alır.

• Adım 3: Kredi Uzmanı, müşterinin talebi üzerine `OnayMotoru`nu çalıştırır; sistem geliri yeterli bulursa krediyi onaylar.

• Adım 4: Müfettiş, gün sonunda `LogServisi` kayıtlarını inceleyerek yapılan bu işlemlerin doğruluğunu teyit eder.

---

Bu proje, Nesne Yönelimli Programlama dersi kapsamında, gerçek dünyadaki bankacılık yazılımlarının mimarisi örnek alınarak geliştirilmiştir.
