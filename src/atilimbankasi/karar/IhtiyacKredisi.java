package atilimbankasi.karar;

public class IhtiyacKredisi extends KrediTuru {

    public IhtiyacKredisi() {
        // Kredi Adı, Aylık Faiz Oranı (%), Maksimum Vade (Ay)
        super("İhtiyaç Kredisi", 3.45, 36);
    }

    @Override
    public void krediSartiGoster() {
        System.out.println("\n--- [İHTİYAÇ KREDİSİ BAŞVURU ŞARTLARI] ---");
        System.out.println("> Son 3 aya ait onaylı gelir belgesi (Maaş Bordrosu).");
        System.out.println("> Minimum 6 aylık SGK dökümü.");
        System.out.println("> Maksimum vade sınırı: 36 Ay.");
        System.out.println("> Aylık Faiz Oranı: %" + getFaizOrani());
        System.out.println("------------------------------------------");
    }


    public double aylikTaksitHesapla(double anaPara, int vade) {
        if (vade > getMaksVade()) {
            System.out.println("[UYARI]: Maksimum vade 36 ay olabilir!");
            vade = getMaksVade();
        }
        // Basit faizli taksit hesaplama simülasyonu
        double toplamBorc = anaPara * (1 + (getFaizOrani() * vade / 100));
        return toplamBorc / vade;
    }
    @Override public double getFaizOrani() { return 3.45; }
    @Override public int getMaksVade() { return 36; }
}