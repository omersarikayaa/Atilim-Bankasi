package atilimbankasi.calisan;

public class IK_Uzmani extends Calisan {
    public IK_Uzmani(String tc, String ad, String sicil, double maas, String sifre) {

        super(tc, ad, sicil, maas, "IK_UZMANI", sifre);
    }


    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("İNSAN KAYNAKLARI (İK) PANELİ");
        System.out.println("Uzman: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Yetki: Personel Kaydı ve Veritabanı Yönetimi");
        System.out.println("-------------------------------------------");
    }

    @Override
    public String toFileFormat() {
        // Format: TC|AD|SICIL|MAAS|SIFRE|IK_UZMANI
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|IK_UZMANI";
    }


    public void personelKaydiGuncelle(String sicil, String yeniUnvan) {
        System.out.println("[İK SİSTEMİ]: " + sicil + " nolu personelin unvanı " + yeniUnvan + " olarak güncellendi.");

    }

    public void performansNotuGir(String sicil, int puan) {
        System.out.println("[İK SİSTEMİ]: " + sicil + " sicilli personel için performans notu: " + puan);
    }
}