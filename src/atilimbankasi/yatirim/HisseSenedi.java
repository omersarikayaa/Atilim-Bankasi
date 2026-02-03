package atilimbankasi.yatirim;

import atilimbankasi.core.LogServisi;


public class HisseSenedi {
    private String sembol;
    private int adet;
    private double alisFiyati;
    private double guncelFiyat;

    public HisseSenedi(String sembol, int adet, double fiyat) {
        this.sembol = sembol.toUpperCase();
        this.adet = adet;
        this.alisFiyati = fiyat;
        this.guncelFiyat = fiyat; // Başlangıçta güncel fiyat alış fiyatına eşittir
    }

    public double karZararHesapla() {
        return (guncelFiyat - alisFiyati) * adet;
    }

    public double karZararYuzdesi() {
        return ((guncelFiyat - alisFiyati) / alisFiyati) * 100;
    }

    public void fiyatGuncelle(double yeniFiyat) {
        if (yeniFiyat > 0) {
            this.guncelFiyat = yeniFiyat;
            LogServisi.logYaz(sembol + " hissesi güncellendi: " + yeniFiyat + " TL");
        }
    }

    public void hisseDetayGoster() {
        double kz = karZararHesapla();
        String durum = (kz >= 0) ? "[KÂR]" : "[ZARAR]";

        System.out.println("\n--- [YATIRIM ANALİZİ: " + sembol + "] ---");
        System.out.println("> Miktar: " + adet + " Adet");
        System.out.println("> Maliyet: " + alisFiyati + " TL | Güncel: " + guncelFiyat + " TL");
        System.out.println("> Net Durum: " + durum + " " + String.format("%.2f", kz) + " TL");
        System.out.println("> Değişim: %" + String.format("%.2f", karZararYuzdesi()));
        System.out.println("----------------------------------");
    }

    public String getSembol() { return sembol; }
    public int getAdet() { return adet; }
    public double getAlisFiyati() { return alisFiyati; }
    public double getGuncelFiyat() { return guncelFiyat; }
    public double getToplamDeger() { return guncelFiyat * adet; }
}