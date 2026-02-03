package atilimbankasi.istisna;

public class BankaException extends Exception {


  private String hataKodu;


  public BankaException(String mesaj, String hataKodu) {
    super("\n[!] HATA KODU [" + hataKodu + "]: " + mesaj);
    this.hataKodu = hataKodu;
  }

  public String getHataKodu() {
    return hataKodu;
  }
}