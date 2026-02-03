package atilimbankasi.karar;


public abstract class KrediTuru {
    private String krediAdi;
    private double faizOrani;
    private int maxVade;

    public KrediTuru(String ad, double faiz, int vade) {
        this.krediAdi = ad;
        this.faizOrani = faiz;
        this.maxVade = vade;
    }

    public double aylikTaksitHesapla(double anaPara, int vade) {
        if (vade > maxVade) {
            System.out.println("[UYARI]: İstenen vade (" + vade + "), bu kredi türü için maksimum sınırı (" + maxVade + ") aşıyor.");
            return -1;
        }
        double toplamGeriOdeme = basitMaliyetHesapla(anaPara);
        return toplamGeriOdeme / vade;
    }

    public abstract void krediSartiGoster();


    public String getKrediAdi() { return krediAdi; }
    public double getFaizOrani() { return faizOrani; }
    public int getMaksVade() { return maxVade; }


    public double basitMaliyetHesapla(double anaPara) {
        return anaPara + (anaPara * (faizOrani / 100) * maxVade);
    }

    @Override
    public String toString() {
        return krediAdi;
    }

    public double toplamGeriOdemeHesapla(double anaPara) {
        // Formül: AnaPara * (1 + (Faiz * Vade / 100))
        return anaPara * (1 + (getFaizOrani() * getMaksVade() / 100));
    }
}