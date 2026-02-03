package atilimbankasi.musteri;

import atilimbankasi.core.Kisi;
import atilimbankasi.karar.KartTuru;
import atilimbankasi.karar.KrediTuru;


public abstract class Musteri extends Kisi {
    private double aylikGelir;
    private int krediNotu;
    private String riskGrubu;
    private double bakiye;
    private KartTuru sahipOlduguKart;
    private KrediTuru aktifKredisi;
    private double krediBorcu;

    private String meslekBilgisi;
    private int yas;

    public Musteri(String tc, String ad, double gelir, int not) {
        super(tc, ad);
        this.aylikGelir = gelir;
        this.krediNotu = not;
        this.riskGrubu = riskGrubuHesapla(not);
        this.bakiye = 0.0;
    }

    public String getMeslekBilgisi() { return meslekBilgisi; }
    public void setMeslekBilgisi(String meslek) { this.meslekBilgisi = meslek; }

    public void promosyonHesapla() {
        System.out.println("\n[ANALİZ]: Maaş taşıma promosyonu hesaplanıyor...");
        double promosyon = getAylikGelir() * 1.5;
        System.out.println("[SONUÇ]: Sayın " + getAdSoyad() + ", " + promosyon + " TL nakit promosyon hakkınız bulunmaktadır.");
    }

    public boolean krediVadesiUygunMu(int istenenVade) {
        return (this.yas + (istenenVade / 12)) <= 75;
    }

    public void ozelPortfoyAnaliziYap() {
        System.out.println("\n[VIP ANALİZ]: " + getAdSoyad() + " için varlık dağılımı inceleniyor...");
        if (this.bakiye > 1000000) {
            System.out.println("> Durum: Milyonluk Portföy");
            System.out.println("> Öneri: Varlıkların %20'si Eurobond, %30'u Altın fonuna yönlendirilmeli.");
        } else {
            System.out.println("> Durum: Standart Portföy");
            System.out.println("> Öneri: Likit fonlarda kalarak fırsat takibi yapılması önerilir.");
        }
    }

    public void setKrediBorcu(double krediBorcu) { this.krediBorcu = krediBorcu; }
    public double getKrediBorcu() { return krediBorcu; }

    private String riskGrubuHesapla(int not) {
        if (not < 40) return "KRITIK RISK";
        if (not < 70) return "YUKSEK RISK";
        if (not < 90) return "ORTA RISK";
        return "DUSUK RISK";
    }

    @Override
    public abstract void kimlikBilgisiGoster();

    public String toFileFormat() {
        return getTcNo() + "|" + getAdSoyad() + "|" + aylikGelir + "|" + krediNotu + "|" + bakiye;
    }

    public void bakiyeGuncelle(double miktar) {
        this.bakiye += miktar;
    }

    public double getAylikGelir() { return aylikGelir; }
    public void setAylikGelir(double gelir) { this.aylikGelir = gelir; }

    public int getKrediNotu() { return krediNotu; }
    public void setKrediNotu(int not) {
        this.krediNotu = not;
        this.riskGrubu = riskGrubuHesapla(not);
    }

    public String getRiskGrubu() { return riskGrubu; }
    public double getBakiye() { return bakiye; }
    public void setBakiye(double bakiye) { this.bakiye = bakiye; }

    public int getYas() { return yas; }
    public void setYas(int yas) { this.yas = yas; }

    public KartTuru getSahipOlduguKart() { return sahipOlduguKart; }
    public void setSahipOlduguKart(KartTuru kart) { this.sahipOlduguKart = kart; }

    public KrediTuru getAktifKredisi() { return aktifKredisi; }
    public void setAktifKredisi(KrediTuru kredi) { this.aktifKredisi = kredi; }


    public KartTuru getKart() {
        return this.sahipOlduguKart;
    }
    public double getGelir() {
        return this.aylikGelir;
    }
}