package atilimbankasi.rapor;

import atilimbankasi.sube.AnaKasa; // Import eklemek kodu temiz tutar
import atilimbankasi.core.LogServisi;


public class SubeDurumRaporu {
    private String subeAdi;
    private double kasaMevcudu;
    private final double KRITIK_ESIK = 100000.0;
    private final double OPTIMAL_ESIK = 500000.0;

    public SubeDurumRaporu(String ad, double nakit) {
        this.subeAdi = ad;
        this.kasaMevcudu = nakit;
    }

    public void raporuYazdir(AnaKasa merkezKasa) {
        System.out.println("\n--- [ŞUBE OPERASYONEL LİKİDİTE RAPORU] ---");
        System.out.println("> Denetlenen Şube : " + subeAdi);
        System.out.println("> Mevcut Kasa     : " + String.format("%.2f", kasaMevcudu) + " TL");

        analizEt(merkezKasa);
        System.out.println("------------------------------------------");
    }

    private void analizEt(AnaKasa merkezKasa) {
        if (kasaMevcudu < KRITIK_ESIK) {
            System.err.println("[ACİL]: Kasa seviyesi kritik! Gişe işlemleri durdurulabilir.");
            System.err.println("[AKSİYON]: Merkez Bankası veya Ana Şubeden nakit sevkiyatı talep edin.");

            double takviyeMiktari = 400000.0;
            if (merkezKasa.nakitCikis(takviyeMiktari)) {
                this.kasaMevcudu += takviyeMiktari;
                System.out.println("[SİSTEM]: Ana Kasa'dan " + takviyeMiktari + " TL şubeye başarıyla transfer edildi.");
                LogServisi.logYaz(subeAdi + " için merkezden nakit ikmali yapıldı.");
            }

        } else if (kasaMevcudu < OPTIMAL_ESIK) {
            System.out.println("[DURUM]: Nakit seviyesi düşük. Gün sonu transferi bekleyiniz.");
        } else {
            System.out.println("[DURUM]: Likidite yeterli. Günlük operasyonlar için güvenli bölge.");
        }

        if (kasaMevcudu > 2000000.0) {
            System.out.println("[UYARI]: Şube sigorta limitleri aşılıyor. Fazla nakdi merkeze transfer edin.");

            double iadeMiktari = kasaMevcudu - OPTIMAL_ESIK;
            this.kasaMevcudu -= iadeMiktari;
            merkezKasa.nakitGiris(iadeMiktari);
            System.out.println("[SİSTEM]: Güvenlik sınırı aşıldığı için " + iadeMiktari + " TL Ana Kasa'ya geri gönderildi.");
        }
    }

    public String getSubeAdi() {
        return subeAdi;
    }
    public void setSubeAdi(String subeAdi) {
        this.subeAdi = subeAdi;
    }
    public double getKasaMevcudu() {
        return kasaMevcudu;
    }
    public void setKasaMevcudu(double kasaMevcudu) {
        this.kasaMevcudu = kasaMevcudu;
    }
}