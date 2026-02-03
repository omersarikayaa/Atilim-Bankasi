package atilimbankasi.calisan;


public class YatirimDanismani extends Calisan {

    public YatirimDanismani(String tc, String ad, String sicil, double maas, String sifre) {
        // Unvanı dosya sistemiyle uyumlu "YATIRIM_DANISMANI" olarak güncelledik
        super(tc, ad, sicil, maas, "YATIRIM_DANISMANI", sifre);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("YATIRIM VE VARLIK YÖNETİM PANELİ");
        System.out.println("Danışman: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Yetki: Portföy Analizi ve Yatırım Güncelleme");
        System.out.println("-------------------------------------------");
    }


    @Override
    public String toFileFormat() {
        // Format: TC|AD|SICIL|MAAS|SIFRE|YATIRIM_DANISMANI
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|YATIRIM_DANISMANI";
    }


    public void musteriVarlikProfiliGuncelle(String musteriAd, String yeniProfil) {
        System.out.println("[GÜNCELLEME]: " + musteriAd + " isimli müşterinin yatırım profili '" + yeniProfil + "' olarak güncellendi.");
        // Bu işlem loglara ve müşteri dosyasına yansıyacaktır.
    }


    public void toplamYatirimHacmiHesapla() {
        System.out.println("\n[ANALİZ]: Müşteri portföylerindeki fon ve hisse senedi dağılımı kontrol ediliyor...");
        System.out.println("[BİLGİ]: Toplam yönetilen varlık hacmi raporu oluşturuldu.");
    }
}