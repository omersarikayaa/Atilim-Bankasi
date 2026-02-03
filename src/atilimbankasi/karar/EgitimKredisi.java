package atilimbankasi.karar;


public class EgitimKredisi extends KrediTuru {

    public EgitimKredisi() {
        // Kredi Adı, Faiz Oranı (Aylık %), Maksimum Vade (Ay)
        super("Eğitim Kredisi", 1.99, 24);
    }

    @Override
    public void krediSartiGoster() {
        System.out.println("\n--- [EĞİTİM KREDİSİ BAŞVURU ŞARTLARI] ---");
        System.out.println("> Geçerli bir öğrenci belgesi veya okul kayıt faturası.");
        System.out.println("> 18 yaş altı için veli onayı ve gelir belgesi.");
        System.out.println("> Maksimum vade sınırı: 24 Ay.");
        System.out.println("> Aylık Faiz Oranı: %" + getFaizOrani());
        System.out.println("-----------------------------------------");
    }


    public double toplamGeriOdemeHesapla(double anaPara) {
        // Basit faiz hesaplama formülü: AnaPara * (1 + (Faiz * Vade / 100))
        return anaPara * (1 + (getFaizOrani() * getMaksVade() / 100));
    }
}