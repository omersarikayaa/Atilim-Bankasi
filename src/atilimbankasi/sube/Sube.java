package atilimbankasi.sube;

import atilimbankasi.calisan.Calisan;
import atilimbankasi.core.LogServisi;
import java.util.ArrayList;
import java.util.List;

public class Sube {
    private String subeKodu;
    private String subeAdi;
    private List<Calisan> calisanlar; // Nesne topluluğu (Composition)

    public Sube(String kod, String ad) {
        this.subeKodu = kod;
        this.subeAdi = ad;
        this.calisanlar = new ArrayList<>();
    }

    public void personelAta(Calisan c) {
        if (c != null) {
            this.calisanlar.add(c);
            LogServisi.logYaz(subeAdi + " şubesine yeni personel atandı: " + c.getAdSoyad());
        }
    }


    public void personelListesiniGoster() {
        System.out.println("\n--- [" + subeAdi + " ŞUBESİ PERSONEL KADROSU] ---");
        if (calisanlar.isEmpty()) {
            System.out.println("> Henüz personel ataması yapılmamış.");
        } else {
            for (Calisan c : calisanlar) {
                System.out.println("> " + c.getSicilNo() + " - " + c.getAdSoyad() + " (" + c.getClass().getSimpleName() + ")");
            }
        }
        System.out.println("-------------------------------------------");
    }

    public int getPersonelSayisi() {
        return calisanlar.size();
    }


    public String getSubeKodu() { return subeKodu; }
    public String getSubeAdi() { return subeAdi; }
    public List<Calisan> getCalisanlar() { return calisanlar; }
}