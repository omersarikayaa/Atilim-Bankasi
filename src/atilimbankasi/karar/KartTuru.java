package atilimbankasi.karar;


public abstract class KartTuru {
    private String kartAdi;
    private double gunlukLimit; // Alışveriş limiti
    private double puanOrani;   // Harcamadan kazanılacak puan yüzdesi

    public KartTuru(String ad, double limit, double puan) {
        this.kartAdi = ad;
        this.gunlukLimit = limit;
        this.puanOrani = puan;
    }


    public boolean limitKontrolEt(double harcamaTutari) {
        if (harcamaTutari <= gunlukLimit) {
            return true;
        } else {
            System.out.println("[RED]: İşlem tutarı (" + harcamaTutari + " TL), kartınızın günlük limitini (" + gunlukLimit + " TL) aşmaktadır.");
            return false;
        }
    }


    public void puanHesapla(double harcamaTutari) {
        double kazanilanPuan = (harcamaTutari * puanOrani) / 100;
        System.out.println("[PUAN]: Bu harcamadan " + kazanilanPuan + " TL değerinde puan kazandınız.");
    }

    public boolean kartVerilebilirMi(double musteriGelir) {
        boolean uygunMu = musteriGelir >= getAsgariGelirSarti();
        if (!uygunMu) {
            System.out.println("[UYARI]: Müşteri geliri (" + musteriGelir + "), " + kartAdi + " için gereken alt limitin (" + getAsgariGelirSarti() + ") altında.");
        }
        return uygunMu;
    }


    public abstract double getAsgariGelirSarti();
    public abstract double getLimitCarpani();
    public abstract void kartOzellikleriniYazdir();


    public String getKartAdi() { return kartAdi; }
    public double getGunlukLimit() { return gunlukLimit; }
    public void setGunlukLimit(double limit) { this.gunlukLimit = limit; }
    public double getPuanOrani() { return puanOrani; }

    @Override
    public String toString() {
        return kartAdi;
    }
}