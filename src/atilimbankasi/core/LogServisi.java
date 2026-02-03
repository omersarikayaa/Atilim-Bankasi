package atilimbankasi.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class LogServisi {

    private static final String LOG_DOSYASI = "sistem_loglari.txt";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void logYaz(String mesaj) {
        islemKaydet("SISTEM", mesaj);
    }

    public static void islemKaydet(String sicilNo, String islemTuru) {
        String zamanDamgasi = LocalDateTime.now().format(FORMATTER);
        String logSatiri = String.format("[%s] Personel: %-10s | İşlem: %s",
                zamanDamgasi, sicilNo, islemTuru);

        DosyaServisi.tekSatirEkle(LOG_DOSYASI, logSatiri);
    }

    public static void loglariGoster() {
        System.out.println("\n--- [SİSTEM HAREKET KAYITLARI - LOGS] ---");
        // Okurken de aynı şekilde sadece dosya adını veriyoruz
        List<String> loglar = DosyaServisi.veriyiOku(LOG_DOSYASI);

        if (loglar == null || loglar.isEmpty()) {
            System.out.println("[BİLGİ]: Henüz bir işlem kaydı bulunmuyor.");
        } else {
            // Son 15 logu göster
            int baslangic = Math.max(0, loglar.size() - 15);
            for (int i = baslangic; i < loglar.size(); i++) {
                System.out.println(loglar.get(i));
            }
        }
        System.out.println("------------------------------------------");
    }
}