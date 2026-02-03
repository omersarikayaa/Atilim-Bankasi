package atilimbankasi.core;


public abstract class Kisi {
    private String tcNo; // Kimlik numarası (Değiştirilemez)
    private String adSoyad;

    public Kisi(String tc, String ad) {
        this.tcNo = tc;
        this.adSoyad = ad;
    }


    public abstract void kimlikBilgisiGoster();

    // Getter ve Setter'lar
    public String getAdSoyad() { return adSoyad; }


    public void setAdSoyad(String adSoyad) {
        if(adSoyad != null && adSoyad.trim().length() > 2) {
            this.adSoyad = adSoyad;
        } else {
            System.err.println("[HATA]: Geçersiz isim girişi!");
        }
    }

    public String getTcNo() { return tcNo; }


    @Override
    public String toString() {
        return tcNo + "|" + adSoyad;
    }
}