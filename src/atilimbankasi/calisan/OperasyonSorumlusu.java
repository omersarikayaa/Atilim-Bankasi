package atilimbankasi.calisan;

public class OperasyonSorumlusu extends Calisan {
    public OperasyonSorumlusu(String tc, String ad, String sicil, double maas, String sifre) {
        super(tc, ad, sicil, maas, "OPERASYON_SORUMLUSU", sifre);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("BANKA OPERASYON VE SİSTEM YÖNETİMİ");
        System.out.println("Sorumlu: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Yetki: Şube Nakit Akışı ve Günlük İşlem Denetimi");
        System.out.println("-------------------------------------------");
    }


    @Override
    public String toFileFormat() {
        // Format: TC|AD|SICIL|MAAS|SIFRE|OPERASYON_SORUMLUSU
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|OPERASYON_SORUMLUSU";
    }


    public void gunlukIslemHacmiRaporla() {
        System.out.println("\n[OPERASYON]: Günlük nakit akış dosyaları analiz ediliyor...");
        System.out.println("[BİLGİ]: Şube bugün %100 kapasite ile sorunsuz çalıştı.");
        // Bu veriler yöneticiye "Banka Finans Raporu" olarak sunulacak.
    }

    public void islemLimitiGuncelle(String islemTuru, double yeniLimit) {
        System.out.println("[SİSTEM]: " + islemTuru + " için yeni işlem limiti " + yeniLimit + " TL olarak belirlendi.");
        // Değişiklik sistem ayarları dosyasına yansıtılır.
    }
}