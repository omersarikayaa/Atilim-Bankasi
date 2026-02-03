package atilimbankasi.core;

import atilimbankasi.calisan.Calisan;
import atilimbankasi.karar.*; // Kart sınıflarını (Altin, Platinum, Standart) çekmek için
import atilimbankasi.musteri.Musteri;
import atilimbankasi.uygulama.VeriYukleyici;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VeriDeposu {

    public static Musteri tcIleMusteriBul(String tc) {
        if (tc == null || tc.isBlank()) return null;

        String arananTC = tc.trim().replace("\uFEFF", "");
        Musteri bulunanMusteri = null;


        for (Musteri m : VeriYukleyici.musteriListesi) {
            String listeTc = m.getTcNo().trim().replace("\uFEFF", "");
            if (listeTc.equals(arananTC)) {
                bulunanMusteri = m;
                break;
            }
        }


        if (bulunanMusteri == null) {
            // Hata ayıklama için bu satırı kullanabilirsin:
            // System.out.println("[DEBUG]: RAM'de " + VeriYukleyici.musteriListesi.size() + " müşteri var ama bu TC yok: " + arananTC);
            return null;
        }


        List<String> kartDosyasi = DosyaServisi.veriyiOku("kartlar.txt");

        for (String satir : kartDosyasi) {
            if (satir.isEmpty()) continue;

            String[] veri = satir.split("\\|");

            if (veri.length >= 5) {
                // Dosyadan gelen TC temizliği (Yapıyı koruyarak)
                String dosyaTc = veri[0].trim().replace("\uFEFF", "");

                if (dosyaTc.equals(arananTC)) {
                    try {
                        String kartTipi = veri[4].trim();
                        double limit = Double.parseDouble(veri[3].trim());

                        KartTuru kart;
                        if (kartTipi.equalsIgnoreCase("Platinum")) kart = new PlatinumKart();
                        else if (kartTipi.contains("Altın") || kartTipi.contains("Gold")) kart = new AltinKart();
                        else kart = new StandartKart();

                        kart.setGunlukLimit(limit);
                        bulunanMusteri.setSahipOlduguKart(kart);

                    } catch (Exception e) {
                        System.err.println("[HATA]: Kart verisi işlenemedi: " + e.getMessage());
                    }
                    break;
                }
            }
        }

        return bulunanMusteri;
    }


    public static List<Calisan> getPersonelListesi() {
        return VeriYukleyici.personelListesi;
    }

    public static int riskGrubunaGoreSay(String riskGrubu) {
        int sayac = 0;
        for (Musteri m : VeriYukleyici.musteriListesi) {
            if (m.getRiskGrubu().equalsIgnoreCase(riskGrubu)) {
                sayac++;
            }
        }
        return sayac;
    }

    public static void yeniMusteriKaydet(Musteri yeniMusteri) {
        VeriYukleyici.musteriListesi.add(yeniMusteri);
        DosyaServisi.tekSatirEkle("musteriler.txt", yeniMusteri.toFileFormat());
    }



    public static void yeniKartKaydet(Musteri m, KartTuru kart) {
        m.setSahipOlduguKart(kart);
        Random rnd = new Random();
        long kartNo = 4000000000000000L + (long)(rnd.nextDouble() * 1000000000000000L);
        int cvc = 100 + rnd.nextInt(900);
        String varsayilanSifre = "1234";

        String kartSatiri = m.getTcNo() + "|" + kartNo + "|" + varsayilanSifre + "|" +
                kart.getGunlukLimit() + "|" + kart.getKartAdi() + "|" + cvc;

        DosyaServisi.tekSatirEkle("kartlar.txt", kartSatiri);
        System.out.println("[VERİ DEPOSU]: Kart veritabanına ve sisteme işlendi.");
    }


    public static void kartLimitiniGuncelle(Musteri m) {
        List<String> kartlar = DosyaServisi.veriyiOku("kartlar.txt");
        boolean degisiklikYapildi = false;
        String arananTC = m.getTcNo().trim();

        for (int i = 0; i < kartlar.size(); i++) {
            String[] satirVerisi = kartlar.get(i).split("\\|");


            String dosyaTc = satirVerisi[0].trim().replace("\uFEFF", "");

            if (dosyaTc.equals(arananTC)) {
                satirVerisi[3] = String.valueOf(m.getSahipOlduguKart().getGunlukLimit());
                String guncelSatir = String.join("|", satirVerisi);
                kartlar.set(i, guncelSatir);
                degisiklikYapildi = true;
                break;
            }
        }

        if (degisiklikYapildi) {
            DosyaServisi.tumListeyiYaz("kartlar.txt", kartlar);
        }
    }

    public static double toplamVerilenKrediHesapla() {
        double toplam = 0.0;
        for (Musteri m : VeriYukleyici.musteriListesi) {
            toplam += m.getKrediBorcu();
        }
        return toplam;
    }

    public static void musteriDosyasiniGuncelle() {
        List<String> veriFormatliListe = new ArrayList<>();
        for (Musteri m : VeriYukleyici.musteriListesi) {
            veriFormatliListe.add(m.toFileFormat());
        }
        DosyaServisi.tumListeyiYaz("musteriler.txt", veriFormatliListe);
    }
}