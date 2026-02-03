package atilimbankasi.yatirim;

import atilimbankasi.musteri.Musteri;
import java.util.ArrayList;
import java.util.List;


public class YatirimPortfoyu {
    private String portfoyNo;
    private Musteri sahip;
    private List<HisseSenedi> hisseler; // Varlıkların listesi
    private double nakitBakiye; // Yatırım hesabındaki hazır nakit

    public YatirimPortfoyu(String no, Musteri m) {
        this.portfoyNo = no;
        this.sahip = m;
        this.hisseler = new ArrayList<>();
        this.nakitBakiye = 0.0;
    }

    public void hisseEkle(HisseSenedi h) {
        if (h != null) {
            this.hisseler.add(h);
        }
    }

    public double getToplamPortfoyDegeri() {
        double hisseDegeri = 0;
        for (HisseSenedi h : hisseler) {
            hisseDegeri += h.getToplamDeger();
        }
        return hisseDegeri + nakitBakiye;
    }

    public void portfoyOzetiniGoster() {
        System.out.println("\n--- [YATIRIM PORTFÖYÜ: " + portfoyNo + "] ---");
        System.out.println("> Sahibi        : " + sahip.getAdSoyad());
        System.out.println("> Hisse Sayısı  : " + hisseler.size());
        System.out.println("> Nakit Bakiye  : " + nakitBakiye + " TL");
        System.out.println("> Toplam Varlık : " + String.format("%.2f", getToplamPortfoyDegeri()) + " TL");
        System.out.println("-------------------------------------------");

        if (!hisseler.isEmpty()) {
            System.out.println("Hisse Detayları:");
            for (HisseSenedi h : hisseler) {
                System.out.println("  - " + h.getSembol() + ": " + h.getAdet() + " Adet");
            }
        }
    }

    public String getPortfoyNo() { return portfoyNo; }
    public Musteri getSahip() { return sahip; }
    public double getNakitBakiye() { return nakitBakiye; }
    public void setNakitBakiye(double miktar) { this.nakitBakiye = miktar; }
    public List<HisseSenedi> getHisseler() { return hisseler; }
}