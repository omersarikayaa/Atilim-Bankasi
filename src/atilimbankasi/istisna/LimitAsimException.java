package atilimbankasi.istisna;


public class LimitAsimException extends BankaException {

    private double asilanMiktar;

    public LimitAsimException(String mesaj, double miktar) {
        super("LİMİT İHLALİ: " + mesaj + " (Aşılan Tutar: " + miktar + " TL)", "LIMIT-SEC-500");
        this.asilanMiktar = miktar;
    }

    public double getAsilanMiktar() {
        return asilanMiktar;
    }
}