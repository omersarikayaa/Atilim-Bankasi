package atilimbankasi.istisna;


public class DosyaHatasiException extends BankaException {

    public DosyaHatasiException(String mesaj) {
        // Üst sınıfa (BankaException) yönlendirerek standart mesaj formatını koruyoruz
        super("VERİTABANI ERİŞİM HATASI: " + mesaj, "DB-FILE-500");
    }


    public void hatayiRaporla() {
        System.err.println("\n[KRİTİK]: Veritabanı senkronizasyonu başarısız oldu.");
        System.err.println("[ÇÖZÜM]: Lütfen 'veritabani' klasöründeki dosyaların açık olmadığını kontrol edin.");
    }
}