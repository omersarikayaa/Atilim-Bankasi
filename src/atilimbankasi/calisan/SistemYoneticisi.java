package atilimbankasi.calisan;

import atilimbankasi.rapor.RiskDagilimRaporu;
import atilimbankasi.rapor.SubeDurumRaporu;
import java.util.List;

public class SistemYoneticisi extends Calisan {
    public SistemYoneticisi(String tc, String ad, String sicil, double maas, String sifre) {
        super(tc, ad, sicil, maas, "YONETICI", sifre);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n*******************************************");
        System.out.println("* ATILIM BANKASI - ÜST DÜZEY YÖNETİCİ PANELİ *");
        System.out.println("* Yönetici: " + getAdSoyad());
        System.out.println("* Sicil   : " + getSicilNo());
        System.out.println("*******************************************");
    }

    @Override
    public String toFileFormat() {
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|YONETICI";
    }


    public void toplamMaasYukunuHesapla(List<Double> maaslar) {
        if (maaslar == null || maaslar.isEmpty()) {
            System.out.println("[UYARI]: Analiz edilecek personel verisi bulunamadı.");
            return;
        }
        double toplam = 0;
        for (Double m : maaslar) toplam += m;
        System.out.println("[RAPOR]: Toplam Personel Maaş Maliyeti: " + toplam + " TL");
    }

    public double performansHesapla(Calisan c, int tamamlananIslem) {
        double katsayi = 1.0;
        if (c instanceof KrediUzmani) katsayi = 2.5;
        else if (c instanceof GiseGorevlisi) katsayi = 1.2;
        else if (c instanceof MusteriTemsilcisi) katsayi = 1.8;

        double skor = tamamlananIslem * katsayi;
        System.out.println("[PERFORMANS]: " + c.getAdSoyad() + " - Skor: " + skor);
        return skor;
    }

    public void genelBankaDurumunuRaporla(int k, int y, int o, int d, double nakit) {
        // Risk Analizi
        RiskDagilimRaporu rapor = new RiskDagilimRaporu();
        rapor.riskOzeti(k, y, o, d);

        // Şube/Kasa Analizi
        SubeDurumRaporu sube = new SubeDurumRaporu("Merkez Şube", nakit);
        System.out.println("[KASA DENETİMİ]: " + sube.getSubeAdi() + " Mevcut: " + sube.getKasaMevcudu() + " TL");
    }

    public static void bankaFinansalAnaliziYap() {
        double toplamMevduat = atilimbankasi.core.VeriDeposu.toplamVerilenKrediHesapla();
        atilimbankasi.rapor.BankaAnalizRaporu rapor = new atilimbankasi.rapor.BankaAnalizRaporu();

        java.util.ArrayList<atilimbankasi.musteri.Musteri> guncelListe =
                new java.util.ArrayList<>(atilimbankasi.uygulama.VeriYukleyici.musteriListesi);
        rapor.detayliAnalizOlustur(guncelListe);

        System.out.println("\n--- [BANKA GENEL FİNANSAL ANALİZ RAPORU] ---");
        System.out.println("> Toplam Müşteri Mevduatı : " + toplamMevduat + " TL");
        System.out.println("> Banka Net Likidite Durumu: " + toplamMevduat + " TL");
        System.out.println("-------------------------------------------");
    }

    public void personelSilmeOnayiVer(String personelSicil) {
        System.out.println("[YÖNETİCİ ONAYI]: " + personelSicil + " sicilli personelin sistem erişimi sonlandırıldı.");
    }

    public void sistemLoglariniDenetle(List<String> sonLoglar) {
        System.out.println("\n--- [KRİTİK SİSTEM GÜVENLİK DENETİMİ] ---");
        for (int i = 0; i < Math.min(sonLoglar.size(), 5); i++) {
            System.out.println("[LOG]: " + sonLoglar.get(i));
        }
    }
}