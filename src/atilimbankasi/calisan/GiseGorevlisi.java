package atilimbankasi.calisan;

public class GiseGorevlisi extends Calisan {
    private boolean kasaYetkisiVarMi;
    private int aktifGiseNo;
    private final double GUNLUK_ISLEM_LIMITI = 100000.0; // Gişe için sabit limit

    public GiseGorevlisi(String tc, String ad, String sicil, double maas, String sifre, int giseNo) {
        // Unvanı "GISE_GOREVLISI" olarak standartlaştırdık
        super(tc, ad, sicil, maas, "GISE_GOREVLISI", sifre);
        this.kasaYetkisiVarMi = true;
        this.aktifGiseNo = giseNo;
    }

    // Gişe görevlisinin kimliğini panelde şık bir şekilde gösterir
    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("GİŞE GÖREVLİSİ PANELİ");
        System.out.println("Personel: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Aktif Gişe No: " + aktifGiseNo);
        System.out.println("Günlük Yetki Limiti: " + GUNLUK_ISLEM_LIMITI + " TL");
        System.out.println("-------------------------------------------");
    }

    /**
     * HAYAT VERİLEN METOT 1: Limit sorgulama
     * Bu metot limitKontrolEt içerisinde kullanılır.
     */
    public double getGunlukLimit() {
        return GUNLUK_ISLEM_LIMITI;
    }

    /**
     * HAYAT VERİLEN METOT 2: Gişe limit kontrolü yapar.
     * "miktar <= getGunlukLimit()" mantığı burada canlandı.
     */
    public boolean limitKontrolEt(double miktar) {
        return miktar <= getGunlukLimit();
    }

    /**
     * Calisan sınıfındaki soyut metodu burada dolduruyoruz.
     */
    @Override
    public String toFileFormat() {
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|GISE_GOREVLISI";
    }


    public void bakiyeGuncelle(String musteriAd, double miktar, boolean yatiriliyorMu) {

        if (!this.kasaYetkisiVarMi) {
            System.out.println("[REDDEDİLDİ]: Gişe görevlisinin nakit işlem yetkisi kapalıdır!");
            System.out.println("[HATA]: Lütfen şube yöneticisi ile iletişime geçiniz.");
            return;
        }


        if (!limitKontrolEt(miktar)) {
            System.out.println("[UYARI]: " + miktar + " TL, gişe günlük işlem limitini (" + getGunlukLimit() + ") aşıyor!");
            System.out.println("[SİSTEM]: İşlem reddedildi. Lütfen şube müdürüne yönlendiriniz.");
            return;
        }

        if (yatiriliyorMu) {
            System.out.println("[GİŞE-" + aktifGiseNo + "]: " + miktar + " TL tutarındaki mevduat " + musteriAd + " hesabına yatırıldı.");
        } else {
            System.out.println("[GİŞE-" + aktifGiseNo + "]: " + miktar + " TL tutarındaki ödeme " + musteriAd + " hesabından çekildi.");
        }
    }


    public boolean isKasaYetkisiVarMi() {
        return kasaYetkisiVarMi;
    }

    public void setKasaYetkisiVarMi(boolean yetki) {
        this.kasaYetkisiVarMi = yetki;
    }


    public int getAktifGiseNo() {
        return aktifGiseNo;
    }

    public void setAktifGiseNo(int giseNo) {
        this.aktifGiseNo = giseNo;
    }
}