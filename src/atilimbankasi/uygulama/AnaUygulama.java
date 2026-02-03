package atilimbankasi.uygulama;
import atilimbankasi.calisan.*;
import atilimbankasi.core.LogServisi;
import atilimbankasi.core.VeriDeposu;
import java.util.Scanner;


public class AnaUygulama {
    public static void main(String[] args) {
        SistemBaslatici.dosyalariHazirla();


        VeriYukleyici yukleyici = new VeriYukleyici();
        yukleyici.sistemVerileriniYukle();

        LogServisi.logYaz("Sistem Başlatıldı. Veriler yüklendi.");

        Scanner sc = new Scanner(System.in).useLocale(java.util.Locale.US);
        boolean programDevamEdiyor = true;

        while (programDevamEdiyor) {
            System.out.println("\n=========================================");
            System.out.println("      ATILIM BANKASI YÖNETİM SİSTEMİ      ");
            System.out.println("=========================================");
            System.out.println("1. Sisteme Giriş Yap");
            System.out.println("2. Programdan Çıkış");
            System.out.print("Seçiminiz: ");

            String anaSecim = sc.nextLine();

            if (anaSecim.equals("1")) {
                System.out.print("\nSicil No / Kullanıcı Adı: ");
                String girilenSicil = sc.nextLine();
                System.out.print("Şifreniz: ");
                String girilenSifre = sc.nextLine();

                Calisan girenPersonel = kimlikDogrula(girilenSicil, girilenSifre);


                if (girenPersonel != null) {
                    System.out.println("\n[SİSTEM]: Giriş Başarılı. Hoş geldiniz, " + girenPersonel.getAdSoyad());
                    LogServisi.logYaz("Giriş Yapıldı: " + girenPersonel.getAdSoyad());


                    BankaMotoru motor = new BankaMotoru();
                    motor.yetkiPanelineYonlendir(girenPersonel);
                } else {
                    System.err.println("\n[GÜVENLİK UYARISI]: Hatalı Kullanıcı Adı veya Şifre!");
                    LogServisi.logYaz("Hatalı giriş denemesi: " + girilenSicil);
                }

            } else if (anaSecim.equals("2")) {
                System.out.println("Veriler kaydediliyor ve çıkış yapılıyor...");
                programDevamEdiyor = false;
            } else {
                System.out.println("Geçersiz seçim!");
            }
        }
        sc.close();
    }

    private static Calisan kimlikDogrula(String sicil, String sifre) {
        for (Calisan c : VeriDeposu.getPersonelListesi()) {
            if (c.getSicilNo().equalsIgnoreCase(sicil) && c.getSifre().equals(sifre)) {
                return c;
            }
        }
        return null;
    }
}