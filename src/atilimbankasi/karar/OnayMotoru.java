package atilimbankasi.karar;

import atilimbankasi.musteri.Musteri;


public class OnayMotoru {


    public static boolean krediOnaylanabilirMi(Musteri m, KrediTuru k, double istenenTutar) {
        // 1. Kriter: Kredi Notu Eşiği (70 ve üzeri)
        // Müşteri sınıfındaki getKrediNotu() metoduna bağlanır
        boolean notUygun = m.getKrediNotu() >= 70;

        // 2. Kriter: Risk Grubu Kontrolü
        // Müşteri sınıfındaki getRiskGrubu() verisini analiz eder
        boolean riskUygun = !m.getRiskGrubu().equalsIgnoreCase("KRITIK RISK");

        // 3. Kriter: Gelir/Borç Oranı (Yıllık gelirin %50'si kuralı)
        // Hafızadaki KrediTuru'ndan gelen basitMaliyetHesapla mantığıyla entegre edilebilir
        boolean gelirUygun = istenenTutar <= (m.getAylikGelir() * 12 * 0.5);

        System.out.println("\n--- [KREDİ ÖN DEĞERLENDİRME ANALİZİ] ---");
        System.out.println("Başvuru Türü      : " + k.getKrediAdi());
        System.out.println("> Kredi Notu Onayı  : " + (notUygun ? "BAŞARILI" : "RED"));
        System.out.println("> Risk Analizi Onayı: " + (riskUygun ? "BAŞARILI" : "RED"));
        System.out.println("> Gelir Uyumluluğu  : " + (gelirUygun ? "BAŞARILI" : "RED"));

        if (notUygun && riskUygun && gelirUygun) {
            System.out.println("[SONUÇ]: Kredi ön onayı verildi. Uzman incelemesine gönderiliyor.");
            k.krediSartiGoster();
            return true;
        } else {
            System.out.println("[SONUÇ]: Kredi başvurusu kriterlere uyum sağlamadığı için reddedildi.");
            return false;
        }
    }

    /**
     * Kart segmentine (Altın, Platinum, Standart) göre limit belirler.
     * Hafızadaki KartTuru abstract metodlarını (getAsgariGelirSarti) kullanarak çalışır.
     */
    public static double kartLimitiHesapla(Musteri m, KartTuru kt) {

        // Polimorfizm Devrede: kt nesnesi Platinum ise 50.000, Altın ise 15.000 şartına bakar
        double asgariSart = kt.getAsgariGelirSarti();

        if (m.getAylikGelir() >= asgariSart) {
            // Hafızadaki getLimitCarpani() metoduna göre (VIP için 5x, Altın için 4x)
            double hesaplananLimit = m.getAylikGelir() * kt.getLimitCarpani();

            System.out.println("\n[ONAY]: " + kt.getKartAdi() + " başvurusu onaylandı.");
            kt.kartOzellikleriniYazdir(); // Kartın avantajlarını ekrana basar
            System.out.println("[BİLGİ]: Tanımlanan Kart Limiti: " + hesaplananLimit + " TL");

            return hesaplananLimit;
        }

        System.out.println("\n[RED]: Müşteri geliri (" + m.getAylikGelir() + " TL), "
                + kt.getKartAdi() + " için gereken " + asgariSart + " TL şartını sağlamıyor.");
        return 0.0;
    }
}