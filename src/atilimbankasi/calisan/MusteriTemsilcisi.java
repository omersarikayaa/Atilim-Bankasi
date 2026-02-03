package atilimbankasi.calisan;

import atilimbankasi.core.VeriDeposu;
import atilimbankasi.core.LogServisi;
import atilimbankasi.musteri.Musteri;
import atilimbankasi.musteri.BireyselMusteri;
import atilimbankasi.karar.*; // KartTuru, StandartKart, PlatinumKart, OnayMotoru entegrasyonu
import java.util.ArrayList;
import java.util.List;

public class MusteriTemsilcisi extends Calisan {
    private int portfoyLimit;
    private final List<String> portfoydekiMusteriTcListesi;

    public MusteriTemsilcisi(String tc, String ad, String sifre, String sicil, double maas, int limit) {
        super(tc, ad, sicil, maas, "MUSTERI_TEMSILCISI", sifre);
        this.portfoyLimit = limit;
        this.portfoydekiMusteriTcListesi = new ArrayList<>();
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("MÜŞTERİ İLİŞKİLERİ VE PORTFÖY YÖNETİMİ");
        System.out.println("Temsilci: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Portföy Durumu: " + portfoydekiMusteriTcListesi.size() + "/" + portfoyLimit);
        System.out.println("Yetki: Yeni Müşteri Kaydı ve Bilgi Güncelleme");
        System.out.println("-------------------------------------------");
    }

    @Override
    public String toFileFormat() {
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|MUSTERI_TEMSILCISI|" + portfoyLimit;
    }


    public void musteriKartSegmentAnalizi(String musteriTc) {
        Musteri m = VeriDeposu.tcIleMusteriBul(musteriTc);
        if (m == null) {
            System.out.println("[HATA]: Müşteri bulunamadı.");
            return;
        }

        System.out.println("\n--- [KART SEGMENT ANALİZİ: " + m.getAdSoyad() + "] ---");

        KartTuru atanacakKart;

        if (m.getAylikGelir() >= 50000.0) {
            atanacakKart = new PlatinumKart();
            ((PlatinumKart) atanacakKart).vipHizmetBilgisiGoster();
        } else if (m.getAylikGelir() >= 15000.0) {
            atanacakKart = new AltinKart();
        } else {
            atanacakKart = new StandartKart();
        }


        double hesaplananLimit = OnayMotoru.kartLimitiHesapla(m, atanacakKart);

        if (atanacakKart instanceof StandartKart && hesaplananLimit > 0) {
            boolean limitUygun = ((StandartKart) atanacakKart).temelLimitKontrol(5000.0);
            System.out.println("[DENETİM]: Standart kart 5.000 TL harcama testi: " + (limitUygun ? "UYGUN" : "LIMIT DIŞI"));
        }

        System.out.println("[SONUÇ]: Müşteriye önerilen segment: " + atanacakKart.getKartAdi());
        LogServisi.islemKaydet(getSicilNo(), "Kart Segment Analizi Yapıldı: " + musteriTc + " -> " + atanacakKart.getKartAdi());
    }

    public boolean portfoyeMusteriEkle(String musteriTc, String ad, double gelir, int not, String meslek) {
        if (portfoydekiMusteriTcListesi.size() < portfoyLimit) {
            Musteri yeniM = new BireyselMusteri(musteriTc, ad, gelir, not, meslek, 0.0);
            VeriDeposu.yeniMusteriKaydet(yeniM);

            portfoydekiMusteriTcListesi.add(musteriTc);
            System.out.println("[SİSTEM]: " + musteriTc + " nolu müşteri portföyünüze ve sisteme eklendi.");
            LogServisi.islemKaydet(getSicilNo(), "Yeni Müşteri Portföye Eklendi: " + musteriTc);
            musteriKartSegmentAnalizi(musteriTc);

            return true;
        } else {
            System.out.println("[UYARI]: Portföy limitiniz dolu! Yeni müşteri ekleyemezsiniz.");
            return false;
        }
    }

    public void musteriBilgiGuncelle(String musteriTc, String alan, String yeniDeger) {
        Musteri m = VeriDeposu.tcIleMusteriBul(musteriTc);
        if (m != null) {
            System.out.println("[GÜNCELLEME]: " + m.getAdSoyad() + " isimli müşterinin '" + alan + "' bilgisi '" + yeniDeger + "' olarak değiştirildi.");
            LogServisi.islemKaydet(getSicilNo(), "Müşteri Bilgi Güncelleme: " + musteriTc + " - " + alan);
            VeriDeposu.musteriDosyasiniGuncelle();

            if (alan.equalsIgnoreCase("gelir")) {
                System.out.println("[SİSTEM]: Gelir değişikliği nedeniyle kart segmenti yeniden analiz ediliyor...");
                musteriKartSegmentAnalizi(musteriTc);
            }
        } else {
            System.out.println("[HATA]: Müşteri bulunamadı.");
        }
    }

    public int getPortfoyLimit() { return portfoyLimit; }
    public void setPortfoyLimit(int portfoyLimit) { this.portfoyLimit = portfoyLimit; }
}