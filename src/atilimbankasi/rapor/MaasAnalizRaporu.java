package atilimbankasi.rapor;

import java.util.List;

public class MaasAnalizRaporu {


    public void toplamMaasYukunuHesapla(List<Double> maaslar) {
        if (maaslar == null || maaslar.isEmpty()) {
            System.out.println("[UYARI]: Analiz edilecek personel verisi bulunamadı.");
            return;
        }

        double netToplam = 0;
        double maxMaas = 0;
        double minMaas = Double.MAX_VALUE;

        for (Double m : maaslar) {
            netToplam += m;
            if (m > maxMaas) maxMaas = m;
            if (m < minMaas) minMaas = m;
        }

        double ortalamaMaas = netToplam / maaslar.size();
        // Bankanın sırtındaki toplam yük (Maaş + %22.5 SGK ve İşveren Payı simülasyonu)
        double brutMaliyet = netToplam * 1.225;

        raporuEkranaBas(maaslar.size(), netToplam, brutMaliyet, ortalamaMaas, maxMaas, minMaas);
    }

    private void raporuEkranaBas(int kisiSayisi, double net, double brut, double ort, double max, double min) {
        System.out.println("\n============================================");
        System.out.println("      PERSONEL MALİYET ANALİZ RAPORU        ");
        System.out.println("============================================");
        System.out.println("> Toplam Personel Sayısı : " + kisiSayisi);
        System.out.println("> Aylık Net Maaş Ödemesi : " + net + " TL");
        System.out.println("> Toplam İşveren Maliyeti: " + brut + " TL");
        System.out.println("> Ortalama Maaş Düzeyi   : " + String.format("%.2f", ort) + " TL");
        System.out.println("> En Yüksek / En Düşük   : " + max + " / " + min + " TL");
        System.out.println("--------------------------------------------");

        if (brut > 1000000) { // Örnek bir bütçe sınırı
            System.out.println("[KRİTİK]: Personel gideri bütçe sınırını aşıyor!");
        } else {
            System.out.println("[DURUM]: Personel maliyetleri planlanan sınırda.");
        }
        System.out.println("============================================\n");
    }
}