package atilimbankasi.uygulama;

import atilimbankasi.core.DosyaServisi;
import atilimbankasi.core.LogServisi;
import java.io.File;

public class SistemBaslatici {


    private static final String VERI_YOLU = "src/atilimbankasi/veritabani/";

    public static void dosyalariHazirla() {
        System.out.println("[SİSTEM]: Dosya bütünlüğü kontrol ediliyor...");


        File f = new File(VERI_YOLU + "calisanlar.txt");

        if (!f.exists() || f.length() == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("10101010101|Ahmet Yonetici|SY-01|55000.0|admin123|YONETICI\n");
            sb.append("20202020202|Ayse Kredi|KU-01|38500.0|kredi123|KREDI_UZMANI\n");

            DosyaServisi.veriyiKaydet("calisanlar.txt", sb.toString());
            LogServisi.logYaz("Sistem: calisanlar.txt varsayılan verilerle oluşturuldu.");
            System.out.println("> Personel tablosu oluşturuldu.");
        }


        File m = new File(VERI_YOLU + "musteriler.txt");
        if (!m.exists() || m.length() == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("901|Mehmet Bireysel|25000|85|1500|BIREYSEL|Muhendis|0.0\n");
            sb.append("902|Atilim Holding|450000|92|125000|KURUMSAL|3456789-TicaretAS|0.0\n");

            DosyaServisi.veriyiKaydet("musteriler.txt", sb.toString());
            LogServisi.logYaz("Sistem: musteriler.txt varsayılan verilerle oluşturuldu.");
            System.out.println("> Müşteri tablosu oluşturuldu.");
        }


        File l = new File(VERI_YOLU + "sistem_loglari.txt");
        if (!l.exists()) {
            LogServisi.logYaz("Banka Log Sistemi Başlatıldı.");
        }

        System.out.println("[SİSTEM]: Dosya kontrolü tamamlandı.\n");
    }
}