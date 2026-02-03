package atilimbankasi.sube;

import atilimbankasi.core.LogServisi;


public class ATM {
    private String atmNo;
    private String konum;
    private double nakitStok;
    private final double MAX_KAPASITE = 500000.0;

    public ATM(String no, String konum, double stok) {
        this.atmNo = no;
        this.konum = konum;
        this.nakitStok = stok;
    }

    public boolean paraCek(double miktar) {
        if (miktar > 0 && miktar <= nakitStok) {
            this.nakitStok -= miktar;
            LogServisi.logYaz("ATM " + atmNo + ": " + miktar + " TL para çekildi.");
            return true;
        }
        System.out.println("[ATM HATA]: Yetersiz nakit veya geçersiz miktar!");
        return false;
    }


    public void nakitYukle(double miktar) {
        if (nakitStok + miktar <= MAX_KAPASITE) {
            this.nakitStok += miktar;
            LogServisi.logYaz("ATM " + atmNo + ": " + miktar + " TL yükleme yapıldı.");
        } else {
            System.out.println("[UYARI]: ATM kapasitesi aşılıyor!");
        }
    }

    public void durumGoster() {
        double dolulukOrani = (nakitStok * 100) / MAX_KAPASITE;
        System.out.println("\n--- [ATM DURUM RAPORU] ---");
        System.out.println("> ID: " + atmNo + " | Konum: " + konum);
        System.out.println("> Mevcut Nakit: " + nakitStok + " TL");
        System.out.println("> Doluluk: %" + String.format("%.2f", dolulukOrani));

        if (dolulukOrani < 10) {
            System.err.println("[KRİTİK]: Nakit tükeniyor, sevkiyat gerekli!");
        }
        System.out.println("--------------------------");
    }

    // Getters
    public String getAtmNo() { return atmNo; }
    public String getKonum() { return konum; }
    public double getNakitStok() { return nakitStok; }
}