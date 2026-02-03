package atilimbankasi.karar;


public class AltinKart extends KartTuru {

    public AltinKart() {
        // Kart adı, Günlük Limit, Puan Kazanım Oranı (%)
        super("Altın (Gold)", 25000.0, 3.0);
    }

    @Override
    public void kartOzellikleriniYazdir() {
        System.out.println("\n--- [ALTIN KART AVANTAJLARI] ---");
        System.out.println("> Restoran ve seyahat harcamalarında %3 puan kazanımı.");
        System.out.println("> 25.000 TL'ye kadar günlük alışveriş limiti.");
        System.out.println("> Anlaşmalı mağazalarda +3 taksit imkanı.");
        System.out.println("--------------------------------");
    }

    @Override
    public double getAsgariGelirSarti() {
        // Altın kart alabilmek için gereken minimum aylık gelir
        return 15000.0;
    }

    @Override
    public double getLimitCarpani() {
        // Kart limiti hesaplanırken aylık gelirin kaçla çarpılacağı (Örn: 4 katı)
        return 4.0;
    }

    public boolean limitKontrolEt(double miktar) {
        return miktar <= getGunlukLimit();
    }
}