package atilimbankasi.calisan;


public class SubeMuduru extends Calisan {
    private double onayLimiti;

    public SubeMuduru(String tc, String ad, String sicil, double maas, String sifre, double limit) {
        // Unvanı dosya sistemiyle uyumlu "SUBE_MUDURU" olarak güncelledik
        super(tc, ad, sicil, maas, "SUBE_MUDURU", sifre);
        this.onayLimiti = limit;
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n*******************************************");
        System.out.println("* ŞUBE YÖNETİM VE OPERASYON PANELİ        *");
        System.out.println("* Müdür: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("* Şube Yetkisi: Kredi Onay ve Personel Denetimi");
        System.out.println("* Kredi Onay Yetki Limiti: " + onayLimiti + " TL");
        System.out.println("*******************************************");
    }


    @Override
    public String toFileFormat() {
        // Format: TC|AD|SICIL|MAAS|SIFRE|SUBE_MUDURU|OnayLimiti
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|SUBE_MUDURU|" + onayLimiti;
    }

    public void subeFinansalDurumRaporla() {
        System.out.println("\n[ŞUBE ANALİZ]: " + getAdSoyad() + " sorumluluğundaki şube verileri okunuyor...");
        System.out.println("[BİLGİ]: Şube nakit dengesi ve kredi risk puanları 'İyi' seviyededir.");
    }


    public void setOnayLimiti(double yeniLimit) {
        this.onayLimiti = yeniLimit;
        System.out.println("[SİSTEM]: Şube onay limiti " + yeniLimit + " TL olarak güncellendi.");
    }

    public double getOnayLimiti() { return onayLimiti; }
}