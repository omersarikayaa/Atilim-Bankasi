package atilimbankasi.karar;

public class KonutKredisi extends KrediTuru {

    public KonutKredisi() {
        // Kredi Adı, Aylık Faiz Oranı (%), Maksimum Vade (Ay)
        super("Konut Kredisi", 1.29, 120);
    }

    @Override
    public void krediSartiGoster() {
        System.out.println("\n--- [KONUT KREDİSİ BAŞVURU ŞARTLARI] ---");
        System.out.println("> Satın alınacak konut için Ekspertiz Raporu.");
        System.out.println("> Tapu üzerine banka lehine birinci derece ipotek.");
        System.out.println("> Maksimum vade sınırı: 120 Ay (10 Yıl).");
        System.out.println("> Kredi Limiti: Ekspertiz değerinin max %80'i.");
        System.out.println("> Aylık Faiz Oranı: %" + getFaizOrani());
        System.out.println("-----------------------------------------");
    }


    public double maxKrediHesapla(double ekspertizDegeri) {
        return ekspertizDegeri * 0.80;
    }


    public void krediOzetiGoster(double anaPara, int vade) {
        double toplamBorc = anaPara * (1 + (getFaizOrani() * vade / 100));
        System.out.println("[RAPOR]: Toplam Geri Ödeme: " + toplamBorc + " TL");
        System.out.println("[BİLGİ]: Zorunlu DASK ve Hayat Sigortası dahil edilmiştir.");
    }
    @Override public double getFaizOrani() { return 1.20; }
    @Override public int getMaksVade() { return 120; }
}