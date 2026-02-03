package atilimbankasi.calisan;

import atilimbankasi.musteri.Musteri;
import atilimbankasi.karar.*; // KrediTuru, EgitimKredisi, OnayMotoru vb.

public class KrediUzmani extends Calisan {

    private final double GUNLUK_ONAY_LIMITI = 1000000.0;

    public KrediUzmani(String tc, String ad, String sicil, double maas, String sifre) {
        super(tc, ad, sicil, maas, "KREDI_UZMANI", sifre);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("KREDİ VE RİSK ANALİZ PANELİ");
        System.out.println("Uzman: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Yetki: Kredi Onaylama ve Limit Güncelleme");
        System.out.println("Günlük Onay Yetkisi: " + GUNLUK_ONAY_LIMITI + " TL");
        System.out.println("-------------------------------------------");
    }

    @Override
    public String toFileFormat() {
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|KREDI_UZMANI";
    }


    public double getGunlukLimit() {
        return GUNLUK_ONAY_LIMITI;
    }

    // --- HAYAT VERİLEN METOT 1: Gelir Uygunluk Denetimi ---
    public boolean uygunlukKontrolEt(double musteriGelir, double altLimit) {
        return musteriGelir >= altLimit;
    }

    // --- HAYAT VERİLEN METOT 2: Tutar Limit Denetimi ---
    public boolean limitKontrolEt(double miktar) {
        // "miktar <= getGunlukLimit()" mantığı burada canlandı.
        return miktar <= getGunlukLimit();
    }


    public void krediRiskAnaliziYap(Musteri m, KrediTuru k, double istenenTutar) {
        System.out.println("\n[SİSTEM]: " + m.getAdSoyad() + " için " + k.getKrediAdi() + " analizi başlatıldı.");


        double bankaAltLimit = 15000.0;
        if (!uygunlukKontrolEt(m.getAylikGelir(), bankaAltLimit)) {
            System.out.println("[UZMAN REDDİ]: Müşteri geliri (" + m.getAylikGelir() + ") kredi alt limitinin altında!");
            return;
        }

        // OnayMotoru tetikleniyor
        boolean onayDurumu = OnayMotoru.krediOnaylanabilirMi(m, k, istenenTutar);

        if (onayDurumu) {
            System.out.println("[UZMAN ONAYI]: Kredi kriterleri sağlandı.");

            double toplamMaliyet = k.basitMaliyetHesapla(istenenTutar);
            System.out.println("[MALİYET ANALİZİ]: Toplam Geri Ödeme (Vade Sonunda): " + toplamMaliyet + " TL");

            if (k instanceof IhtiyacKredisi) {
                double taksit = ((IhtiyacKredisi) k).aylikTaksitHesapla(istenenTutar, k.getMaksVade());
                System.out.println("[ÖDEME PLANI]: Aylık Tahmini Taksit: " + taksit + " TL");
            } else if (k instanceof KonutKredisi) {
                ((KonutKredisi) k).krediOzetiGoster(istenenTutar, k.getMaksVade());
            } else if (k instanceof TasitKredisi) {
                ((TasitKredisi) k).ekBilgiGoster();
            } else if (k instanceof EgitimKredisi) {
                System.out.println("[BİLGİ]: Eğitim kredisi ödemeleri okul dönemine göre ertelenebilir.");
            }
        }   else {
            System.out.println("[UZMAN REDDİ]: Kredi başvurusu risk kriterlerine veya gelir şartına takıldı.");
        }
    }


    public void egitimKredisiSimulasyonu(double okulUcreti) {
        EgitimKredisi ek = new EgitimKredisi();
        double maliyet = ek.basitMaliyetHesapla(okulUcreti);
        System.out.println("\n--- [EĞİTİM KREDİSİ SİMÜLASYONU] ---");
        System.out.println("Okul Ücreti: " + okulUcreti + " TL");
        System.out.println("Vade: " + ek.getMaksVade() + " Ay");
        System.out.println("Basit Toplam Maliyet: " + maliyet + " TL");
        System.out.println("------------------------------------");
    }

    public void krediRiskAnaliziYap(String musteriAd, int krediNotu) {
        System.out.println("\n[ANALİZ]: " + musteriAd + " için risk puanı inceleniyor: " + krediNotu);
        if (krediNotu > 70) {
            System.out.println("[SONUÇ]: Kredi onayı için uygun profil.");
        } else {
            System.out.println("[SONUÇ]: Kredi başvurusu reddedildi (Düşük Not).");
        }
    }

    public void konutKredisiLimitAnalizi(double evDegeri) {
        KonutKredisi kk = new KonutKredisi();
        double maxLimit = kk.maxKrediHesapla(evDegeri);
        System.out.println("[GAYRİMENKUL ANALİZ]: Evin değeri " + evDegeri + " TL.");
        System.out.println("[SONUÇ]: Verilebilecek maksimum kredi (%80): " + maxLimit + " TL.");
    }

    public void tasitKredisiLimitAnalizi(double kaskoDegeri, int aracYasi) {
        TasitKredisi tk = new TasitKredisi();
        double maxLimit = tk.maxTasitKredisiHesapla(kaskoDegeri, aracYasi);
        System.out.println("[ARAÇ ANALİZ]: Kasko Değeri: " + kaskoDegeri + " | Araç Yaşı: " + aracYasi);
        if(maxLimit > 0) {
            System.out.println("[SONUÇ]: Araç yaşına göre verilebilecek limit: " + maxLimit + " TL.");
        } else {
            System.out.println("[RED]: 10 yaşından büyük araçlara kredi tanımlanamaz.");
        }
    }

    public void musteriKrediLimitiGuncelle(String musteriAd, double yeniLimit) {
        // YENİ: limitKontrolEt kullanımı (getGunlukLimit() ile senkronize)
        if (limitKontrolEt(yeniLimit)) {
            System.out.println("[GÜNCELLEME]: " + musteriAd + " isimli müşterinin yeni kredi limiti: " + yeniLimit + " TL.");
        } else {
            System.out.println("[RED]: Güncellemek istediğiniz " + yeniLimit + " TL, uzman yetki limitinizin (" + getGunlukLimit() + ") üzerindedir!");
        }
    }
}