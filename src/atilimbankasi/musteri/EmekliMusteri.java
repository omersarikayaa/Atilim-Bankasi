package atilimbankasi.musteri;


public class EmekliMusteri extends Musteri {
    private int yas;

    public EmekliMusteri(String tc, String ad, double gelir, int not, int yas, double krediToplam) {
        super(tc, ad, gelir, not);
        this.yas = yas;

        this.setYas(yas);
        this.setKrediBorcu(krediToplam);
    }

    @Override
    public void kimlikBilgisiGoster() {
        System.out.println("\n--- [EMEKLİ MÜŞTERİ HİZMET PANELİ] ---");
        System.out.println("> Ad Soyad      : " + getAdSoyad());
        System.out.println("> TC No         : " + getTcNo());
        System.out.println("> Yaş           : " + yas);
        System.out.println("> Aylık Maaş    : " + getAylikGelir() + " TL");
        System.out.println("> Kredi Borcu   : " + getKrediBorcu() + " TL");
        System.out.println("> Kredi Notu    : " + getKrediNotu());
        System.out.println("> Bakiye        : " + getBakiye() + " TL");
        System.out.println("> Durum         : Maaş Müşterisi");
        System.out.println("--------------------------------------");
    }


    @Override
    public void promosyonHesapla() {
        super.promosyonHesapla();
    }


    @Override
    public boolean krediVadesiUygunMu(int istenenVade) {
        // Üst sınıftaki "(yas + (vade/12)) <= 75" kuralını tetikler
        return super.krediVadesiUygunMu(istenenVade);
    }

    @Override
    public int getYas() { return yas; }

    @Override
    public void setYas(int yas) {
        this.yas = yas;
        super.setYas(yas);
    }
}