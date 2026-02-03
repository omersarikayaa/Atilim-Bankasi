package atilimbankasi.uygulama;

import atilimbankasi.calisan.*;
import atilimbankasi.musteri.*;
import atilimbankasi.core.DosyaServisi;
import atilimbankasi.core.LogServisi;
import atilimbankasi.istisna.DosyaHatasiException;
import java.util.ArrayList;
import java.util.List;


public class VeriYukleyici {

    public static List<Calisan> personelListesi = new ArrayList<>();
    public static List<Musteri> musteriListesi = new ArrayList<>();

    public void sistemVerileriniYukle() {
        try {
            personelYukle();
            musteriYukle();
            LogServisi.logYaz("Tüm sistem verileri başarıyla belleğe yüklendi.");
        } catch (DosyaHatasiException e) {
            System.err.println(e.getMessage());
            e.hatayiRaporla();
        }
    }
    private void personelYukle() throws DosyaHatasiException {
        personelListesi.clear();
        List<String> satirlar = DosyaServisi.veriyiOku("calisanlar.txt");

        if (satirlar.isEmpty()) {
            throw new DosyaHatasiException("Personel veritabanı dosyası boş veya bulunamadı!");
        }

        for (String satir : satirlar) {
            try {
                String[] v = satir.split("\\|");
                if (v.length < 6) continue;

                String tc = v[0], ad = v[1], sicil = v[2], sifre = v[4], rol = v[5];
                double maas = Double.parseDouble(v[3]);

                switch (rol) {
                    case "YONETICI":
                        // (tc, ad, sicil, maas, sifre)
                        personelListesi.add(new SistemYoneticisi(tc, ad, sicil, maas, sifre));
                        break;
                    case "KREDI_UZMANI":
                        // (tc, ad, sicil, maas, sifre)
                        personelListesi.add(new KrediUzmani(tc, ad, sicil, maas, sifre));
                        break;
                    case "KART_SORUMLUSU":
                        // (tc, ad, sicil, maas, sifre)
                        personelListesi.add(new KartSorumlusu(tc, ad, sicil, maas, sifre));
                        break;
                    case "MUSTERI_TEMSILCISI":
                        // DİKKAT: Şifre 3. sırada! Ek parametre: int limit (v[6])
                        int mtLimit = (v.length > 6) ? Integer.parseInt(v[6].trim()) : 0;
                        personelListesi.add(new MusteriTemsilcisi(tc, ad, sifre, sicil, maas, mtLimit));
                        break;
                    case "MUFETTIS":
                        // Ek parametre: String bolge (v[6])
                        String bolge = (v.length > 6) ? v[6].trim() : "Genel";
                        personelListesi.add(new Mufettis(tc, ad, sicil, maas, sifre, bolge));
                        break;
                    case "GISE_GOREVLISI":
                        // Ek parametre: int giseNo (v[6])
                        int giseNo = (v.length > 6) ? Integer.parseInt(v[6].trim()) : 0;
                        personelListesi.add(new GiseGorevlisi(tc, ad, sicil, maas, sifre, giseNo));
                        break;
                    case "SUBE_MUDURU":
                        // Ek parametre: double limit (v[6])
                        double mudurLimit = (v.length > 6) ? Double.parseDouble(v[6].trim()) : 0.0;
                        personelListesi.add(new SubeMuduru(tc, ad, sicil, maas, sifre, mudurLimit));
                        break;
                    case "IK_UZMANI":
                        // (tc, ad, sicil, maas, sifre)
                        personelListesi.add(new IK_Uzmani(tc, ad, sicil, maas, sifre));
                        break;
                    case "YATIRIM_DANISMANI":
                        personelListesi.add(new YatirimDanismani(tc, ad, sicil, maas, sifre));
                        break;
                    case "OPERASYON_SORUMLUSU":
                    default:
                        // (tc, ad, sicil, maas, sifre)
                        personelListesi.add(new OperasyonSorumlusu(tc, ad, sicil, maas, sifre));
                        break;
                }
            } catch (Exception e) {
                System.err.println("Personel satırı okunamadı: " + satir + " | Hata: " + e.getMessage());
            }
        }
    }

    private void musteriYukle() throws DosyaHatasiException {
        musteriListesi.clear();
        List<String> satirlar = DosyaServisi.veriyiOku("musteriler.txt");

        if (satirlar.isEmpty()) {

            throw new DosyaHatasiException("Müşteri veritabanı dosyası bulunamadı! Yol: " + "src/atilimbankasi/veritabani/musteriler.txt");
        }

        for (String satir : satirlar) {
            try {
                String temizSatir = satir.replace("\uFEFF", "").trim();
                if (temizSatir.isEmpty()) continue;

                String[] v = temizSatir.split("\\|");

                if (v.length < 5) continue;

                String tc = v[0].trim();
                String ad = v[1].trim();
                double gelir = Double.parseDouble(v[2].trim());
                int not = Integer.parseInt(v[3].trim());
                double bakiye = Double.parseDouble(v[4].trim());


                String tur = (v.length > 5) ? v[5].trim().toUpperCase() : "BIREYSEL";
                String ekBilgi = (v.length > 6) ? v[6].trim() : "Yok";
                double krediToplam = (v.length > 7) ? Double.parseDouble(v[7].trim()) : 0.0;

                Musteri m;
                if (tur.equals("KURUMSAL")) {
                    m = new KurumsalMusteri(tc, ad, gelir, not, ekBilgi, ad, krediToplam);
                } else if (tur.equals("VIP")) {
                    double vipDeger = 0.0;
                    try { vipDeger = Double.parseDouble(ekBilgi); } catch(Exception e) {}
                    m = new VipMusteri(tc, ad, gelir, not, vipDeger, krediToplam);
                } else if (tur.equals("EMEKLI")) {
                    int yil = 0;
                    try { yil = Integer.parseInt(ekBilgi); } catch(Exception e) {}
                    m = new EmekliMusteri(tc, ad, gelir, not, yil, krediToplam);
                } else {
                    m = new BireyselMusteri(tc, ad, gelir, not, ekBilgi, krediToplam);
                }

                m.setKrediBorcu(krediToplam);
                m.setBakiye(bakiye);
                musteriListesi.add(m);

            } catch (Exception e) {
                System.err.println("Müşteri satırı okunamadı: " + satir);
            }
        }
        System.out.println("[VERİ SİSTEMİ]: " + musteriListesi.size() + " müşteri başarıyla yüklendi.");
    }
}