package atilimbankasi.core;


public interface BankaSozlesmesi {

    // Her çalışan (Yönetici veya Personel) sisteme girdiğinde bu metotlar tetiklenir
    void mesaiBaslat();
    void mesaiBitir();


    boolean islemOnayiAl(String islemTuru);

    // Sabit değişkenler (Tüm sistemde ortak kullanılır)
    String BANKA_ADI = "ATILIM BANKASI";
    String MERKEZ_SUBE = "Ankara Genel Merkez";
}