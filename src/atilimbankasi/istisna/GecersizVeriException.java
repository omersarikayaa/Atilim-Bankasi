package atilimbankasi.istisna;

public class GecersizVeriException extends BankaException {

    public GecersizVeriException(String mesaj) {
        // Üst sınıfa özel hata koduyla (VALIDATION-400) gönderiyoruz
        super("GİRDİ DOĞRULAMA HATASI: " + mesaj, "VALID-400");
    }


    public void kuralHatirlat(String beklenenFormat) {
        System.out.println("\n[İPUCU]: Veri şu formatta olmalı: " + beklenenFormat);
    }
}