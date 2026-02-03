package atilimbankasi.karar;

public class TasitKredisi extends KrediTuru {

    public TasitKredisi() {
        // Kredi Adı, Aylık Faiz Oranı (%), Maksimum Vade (Ay)
        super("Taşıt Kredisi", 2.99, 48);
    }

    @Override
    public void krediSartiGoster() {
        System.out.println("\n--- [TAŞIT KREDİSİ BAŞVURU ŞARTLARI] ---");
        System.out.println("> Aracın kasko değeri üzerinden kredi limiti belirlenir.");
        System.out.println("> 0 km araçlarda fatura, 2. el araçlarda noter sözleşmesi.");
        System.out.println("> Araç üzerine banka lehine rehin (rehin tesisi).");
        System.out.println("> Maksimum vade sınırı: 48 Ay.");
        System.out.println("> Aylık Faiz Oranı: %" + getFaizOrani());
        System.out.println("-----------------------------------------");
    }


    public double maxTasitKredisiHesapla(double kaskoDegeri, int aracYasi) {
        // Banka kuralı: 0-5 yaş arası %70, 5-10 yaş arası %50 kredi
        if (aracYasi <= 5) {
            return kaskoDegeri * 0.70;
        } else if (aracYasi <= 10) {
            return kaskoDegeri * 0.50;
        }
        return 0.0; // 10 yaşından büyük araçlara kredi verilmez
    }


    public void ekBilgiGoster() {
        System.out.println("[BİLGİ]: Kredi süresince 'Genişletilmiş Banka Kaskosu' zorunludur.");
    }
    @Override public double getFaizOrani() { return 2.15; }
    @Override public int getMaksVade() { return 48; }
}