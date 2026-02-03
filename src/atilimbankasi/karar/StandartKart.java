package atilimbankasi.karar;


public class StandartKart extends KartTuru {

    public StandartKart() {
        // Kart adı, Asgari Gelir Şartı (0.0 TL), Limit Çarpanı (Maaşın 1.5 katı)
        super("Standart", 0.0, 1.5);
    }

    @Override
    public void kartOzellikleriniYazdir() {
        System.out.println("\n--- [STANDART KART ÖZELLİKLERİ] ---");
        System.out.println("> Aidatsız kullanım imkanı.");
        System.out.println("> Tüm ATM'lerden ortak nakit çekim.");
        System.out.println("> Temel alışverişlerde %1.5 puan kazanımı.");
        System.out.println("> Günlük harcama limiti: Gelirin 1.5 katı.");
        System.out.println("-----------------------------------");
    }


    @Override
    public double getAsgariGelirSarti() {
        // Standart kart için herhangi bir gelir şartı aranmaz
        return 0.0;
    }

    @Override
    public double getLimitCarpani() {
        // Standart kart limiti aylık gelirin 1.5 katıdır
        return 1.5;
    }

    public boolean temelLimitKontrol(double harcama) {
        // Standart kartlarda ekstra bir esneklik tanınmaz
        return harcama <= (getGunlukLimit());
    }
}