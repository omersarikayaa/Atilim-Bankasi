package atilimbankasi.calisan;

import atilimbankasi.core.LogServisi;
import atilimbankasi.musteri.Musteri; // Müşteri etkileşimi için eklendi

public class Mufettis extends Calisan {
    private String denetimBolgesi;

    public Mufettis(String tc, String ad, String sicil, double maas, String sifre, String bolge) {
        super(tc, ad, sicil, maas, "MUFETTIS", sifre);
        this.denetimBolgesi = bolge;
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n-------------------------------------------");
        System.out.println("BANKA TEFTİŞ VE DENETİM PANELİ");
        System.out.println("Müfettiş: " + getAdSoyad() + " [Sicil: " + getSicilNo() + "]");
        System.out.println("Denetim Bölgesi: " + denetimBolgesi);
        System.out.println("Yetki: İşlem Kayıtları (Log) Analizi");
        System.out.println("-------------------------------------------");
    }


    public void supheliIslemKontrolu(Musteri m, double miktar) {
        // 1. ADIM: Miktar kontrolü (Hafızadaki kural tetikleniyor)
        if (miktar > 50000) {
            System.out.println("\n[!] YÜKSEK TUTAR ALARMI: " + m.getAdSoyad() + " tarafından yapılan " + miktar + " TL tutarındaki işlem şüpheli görüldü!");

            // 2. ADIM: Müşteri verileriyle profil eşleştirme
            System.out.println("[DENETİM]: Müşteri Mesleği: " + m.getMeslekBilgisi() + " | Bankadaki Toplam Varlığı: " + m.getBakiye() + " TL");

            // 3. ADIM: Derinlemesine detay inceleme canlandırılıyor
            musteriDetaylariniIncele(m);
        } else {
            System.out.println("[SİSTEM]: " + miktar + " TL tutarındaki işlem rutin denetim sınırları içerisindedir.");
        }
    }


    private void musteriDetaylariniIncele(Musteri m) {
        System.out.println("[İNCELEME]: " + m.getAdSoyad() + " isimli müşterinin geçmiş tüm para hareketleri ve " + denetimBolgesi + " bölgesindeki şubelerle olan ilişkisi taranıyor...");

        // Log servisine kritik kayıt düşme
        LogServisi.logYaz("KRITIK_DENETIM: Müfettiş (" + getSicilNo() + ") yüksek tutarlı işlem incelemesi başlattı: " + m.getAdSoyad());

        System.out.println("[SONUÇ]: İnceleme raporu oluşturuldu ve Bölge Teftiş Kuruluna iletildi.");
    }


    @Override
    public String toFileFormat() {
        return getTcNo() + "|" + getAdSoyad() + "|" + getSicilNo() + "|" +
                getMaas() + "|" + getSifre() + "|MUFETTIS|" + denetimBolgesi;
    }


    public void supheliIslemDenetle(String personelSicil) {
        System.out.println("\n[TEFTİŞ]: " + personelSicil + " sicilli personelin son işlemleri inceleniyor...");
        System.out.println("[SONUÇ]: Herhangi bir usulsüzlük tespit edilmedi. (Bölge: " + denetimBolgesi + ")");
    }

    // Getter ve Setter
    public String getDenetimBolgesi() { return denetimBolgesi; }
    public void setDenetimBolgesi(String denetimBolgesi) { this.denetimBolgesi = denetimBolgesi; }
}