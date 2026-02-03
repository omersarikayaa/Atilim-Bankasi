package atilimbankasi.karar;


public class PlatinumKart extends KartTuru {

    public PlatinumKart() {
        // Kart adı, Asgari Gelir Şartı (50.000 TL), Limit Çarpanı (Maaşın 5 katı)
        super("Platinum", 50000.0, 5.0);
    }

    @Override
    public void kartOzellikleriniYazdir() {
        System.out.println("\n--- [PLATINUM VIP KART AYRICALIKLARI] ---");
        System.out.println("> Tüm dünya havalimanlarında ücretsiz Lounge erişimi.");
        System.out.println("> 7/24 Özel Bankacılık Asistanı ve Concierge hizmeti.");
        System.out.println("> Seyahat sigortası ve yurt dışı harcamalarında 2 kat puan.");
        System.out.println("> Esnek ödeme ve yüksek nakit avans limitleri.");
        System.out.println("------------------------------------------");
    }



    @Override
    public double getAsgariGelirSarti() {
        return 50000.0;
    }

    @Override
    public double getLimitCarpani() {
        return 5.0;
    }

    public void vipHizmetBilgisiGoster() {
        System.out.println("[BİLGİ]: Bu kart sahibi müşteriler 'Öncelikli Müşteri' statüsündedir.");
    }
}