package atilimbankasi.musteri;

import atilimbankasi.yatirim.HisseSenedi;


public class AnalizMotoru {


    public void musteriDetaylariniIncele(Musteri m) {
        System.out.println("\n--- [ANALİZ PANELİ: GÜVENLİK VE RİSK TARAMASI] ---");



        if (m instanceof KurumsalMusteri km) {
            System.out.println("[BİLGİ]: Kurumsal Vergi ve Ticaret Sicil denetimi başlatıldı...");

            System.out.println("[DENETİM]: Vergi No (" + km.getVergiNo() + ") üzerinden mali kayıtlar sorgulanıyor.");

            km.sirketAnalizRaporuSun();

        } else if (m instanceof BireyselMusteri bm) {
            System.out.println("[BİLGİ]: Bireysel harcama alışkanlıkları ve Kredi Notu inceleniyor...");
            bm.krediSkoruDetaylandir();

        } else if (m instanceof VipMusteri vm) {
            System.out.println("[BİLGİ]: VIP Portföy Analizi başlatılıyor...");

            System.out.println("[VARLIK DENETİMİ]: Müşteri toplam varlığı: " + vm.getToplamVarlik() + " TL");
            HisseSenedi h = new HisseSenedi("ATILM", 100, 150.0);
            h.fiyatGuncelle(185.75);

            System.out.println("\n[BORSA PERFORMANS ÖZETİ]:");
            System.out.println("> Hisse Alış Maliyeti : " + h.getAlisFiyati() + " TL");
            System.out.println("> Hisse Güncel Değeri : " + h.getGuncelFiyat() + " TL");
            System.out.println("> Portföy Net Değişim: " + (h.getGuncelFiyat() - h.getAlisFiyati()) + " TL");

            vm.ozelPortfoyAnaliziYap();
        }

        System.out.println("--- [ANALİZ TAMAMLANDI] ---");
    }
}