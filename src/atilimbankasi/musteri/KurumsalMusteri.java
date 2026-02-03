package atilimbankasi.musteri;

/**
 * KurumsalMusteri, bankanın ticari ve kurumsal bankacılık hizmeti sunduğu tüzel kişiliklerdir.
 * Musteri sınıfından türetilmiştir (Inheritance).
 */
public class KurumsalMusteri extends Musteri {
    private String vergiNo;
    private String sirketUnvani;

    public KurumsalMusteri(String tc, String ad, double gelir, int not, String vNo, String unvan, double krediToplam) {
        super(tc, ad, gelir, not);
        this.vergiNo = vNo;
        this.sirketUnvani = unvan;

        this.setKrediBorcu(krediToplam);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n--- [KURUMSAL MÜŞTERİ TİCARİ PROFİLİ] ---");
        System.out.println("> Şirket Ünvanı : " + sirketUnvani);
        System.out.println("> Vergi No       : " + vergiNo);
        System.out.println("> Yetkili (TC)   : " + getAdSoyad() + " (" + getTcNo() + ")");
        System.out.println("> Yıllık Ciro    : " + (getAylikGelir() * 12) + " TL");
        System.out.println("> Mevcut Bakiye  : " + getBakiye() + " TL");
        System.out.println("> Toplam Borç    : " + getKrediBorcu() + " TL");
        System.out.println("> Kredi Notu     : " + getKrediNotu());
        System.out.println("> Risk Grubu     : " + getRiskGrubu());
        System.out.println("-----------------------------------------");
    }


    public void ticariYatirimAnalizi() {
        System.out.print("[KURUMSAL]");
        super.ozelPortfoyAnaliziYap();
    }


    public void sirketAnalizRaporuSun() {
        System.out.println("\n[TİCARİ ANALİZ]: " + sirketUnvani + " şirketinin finansal verileri çekiliyor...");
        System.out.println("> Vergi dairesi borç durumu: TEMİZ.");
        System.out.println("> Ticaret Sicil Gazetesi onayı: GÜNCEL.");
        System.out.println("> Analiz Notu: Ticari kredi limitleri artırılabilir.");
    }


    @Override
    public String toFileFormat() {
        // super.toFileFormat() -> TC|AD|GELIR|NOT|BAKIYE döner
        return super.toFileFormat() + "|KURUMSAL|" + vergiNo + "|" + sirketUnvani;
    }

    public String getVergiNo() { return vergiNo; }
    public void setVergiNo(String vergiNo) { this.vergiNo = vergiNo; }
    public String getSirketUnvani() { return sirketUnvani; }
    public void setSirketUnvani(String sirketUnvani) { this.sirketUnvani = sirketUnvani; }
}