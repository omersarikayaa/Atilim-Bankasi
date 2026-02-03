package atilimbankasi.rapor;


public class RiskDagilimRaporu {

    public void riskOzeti(int kritik, int yuksek, int orta, int dusuk) {
        int toplamMusteri = kritik + yuksek + orta + dusuk;

        System.out.println("\n============================================");
        System.out.println("      BANKA PORTFÖY RİSK ANALİZ RAPORU      ");
        System.out.println("============================================");

        if (toplamMusteri == 0) {
            System.out.println("[UYARI]: Analiz edilecek müşteri verisi bulunamadı.");
            return;
        }

        double kritikYuzde = (kritik * 100.0) / toplamMusteri;
        double yuksekYuzde = (yuksek * 100.0) / toplamMusteri;
        double guvenliYuzde = ((orta + dusuk) * 100.0) / toplamMusteri;

        System.out.printf("> KRITİK RİSK (Takipteki) : %% %.2f (%d Kişi)%n", kritikYuzde, kritik);
        System.out.printf("> YÜKSEK RİSK (İzleme)    : %% %.2f (%d Kişi)%n", yuksekYuzde, yuksek);
        System.out.printf("> GÜVENLİ LİMAN (Orta/Düş): %% %.2f (%d Kişi)%n", guvenliYuzde, (orta + dusuk));
        System.out.println("--------------------------------------------");

        stratejikTavsiyeVer(kritikYuzde, yuksekYuzde);
        System.out.println("============================================\n");
    }

    private void stratejikTavsiyeVer(double kritikPuan, double yuksekPuan) {
        if (kritikPuan + yuksekPuan > 30) {
            System.out.println("[ALARM]: Kredi muslukları derhal kapatılmalı!");
        } else if (kritikPuan > 10) {
            System.out.println("[DURUM]: Risk seviyesi stabil ancak izleme gerektiriyor.");
        } else {
            System.out.println("[DURUM]: Banka portföyü son derece sağlıklı.");
        }
    }
}