package atilimbankasi.calisan;

public class KartSorumlusu extends Calisan {

    public KartSorumlusu(String tc, String ad, String sicil, double maas, String sifre) {

        super(tc, ad, sicil, maas, "KART_SORUMLUSU", sifre);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("KART OPERASYON VE GÜVENLİK PANELİ");
        System.out.println("Sorumlu: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Yetki: Kart Basımı ve Müşteri Kart Segmentasyonu");
        System.out.println("-------------------------------------------");
    }

    @Override
    public String toFileFormat() {
        // Format: TC|AD|SICIL|MAAS|SIFRE|KART_SORUMLUSU
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|KART_SORUMLUSU";
    }


    public void kartBasimSifrelemeKontrolu() {
        System.out.println("[SİSTEM]: Kart çiplerindeki güvenlik algoritmaları denetleniyor...");
        System.out.println("[BİLGİ]: Kart basım ünitesi çalışmaya hazır.");
    }


    public void musteriKartSegmentiGuncelle(String musteriAd, String yeniSegment) {
        System.out.println("[GÜNCELLEME]: " + musteriAd + " isimli müşterinin kartı '" + yeniSegment + "' olarak güncellendi.");
        // Bu değişiklik log dosyasına kaydedilecek ve yönetici raporuna yansıyacaktır.
    }
}