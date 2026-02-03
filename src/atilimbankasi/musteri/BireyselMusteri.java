package atilimbankasi.musteri;

/**
 * BireyselMusteri, bankanın perakende bankacılık hizmeti sunduğu gerçek kişilerdir.
 * Musteri sınıfından türetilmiştir (Inheritance).
 */
public class BireyselMusteri extends Musteri {
    private String meslek;


    public BireyselMusteri(String tc, String ad, double gelir, int not, String meslek, double krediToplam) {
        super(tc, ad, gelir, not);
        this.meslek = meslek;
        this.setMeslekBilgisi(meslek);
        this.setKrediBorcu(krediToplam);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n--- [BİREYSEL MÜŞTERİ PROFİLİ] ---");
        System.out.println("> Ad Soyad   : " + getAdSoyad());
        System.out.println("> TC No      : " + getTcNo());
        System.out.println("> Meslek     : " + meslek);
        System.out.println("> Kredi Notu : " + getKrediNotu());
        System.out.println("> Risk Grubu : " + getRiskGrubu());
        System.out.println("> Kredi Borcu: " + getKrediBorcu() + " TL");
        System.out.println("> Bakiye     : " + getBakiye() + " TL");
        System.out.println("----------------------------------");
    }


    public void krediSkoruDetaylandir() {
        System.out.println("[ANALİZ]: Müşterinin son 6 aylık fatura ödeme performansı inceleniyor...");
        if (getKrediNotu() > 80) {
            System.out.println("[SONUÇ]: Yüksek güvenilir portföy. Özel faiz oranları tanımlanabilir.");
        } else {
            System.out.println("[SONUÇ]: Standart ödeme performansı.");
        }
    }


    @Override
    public void promosyonHesapla() {
        super.promosyonHesapla();
    }

    @Override
    public String toFileFormat() {
        // super.toFileFormat() -> TC|AD|GELIR|NOT|BAKIYE döner
        return super.toFileFormat() + "|BIREYSEL|" + meslek;
    }

    // Getter ve Setter
    public String getMeslek() { return meslek; }
    public void setMeslek(String meslek) {
        this.meslek = meslek;
        this.setMeslekBilgisi(meslek);
    }
}