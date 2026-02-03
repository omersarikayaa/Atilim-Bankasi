package atilimbankasi.musteri;

/**
 * VipMusteri sınıfı.
 * krediToplam parametresi üst sınıftaki borç alanına atanmıştır.
 */
public class VipMusteri extends Musteri {
    private double toplamVarlik;

    public VipMusteri(String tc, String ad, double gelir, int not, double varlik, double krediToplam) {
        super(tc, ad, gelir, not);
        this.toplamVarlik = varlik;

        this.setKrediBorcu(krediToplam);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n--- [VIP / ÖZEL BANKACILIK PROFİLİ] ---");
        System.out.println("> Sayın       : " + getAdSoyad());
        System.out.println("> Segment     : VIP (Yüksek Varlık Grubu)");
        System.out.println("> Toplam Varlık: " + toplamVarlik + " TL");
        System.out.println("> Toplam Borç  : " + getKrediBorcu() + " TL"); // Borç bilgisi eklendi
        System.out.println("> Kredi Notu   : " + getKrediNotu());
        System.out.println("> Risk Grubu   : " + getRiskGrubu());
        System.out.println("---------------------------------------");
    }

    public void ozelPortfoyAnaliziYap() {
        System.out.println("\n[VIP ANALİZ]: Müşterinin varlık/borç dengesi inceleniyor...");
        System.out.println("> Net Varlık: " + (toplamVarlik - getKrediBorcu()) + " TL");

        if (toplamVarlik > 1000000) {
            System.out.println("> Öneri: Varlıkların %20'si Eurobond, %30'u Altın fonuna yönlendirilmeli.");
        } else {
            System.out.println("> Öneri: Likit fonlarda kalarak fırsat takibi yapılması önerilir.");
        }
    }

    @Override
    public String toFileFormat() {
        return super.toFileFormat() + "|" + toplamVarlik;
    }

    public double getToplamVarlik() { return toplamVarlik; }
    public void setToplamVarlik(double toplamVarlik) { this.toplamVarlik = toplamVarlik; }
}