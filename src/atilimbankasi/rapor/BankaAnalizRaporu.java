package atilimbankasi.rapor;

import atilimbankasi.musteri.Musteri;
import java.util.ArrayList;


public class BankaAnalizRaporu {
    private double toplamKrediHacmi;
    private double beklenenFaizGeliri;
    private int riskliMusteriSayisi;
    private double toplamMevduat;

    public void detayliAnalizOlustur(ArrayList<Musteri> musteriler) {
        this.toplamKrediHacmi = 0;
        this.beklenenFaizGeliri = 0;
        this.riskliMusteriSayisi = 0;
        this.toplamMevduat = 0;

        for (Musteri m : musteriler) {
            toplamMevduat += m.getBakiye();

            if (m.getRiskGrubu().equals("KRITIK RISK") || m.getRiskGrubu().equals("YUKSEK RISK")) {
                riskliMusteriSayisi++;
            }


            if (m.getAktifKredisi() != null) {
                double tahminiKredi = m.getAylikGelir() * 10;
                toplamKrediHacmi += tahminiKredi;
                beklenenFaizGeliri += (tahminiKredi * m.getAktifKredisi().getFaizOrani() / 100);
            }
        }
        raporuEkranaBas();
    }

    private void raporuEkranaBas() {
        System.out.println("\n============================================");
        System.out.println("      ATILIM BANKASI STRATEJİK RAPORU       ");
        System.out.println("============================================");
        System.out.println("> Toplam Mevduat Gücü  : " + toplamMevduat + " TL");
        System.out.println("> Dağıtılan Kredi Yükü : " + toplamKrediHacmi + " TL");
        System.out.println("> Beklenen Brüt Kâr    : " + beklenenFaizGeliri + " TL");
        System.out.println("> Riskli Dosya Sayısı  : " + riskliMusteriSayisi);
        System.out.println("--------------------------------------------");

        if (toplamMevduat < toplamKrediHacmi) {
            System.out.println("[UYARI]: Likidite riski! Mevduatlar kredileri karşılamıyor.");
        } else {
            System.out.println("[DURUM]: Banka finansal yapısı sağlıklı ve likit.");
        }
        System.out.println("============================================\n");
    }
}