package atilimbankasi.sube;

import atilimbankasi.core.LogServisi;

public class AnaKasa {
    private double toplamNakit;
    private String sonSayimTarihi;
    private final double MINIMUM_RESERV = 1000000.0; // 1 Milyon TL altına düşmemeli

    public AnaKasa(double nakit, String tarih) {
        this.toplamNakit = nakit;
        this.sonSayimTarihi = tarih;
    }


    public void nakitGiris(double miktar) {
        if (miktar > 0) {
            this.toplamNakit += miktar;
            LogServisi.logYaz("ANA KASA: +" + miktar + " TL giriş yapıldı.");
        }
    }

    public boolean nakitCikis(double miktar) {
        if (miktar > 0 && (toplamNakit - miktar) >= 0) {
            this.toplamNakit -= miktar;
            LogServisi.logYaz("ANA KASA: -" + miktar + " TL çıkış yapıldı.");

            if (toplamNakit < MINIMUM_RESERV) {
                System.out.println("[UYARI]: Ana kasa rezervi kritik seviyenin altına düştü!");
            }
            return true;
        }
        System.out.println("[HATA]: Kasa bakiyesi yetersiz!");
        return false;
    }

    public double getToplamNakit() { return toplamNakit; }
    public String getSonSayimTarihi() { return sonSayimTarihi; }
    public void setSonSayimTarihi(String tarih) { this.sonSayimTarihi = tarih; }

    public void kasaDurumunuGoster() {
        System.out.println("\n--- [MERKEZ ANA KASA DURUMU] ---");
        System.out.println("> Toplam Mevcut: " + String.format("%.2f", toplamNakit) + " TL");
        System.out.println("> Son Sayım    : " + sonSayimTarihi);
        System.out.println("--------------------------------");
    }
}