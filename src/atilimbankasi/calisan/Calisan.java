package atilimbankasi.calisan;

import atilimbankasi.core.Kisi;

public abstract class Calisan extends Kisi {
    private String sicilNo;
    private double maas;
    private String unvan;
    private String sifre;

    public Calisan(String tc, String ad, String sicil, double maas, String unvan, String sifre) {
        super(tc, ad);
        this.sicilNo = sicil;
        this.maas = (maas > 0) ? maas : 0;
        this.unvan = unvan;
        this.sifre = sifre;
    }


    public abstract void kimlikBilgisiGoster();
    public abstract String toFileFormat();


    public String getSicilNo() { return sicilNo; }
    public double getMaas() { return maas; }
    public String getSifre() { return sifre; }
    public String getUnvan() { return unvan; }


    public void setMaas(double maas) {
        if (maas > 0) this.maas = maas;
    }

    public void setUnvan(String unvan) {
        if (unvan != null && !unvan.trim().isEmpty()) {
            this.unvan = unvan;
            System.out.println("[BİLGİ]: Personel unvanı '" + unvan + "' olarak güncellendi.");
        } else {
            System.err.println("[HATA]: Geçersiz unvan girişi!");
        }
    }
    public void setSifre(String sifre) {
        this.sifre = sifre;
    }
}