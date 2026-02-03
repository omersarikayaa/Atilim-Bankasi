package atilimbankasi.core;

import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class DosyaServisi {

    // GÜNCELLENEN KISIM: Dosya yolu artık 'uygulama' klasörünü gösteriyor
    private static final String VERI_YOLU = "src/atilimbankasi/veritabani/";


    public static void tumListeyiYaz(String dosyaAdi, List<String> veriler) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VERI_YOLU + dosyaAdi, false))) {
            for (String satir : veriler) {
                if (satir != null && !satir.trim().isEmpty()) {
                    bw.write(satir);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Dosya yazma hatası: " + e.getMessage());
        }
    }


    public static void tekSatirEkle(String dosyaAdi, String yeniVeri) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VERI_YOLU + dosyaAdi, true))) {
            bw.write(yeniVeri);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Veri ekleme hatası: " + e.getMessage());
        }
    }

    // Veriyi tamamen sıfırlayıp yazmak için (VeriDeposu kullanabilir)
    public static void veriyiKaydet(String dosyaAdi, String yeniVeri) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VERI_YOLU + dosyaAdi, false))) {
            bw.write(yeniVeri);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> veriyiOku(String dosyaAdi) {
        List<String> satirlar = new ArrayList<>();
        File dosya = new File(VERI_YOLU + dosyaAdi);

        if (!dosya.exists()) {
            return satirlar; // Dosya yoksa boş liste dön, hata verme.
        }

        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                // BOM karakteri temizliği ve boş satır kontrolü
                if (!satir.trim().isEmpty()) {
                    satirlar.add(satir.replace("\uFEFF", ""));
                }
            }
        } catch (IOException e) {
            System.err.println("Dosya okuma hatası: " + dosyaAdi);
        }
        return satirlar;
    }
}