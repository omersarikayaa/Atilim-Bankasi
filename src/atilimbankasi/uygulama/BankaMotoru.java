package atilimbankasi.uygulama;

import atilimbankasi.calisan.*;
import atilimbankasi.core.DosyaServisi;
import atilimbankasi.core.LogServisi;
import atilimbankasi.core.BankaSozlesmesi;
import atilimbankasi.core.VeriDeposu;
import atilimbankasi.istisna.*;
import atilimbankasi.karar.*;
import atilimbankasi.musteri.*;
import atilimbankasi.rapor.*;
import atilimbankasi.sube.AnaKasa;
import atilimbankasi.sube.ATM;
import atilimbankasi.sube.Sube;
import atilimbankasi.yatirim.HisseSenedi;
import atilimbankasi.yatirim.YatirimPortfoyu;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BankaMotoru {
    private final Scanner sc = new Scanner(System.in).useLocale(java.util.Locale.US);

    public void yetkiPanelineYonlendir(Calisan personel) {
        System.out.println("\n--- " + BankaSozlesmesi.BANKA_ADI + " | " + BankaSozlesmesi.MERKEZ_SUBE + " ---");

        if (personel instanceof BankaSozlesmesi) {
            ((BankaSozlesmesi) personel).mesaiBaslat();
        }
        if (personel instanceof SistemYoneticisi) {
            yoneticiPaneli((SistemYoneticisi) personel);
        } else if (personel instanceof KrediUzmani) {
            krediUzmaniPaneli((KrediUzmani) personel);
        } else if (personel instanceof MusteriTemsilcisi) {
            musteriTemsilcisiPaneli((MusteriTemsilcisi) personel);
        } else if (personel instanceof GiseGorevlisi) {
            giseGorevlisiPaneli((GiseGorevlisi) personel);
        } else if (personel instanceof IK_Uzmani) {
            ikUzmaniPaneli((IK_Uzmani) personel);
        } else if (personel instanceof KartSorumlusu) {
            kartSorumlusuPaneli((KartSorumlusu) personel);
        } else if (personel instanceof Mufettis) {
            mufettisPaneli((Mufettis) personel);
        } else if (personel instanceof OperasyonSorumlusu) {
            operasyonSorumlusuPaneli((OperasyonSorumlusu) personel);
        } else if (personel instanceof SubeMuduru) {
            subeMuduruPaneli((SubeMuduru) personel);
        } else if (personel instanceof YatirimDanismani) {
            yatirimDanismaniPaneli((YatirimDanismani) personel);
        } else {
            personelPaneli(personel);
        }
    }

    private void yoneticiPaneli(SistemYoneticisi yonetici) {
        int secim = -1;
        while (secim != 0) {
            System.out.println("\n--- [YÖNETİCİ KONTROL PANELİ] ---");
            System.out.println("Giriş Yapan: " + yonetici.getAdSoyad());
            System.out.println("1- Tüm Personelleri Listele");
            System.out.println("2- Banka Finansal Analiz Raporu");
            System.out.println("3- Personel Sil (Sicil No ile)");
            System.out.println("4- Sistem Loglarını İncele (Güvenlik Denetimi)");
            System.out.println("5- Personel Unvan Güncelleme (Terfi Sistemi)");
            System.out.println("6- Personel Özel Bilgi Güncelleme (Gişe/Bölge/Limit)");
            System.out.println("7- Maaş Yükü ve Performans Analizi (Canlandırıldı)");
            System.out.println("8- Risk ve Şube Kasa Durum Raporu (Canlandırıldı)");
            System.out.println("0- Güvenli Çıkış");
            System.out.print("İşlem Seçiniz: ");

            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            secim = sc.nextInt();

            try {
                switch (secim) {
                    case 1:
                        VeriYukleyici.personelListesi.forEach(p ->
                                System.out.println("> [" + p.getSicilNo() + "] " + p.getAdSoyad() + " - Ünvan: " + p.getUnvan()));
                        break;
                    case 2:
                        SistemYoneticisi.bankaFinansalAnaliziYap();
                        for (Calisan c : VeriYukleyici.personelListesi) {
                            if (c instanceof OperasyonSorumlusu) {
                                ((OperasyonSorumlusu) c).gunlukIslemHacmiRaporla();
                            } else if (c instanceof SubeMuduru) {
                                ((SubeMuduru) c).subeFinansalDurumRaporla();
                            } else if (c instanceof YatirimDanismani) {
                                ((YatirimDanismani) c).toplamYatirimHacmiHesapla();
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Silinecek Personel Sicil No: ");
                        String sicil = sc.next();
                        yonetici.personelSilmeOnayiVer(sicil);
                        boolean silindi = VeriYukleyici.personelListesi.removeIf(p -> p.getSicilNo().equals(sicil));
                        if (silindi) {
                            personelDosyasiniGuncelle();
                            LogServisi.logYaz("Yönetici " + yonetici.getSicilNo() + " tarafından personel silindi: " + sicil);
                            System.out.println("[BİLGİ]: Personel sistemden temizlendi.");
                        } else {
                            throw new GecersizVeriException("Silinmek istenen sicil bulunamadı.");
                        }
                        break;
                    case 4:
                        if (!yonetici.getUnvan().equalsIgnoreCase("YONETICI") && !yonetici.getUnvan().equalsIgnoreCase("YÖNETİCİ")) {
                            System.out.println("[REDDEDİLDİ]: Bu alan sadece üst düzey yöneticiler içindir. Erişim engellendi.");
                        } else {
                            LogServisi.loglariGoster();
                            List<String> tumLoglar = DosyaServisi.veriyiOku("sistem_loglari.txt");
                            yonetici.sistemLoglariniDenetle(tumLoglar);
                            System.out.println("[SİSTEM]: Güvenlik logları başarıyla denetlendi.");
                        }
                        break;
                    case 5:
                        System.out.print("Unvanı güncellenecek Personel Sicil No: ");
                        String hedefSicil = sc.next();
                        for (Calisan c : VeriYukleyici.personelListesi) {
                            if (c.getSicilNo().equals(hedefSicil)) {
                                System.out.print("Yeni Unvan: ");
                                String yeniUnvan = sc.next();
                                c.setUnvan(yeniUnvan);
                                System.out.println("[BİLGİ]: Personelin yeni unvanı '" + c.getUnvan() + "' olarak kaydedildi.");
                                personelDosyasiniGuncelle();
                            }
                        }
                        break;
                    case 6:
                        System.out.print("Bilgisi değişecek personelin Sicil No: ");
                        String gSicil = sc.next();
                        for (Calisan c : VeriYukleyici.personelListesi) {
                            if (c.getSicilNo().equals(gSicil)) {
                                if (c instanceof GiseGorevlisi gg) {
                                    System.out.println("Gişe No: " + gg.getAktifGiseNo());

                                    System.out.println("Mevcut Kasa Yetkisi: " + gg.isKasaYetkisiVarMi());
                                    System.out.print("Yeni Durum (true:Açık / false:Kapalı): ");
                                    gg.setKasaYetkisiVarMi(sc.nextBoolean());

                                    System.out.println("Mevcut Gişe No: " + gg.getAktifGiseNo());
                                    System.out.print("Yeni Gişe Numarasını Giriniz: ");
                                    int yeniGise = sc.nextInt();
                                    gg.setAktifGiseNo(yeniGise);

                                    System.out.println("[BİLGİ]: Yetki ve Gişe No güncellendi.");

                                } else if (c instanceof Mufettis) {
                                    System.out.println("Mevcut Bölge: " + ((Mufettis) c).getDenetimBolgesi());
                                    System.out.print("Yeni Bölge: ");
                                    ((Mufettis) c).setDenetimBolgesi(sc.next());
                                } else if (c instanceof MusteriTemsilcisi) {
                                    System.out.println("Mevcut Portföy Limiti: " + ((MusteriTemsilcisi) c).getPortfoyLimit());
                                    System.out.print("Yeni Portföy Limiti: ");
                                    ((MusteriTemsilcisi) c).setPortfoyLimit(sc.nextInt());
                                } else if (c instanceof SubeMuduru) {
                                    SubeMuduru sm_obj = (SubeMuduru) c;
                                    System.out.println("Mevcut Onay Limiti: " + sm_obj.getOnayLimiti());
                                    System.out.print("Yeni Onay Limiti: ");
                                    sm_obj.setOnayLimiti(sc.nextDouble());
                                }
                                personelDosyasiniGuncelle();
                                System.out.println("[BASARILI]: Veriler güncellendi.");
                            }
                        }
                        break;
                    case 7:

                        System.out.println("\n[ANALİZ]: Personel bütçe ve performans denetimi başlatılıyor...");


                        List<Double> maasListesi = VeriYukleyici.personelListesi.stream()
                                .map(Calisan::getMaas)
                                .collect(Collectors.toList());
                        MaasAnalizRaporu mRapor = new MaasAnalizRaporu();
                        mRapor.toplamMaasYukunuHesapla(maasListesi);
                        yonetici.toplamMaasYukunuHesapla(maasListesi);
                        System.out.println("\n[DETAY]: Bireysel Performans Skorları (Baz: 30 İşlem):");
                        double genelBankaSkoru = 0;

                        for (Calisan p : VeriYukleyici.personelListesi) {
                            genelBankaSkoru += yonetici.performansHesapla(p, 30);
                        }
                        double ortalamaPerformans = genelBankaSkoru / VeriYukleyici.personelListesi.size();
                        System.out.println("\n[ÖZET]: Banka Genel Performans Ortalaması: " + String.format("%.2f", ortalamaPerformans));
                        System.out.println("[BİLGİ]: Maaş yükü ve performans verileri başarıyla işlendi.");
                        break;
                    case 8:

                        System.out.println("\n[SİSTEM]: Merkez Kasa, Şube Likidite ve ATM Denetimi Başlatıldı...");
                        AnaKasa merkezKasa = new AnaKasa(2500000.0, "30-12-2025");
                        merkezKasa.setSonSayimTarihi("31-12-2025");

                        double mevcutNakit = merkezKasa.getToplamNakit();
                        String sonTarih = merkezKasa.getSonSayimTarihi();
                        System.out.println("[VERİ]: Ana Kasa bakiyesi " + mevcutNakit + " TL olarak doğrulandı (Sayım: " + sonTarih + ").");
                        merkezKasa.kasaDurumunuGoster();


                        SubeDurumRaporu sRapor = new SubeDurumRaporu(BankaSozlesmesi.MERKEZ_SUBE, mevcutNakit);
                        sRapor.setSubeAdi("Atılım Bankası Ankara Ana Şubesi");
                        sRapor.setKasaMevcudu(85000.0); // Kritik limit altına çekilerek analiz tetiklendi
                        sRapor.raporuYazdir(merkezKasa);


                        ATM subeATM = new ATM("ATM-001", "Merkez Şube Girişi", 45000.0);
                        System.out.println("> ATM ID: " + subeATM.getAtmNo()); // get canlandı
                        System.out.println("> Konum : " + subeATM.getKonum()); // get canlandı
                        subeATM.durumGoster(); // metot canlandı


                        int k_risk = VeriDeposu.riskGrubunaGoreSay("KRITIK RISK");
                        int y_risk = VeriDeposu.riskGrubunaGoreSay("YUKSEK RISK");
                        int o_risk = VeriDeposu.riskGrubunaGoreSay("ORTA RISK");
                        int d_risk = VeriDeposu.riskGrubunaGoreSay("DUSUK RISK");
                        yonetici.genelBankaDurumunuRaporla(k_risk, y_risk, o_risk, d_risk, 750000.0);
                        break;
                    case 9:
                        System.out.println("\n[SİSTEM]: Şube Kadro Yönetim Modülü Başlatıldı...");

                        Sube ankaraSube = new Sube("SUB001", "Ankara Merkez Şubesi");

                        System.out.println("> İşlem Yapılan Şube: " + ankaraSube.getSubeAdi() + " [" + ankaraSube.getSubeKodu() + "]");

                        if (!VeriYukleyici.personelListesi.isEmpty()) {
                            ankaraSube.personelAta(VeriYukleyici.personelListesi.get(0));
                            if (VeriYukleyici.personelListesi.size() > 1) {
                                ankaraSube.personelAta(VeriYukleyici.personelListesi.get(1));
                            }
                        }

                        ankaraSube.personelListesiniGoster();
                        System.out.println("> Şubedeki Güncel Memur Sayısı: " + ankaraSube.getPersonelSayisi());
                        int listeBoyutu = ankaraSube.getCalisanlar().size();

                        System.out.println("[BİLGİ]: Şube kadro verileri doğrulandı.");
                        break;
                    case 0:
                        if (yonetici instanceof BankaSozlesmesi) ((BankaSozlesmesi) yonetici).mesaiBitir();
                        System.out.println("Yönetici oturumu kapatıldı.");
                        break;
                }
            } catch (GecersizVeriException e) {
                System.err.println(e.getMessage());
                e.kuralHatirlat("Lütfen sistemde kayıtlı geçerli bir sicil numarası giriniz (Örn: PER001)");
            } catch (BankaException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void krediUzmaniPaneli(KrediUzmani uzman) {
        int secim = -1;
        while (secim != 0) {
            try {
                System.out.println("\n--- [KREDİ UZMANI PANELİ] ---");
                System.out.println("1- Kredi Analizi ve Onay");
                System.out.println("0- Çıkış");
                System.out.print("Seçim: ");

                if (!sc.hasNextInt()) {
                    sc.next();
                    continue;
                }
                secim = sc.nextInt();
                sc.nextLine();

                if (secim == 1) {
                    System.out.print("Müşteri TC No: ");
                    String mTc = sc.nextLine().trim();

                    Musteri m = VeriDeposu.tcIleMusteriBul(mTc);

                    if (m == null) throw new GecersizVeriException("Müşteri bulunamadı.");


                    System.out.println("\n--- Kredi Türü Seçiniz ---");
                    System.out.println("1- İhtiyaç Kredisi\n2- Eğitim Kredisi\n3- Konut Kredisi\n4- Taşıt Kredisi");
                    System.out.print("Seçiminiz: ");

                    int krediSecim = Integer.parseInt(sc.nextLine().trim());

                    KrediTuru secilenKredi;
                    switch (krediSecim) {
                        case 1 -> secilenKredi = new IhtiyacKredisi();
                        case 2 -> secilenKredi = new EgitimKredisi();
                        case 3 -> secilenKredi = new KonutKredisi();
                        case 4 -> secilenKredi = new TasitKredisi();
                        default -> throw new GecersizVeriException("Geçersiz kredi türü.");
                    }


                    AnalizMotoru motor = new AnalizMotoru();
                    motor.musteriDetaylariniIncele(m);


                    if (uzman instanceof BankaSozlesmesi bs && !bs.islemOnayiAl("KREDİ_ANALİZ")) {
                        System.out.println("[İPTAL]: Onay verilmedi.");
                        continue;
                    }

                    System.out.print("\nİstenen Tutar: ");
                    double tutar = Double.parseDouble(sc.nextLine().trim());

                    double toplamBorc = secilenKredi.toplamGeriOdemeHesapla(tutar);
                    System.out.println("\n[FİNANSAL BİLGİ]: " + tutar + " TL için toplam geri ödeme: " + toplamBorc + " TL");
                    secilenKredi.krediSartiGoster();

                    if (tutar > 500000) throw new LimitAsimException("Üst limit aşıldı.", tutar);


                    uzman.krediRiskAnaliziYap(m.getAdSoyad(), m.getKrediNotu());
                    if (OnayMotoru.krediOnaylanabilirMi(m, secilenKredi, tutar)) {
                        m.setAktifKredisi(secilenKredi);
                        m.bakiyeGuncelle(tutar);
                        m.setKrediBorcu(m.getKrediBorcu() + toplamBorc);
                        VeriDeposu.musteriDosyasiniGuncelle();
                        System.out.println("[SİSTEM]: " + secilenKredi.getClass().getSimpleName() + " onaylandı.");
                    }

                } else if (secim == 0 && uzman instanceof BankaSozlesmesi bs) {
                    bs.mesaiBitir();
                }
            } catch (Exception e) {
                System.err.println("Hata: " + e.getMessage());
            }
        }
    }

    private void mufettisPaneli(Mufettis mufettis) {
        int secim = -1;
        while (secim != 0) {
            try {
                System.out.println("\n--- [MÜFETTİŞ PANELİ] ---");
                System.out.println("1- Şüpheli İşlem Kontrolü ve Derin Analiz");
                System.out.println("2- Personel İşlem Denetimi (Sicil Bazlı)");
                System.out.println("0- Güvenli Çıkış");
                System.out.print("Seçim: ");

                if (!sc.hasNextInt()) {
                    sc.next();
                    continue;
                }
                secim = sc.nextInt();

                switch (secim) {
                    case 1:
                        System.out.print("Denetlenecek Müşteri TC: ");
                        Musteri m = VeriDeposu.tcIleMusteriBul(sc.next());

                        if (m != null) {
                            AnalizMotoru motor = new AnalizMotoru();
                            motor.musteriDetaylariniIncele(m);

                            if (m instanceof KurumsalMusteri) {
                                KurumsalMusteri kurumsal = (KurumsalMusteri) m;
                                System.out.println("[DENETİM]: " + kurumsal.getSirketUnvani() + " inceleniyor...");
                                kurumsal.ticariYatirimAnalizi();
                            }

                            System.out.print("\nİncelenecek İşlem Tutarı: ");
                            double tutar = sc.nextDouble();
                            mufettis.supheliIslemKontrolu(m, tutar);
                        } else {
                            throw new GecersizVeriException("Denetlenecek müşteri bulunamadı.");
                        }
                        break;
                    case 2:
                        System.out.print("Denetlenecek Personel Sicil No: ");
                        mufettis.supheliIslemDenetle(sc.next());
                        break;
                    case 0:
                        if (mufettis instanceof BankaSozlesmesi) ((BankaSozlesmesi) mufettis).mesaiBitir();
                        break;
                }
            } catch (GecersizVeriException e) {
                System.err.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("[!] Bir hata oluştu: " + e.getMessage());
                if (sc.hasNext()) sc.next();
            }
        }
    }

    private void musteriTemsilcisiPaneli(MusteriTemsilcisi temsilci) {
        int secim = -1;
        while (secim != 0) {
            try {
                System.out.println("\n--- [MÜŞTERİ TEMSİLCİSİ PANELİ] ---");
                System.out.println("1- Yeni Müşteri Kaydet\n2- Finansal Bilgi Güncelle (Gelir/Not)\n3- Müşteri Ad Soyad Güncelle\n4- Bireysel Müşteri Meslek Sorgula/Güncelle\n5- Kurumsal Şirket Bilgisi Güncelle\n0- Çıkış");
                if (!sc.hasNextInt()) {
                    sc.next();
                    continue;
                }
                secim = sc.nextInt();
                switch (secim) {
                    case 1:
                        System.out.println("--- Yeni Müşteri Kaydı ---");
                        sc.nextLine();

                        System.out.print("TC: ");
                        String tc = sc.nextLine();

                        System.out.print("Ad Soyad: ");
                        String ad = sc.nextLine();

                        System.out.print("Gelir: ");
                        double gel = Double.parseDouble(sc.nextLine());
                        System.out.print("Not: ");
                        int not = Integer.parseInt(sc.nextLine());

                        System.out.print("Meslek: ");
                        String mes = sc.nextLine();

                        boolean sonuc = temsilci.portfoyeMusteriEkle(tc, ad, gel, not, mes);

                        if (sonuc) {
                            System.out.println("[MOTOR]: İşlem banka çekirdeği tarafından onaylandı ve portföye işlendi.");
                        } else {
                            System.out.println("[MOTOR]: İşlem reddedildi! Portföy limitiniz dolu, lütfen yöneticiyle görüşün.");
                        }
                        break;
                    case 2:
                        System.out.print("Güncellenecek Müşteri TC: ");
                        Musteri m = VeriDeposu.tcIleMusteriBul(sc.next());
                        if (m != null) {
                            System.out.print("Yeni Aylık Gelir: ");
                            m.setAylikGelir(sc.nextDouble());
                            System.out.print("Yeni Kredi Notu (0-100): ");
                            m.setKrediNotu(sc.nextInt());
                            System.out.println("[BAŞARILI]: Müşteri finansal verileri güncellendi.");
                            VeriDeposu.musteriDosyasiniGuncelle();
                        } else throw new GecersizVeriException("Müşteri bulunamadı.");
                        break;
                    case 3:
                        System.out.print("Müşteri TC: ");
                        Musteri musteri = VeriDeposu.tcIleMusteriBul(sc.next());
                        if (musteri != null) {
                            System.out.print("Yeni Ad Soyad: ");
                            sc.nextLine();
                            musteri.setAdSoyad(sc.nextLine());
                            VeriDeposu.musteriDosyasiniGuncelle();
                        } else throw new GecersizVeriException("Müşteri bulunamadı.");
                        break;
                    case 4:
                        Musteri musteri_b = VeriDeposu.tcIleMusteriBul(sc.next());
                        if (musteri_b instanceof BireyselMusteri bireysel) {
                            System.out.println("Müşterinin Mevcut Mesleği: " + bireysel.getMeslek());
                            System.out.print("Yeni Meslek Giriniz: ");
                            bireysel.setMeslek(sc.next());
                            System.out.println("[BAŞARILI]: Müşteri mesleği güncellendi.");
                            VeriDeposu.musteriDosyasiniGuncelle();
                        }
                        break;
                    case 5:
                        Musteri km = VeriDeposu.tcIleMusteriBul(sc.next());
                        if (km instanceof KurumsalMusteri kurumsal) {
                            System.out.println("Mevcut Şirket: " + kurumsal.getSirketUnvani());
                            System.out.print("Yeni Şirket Ünvanı: ");
                            kurumsal.setSirketUnvani(sc.next());
                            System.out.print("Yeni Vergi No: ");
                            kurumsal.setVergiNo(sc.next());
                            VeriDeposu.musteriDosyasiniGuncelle();
                        }
                        break;

                    case 6: // Veya hangi case'e eklediysen
                        System.out.print("Müşteri TC: ");
                        String tcSorgu = sc.next();
                        System.out.print("Güncellenecek Alan (gelir/adres/tel): ");
                        String alan = sc.next();
                        System.out.print("Yeni Değer: ");
                        String deger = sc.next();
                        temsilci.musteriBilgiGuncelle(tcSorgu, alan, deger);

                        System.out.println("[BİLGİ]: Bilgiler güncellendi ve analiz edildi.");
                        break;

                    case 0:
                        if (temsilci instanceof BankaSozlesmesi) ((BankaSozlesmesi) temsilci).mesaiBitir();
                        break;
                }
            } catch (GecersizVeriException e) {
                System.err.println(e.getMessage());
            } catch (BankaException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void giseGorevlisiPaneli(GiseGorevlisi gorevli) {
        int secim = -1;
        while (secim != 0) {
            try {
                System.out.println("\n--- [GİŞE İŞLEMLERİ PANELİ] ---");
                System.out.println("Giriş: " + gorevli.getAdSoyad() + " | Gişe No: " + gorevli.getAktifGiseNo());
                System.out.println("1- Nakit İşlemi | 2- Kartlı Harcama Simülasyonu | 3- ATM Nakit Yönetimi (Canlandırıldı) | 0- Çıkış");
                if (!sc.hasNextInt()) {
                    sc.next();
                    continue;
                }
                secim = sc.nextInt();
                if (secim == 1) {
                    System.out.print("Müşteri Ad, Miktar: ");
                    String ad = sc.next();
                    double mik = sc.nextDouble();
                    if (mik > 100000) throw new LimitAsimException("İşlem limiti aşıldı.", mik);
                    System.out.print("1-Yatır, 2-Çek: ");
                    gorevli.bakiyeGuncelle(ad, mik, sc.nextInt() == 1);
                } else if (secim == 2) {
                    System.out.print("Müşteri TC: ");
                    Musteri m = VeriDeposu.tcIleMusteriBul(sc.next());
                    if (m != null && m.getSahipOlduguKart() != null) {
                        System.out.print("Harcama Tutarı: ");
                        double harcama = sc.nextDouble();
                        if (m.getSahipOlduguKart().limitKontrolEt(harcama)) {
                            m.getSahipOlduguKart().puanHesapla(harcama);
                        }
                    }
                } else if (secim == 3) {
                    // --- ATM SINIFI VE METODLARI BURADA CANLANIYOR ---
                    System.out.println("\n[SİSTEM]: ATM Teknik Yönetim Modülü...");
                    ATM teknikATM = new ATM("ATM-TECH-01", "Şube Önü", 150000.0);

                    System.out.print("ATM'den çekilecek test tutarı: ");
                    double cekilecek = sc.nextDouble();
                    if (teknikATM.paraCek(cekilecek)) { // paraCek canlandı
                        System.out.println("[BİLGİ]: Kalan ATM Bakiyesi: " + teknikATM.getNakitStok() + " TL"); // getNakitStok canlandı
                    }

                    System.out.print("ATM'ye eklenecek nakit miktarı: ");
                    double eklenecek = sc.nextDouble();
                    teknikATM.nakitYukle(eklenecek); // nakitYukle canlandı

                    teknikATM.durumGoster(); // durumGoster canlandı
                } else if (secim == 0) {
                    if (gorevli instanceof BankaSozlesmesi) ((BankaSozlesmesi) gorevli).mesaiBitir();
                }
            } catch (LimitAsimException e) {
                System.err.println(e.getMessage());
                System.out.println("[UYARI]: Aşılan Tutar: " + e.getAsilanMiktar() + " TL. İşlem reddedildi.");
            } catch (BankaException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void ikUzmaniPaneli(IK_Uzmani uzman) {
        int secim = -1;
        while (secim != 0) {
            System.out.println("\n--- [İK PANELİ] ---");
            System.out.println("1- Ünvan Güncelle | 2- Performans Notu Gir | 0- Çıkış");
            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            secim = sc.nextInt();
            if (secim == 1) uzman.personelKaydiGuncelle(sc.next(), sc.next());
            else if (secim == 2) uzman.performansNotuGir(sc.next(), sc.nextInt());
            else if (secim == 0 && uzman instanceof BankaSozlesmesi) ((BankaSozlesmesi) uzman).mesaiBitir();
        }
    }

    private void kartSorumlusuPaneli(KartSorumlusu sorumlu) {
        Scanner sc = new Scanner(System.in);
        int secim = -1;

        while (secim != 0) {
            try {
                System.out.println("\n--- [KART SORUMLUSU PANELİ] ---");
                System.out.println("1- Güvenlik Denetimi");
                System.out.println("2- Günlük Limit Güncelle");
                System.out.println("3- Yeni Kart Tanımla (Analiz Dahil)");
                System.out.println("4- Müşteri Kart Segmenti Güncelle");
                System.out.println("5- Müşteri Gelir Bilgisi Güncelle (Limit Analizi)");
                System.out.println("0- Çıkış");
                System.out.print("Seçim: ");

                String giris = sc.nextLine();
                try {
                    secim = Integer.parseInt(giris.trim());
                } catch (NumberFormatException e) {
                    System.out.println("[HATA]: Lütfen sadece sayı giriniz.");
                    continue;
                }

                if (secim == 1) {
                    sorumlu.kartBasimSifrelemeKontrolu();

                } else if (secim == 2) {
                    System.out.print("Müşteri TC: ");
                    String tc = sc.nextLine();

                    Musteri m = VeriDeposu.tcIleMusteriBul(tc);
                    if (m != null && m.getSahipOlduguKart() != null) {
                        System.out.println("Mevcut Limit: " + m.getSahipOlduguKart().getGunlukLimit());
                        System.out.print("Yeni Limit: ");
                        // Sayı alırken de güvenli yöntem
                        double yeniLimit = Double.parseDouble(sc.nextLine());

                        m.getSahipOlduguKart().setGunlukLimit(yeniLimit);
                        VeriDeposu.kartLimitiniGuncelle(m);
                        System.out.println("[BAŞARILI]: Limit güncellendi ve kaydedildi.");
                    } else {
                        System.out.println("[HATA]: Müşteri veya kartı bulunamadı.");
                    }

                } else if (secim == 3) {
                    System.out.print("Müşteri TC: ");
                    Musteri m = VeriDeposu.tcIleMusteriBul(sc.nextLine());

                    if (m != null) {
                        KartTuru plat = new PlatinumKart();


                        if (plat.kartVerilebilirMi(m.getAylikGelir())) {
                            m.setSahipOlduguKart(plat);
                            VeriDeposu.yeniKartKaydet(m, plat);
                            System.out.println("[BAŞARILI]: Yeni Platinum Kart tanımlandı.");
                        } else {
                            System.out.println("[İPTAL]: Gelir şartı sağlanamadı.");
                        }
                    } else {
                        System.out.println("[HATA]: Müşteri bulunamadı.");
                    }

                } else if (secim == 4) {
                    System.out.print("Müşteri TC: ");
                    Musteri m = VeriDeposu.tcIleMusteriBul(sc.nextLine());
                    if (m != null) {
                        System.out.print("Yeni Segment (Gold/Platinum): ");
                        String yeniSeg = sc.nextLine();
                        sorumlu.musteriKartSegmentiGuncelle(m.getAdSoyad(), yeniSeg);
                    } else {
                        System.out.println("[HATA]: Müşteri bulunamadı.");
                    }

                } else if (secim == 5) {
                    // EKSİK OLAN KISIM EKLENDİ
                    System.out.print("Müşteri TC: ");
                    Musteri m = VeriDeposu.tcIleMusteriBul(sc.nextLine());
                    if (m != null) {
                        System.out.println("Mevcut Gelir: " + m.getAylikGelir());
                        System.out.print("Yeni Gelir Tutarı: ");
                        double yeniGelir = Double.parseDouble(sc.nextLine());
                        m.setAylikGelir(yeniGelir);

                        VeriDeposu.musteriDosyasiniGuncelle();

                        System.out.println("[GÜNCELLEME]: Müşteri geliri güncellendi.");
                        System.out.println("[ANALİZ]: Yeni gelire göre kart limitleri tekrar değerlendirilebilir.");
                    } else {
                        System.out.println("[HATA]: Müşteri bulunamadı.");
                    }

                } else if (secim == 0) {
                    System.out.println("Kart Sorumlusu panelinden çıkılıyor...");
                } else {
                    System.out.println("Geçersiz seçim, tekrar deneyin.");
                }

            } catch (Exception e) {
                System.out.println("Bir hata oluştu: " + e.getMessage());
            }
        }
    }

    private void operasyonSorumlusuPaneli(OperasyonSorumlusu sorumlu) {
        int secim = -1;
        while (secim != 0) {
            System.out.println("\n--- [OPERASYON PANELİ] ---");
            System.out.println("1- İşlem Hacmi Raporla | 2- İşlem Limiti Güncelle | 0- Çıkış");
            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            secim = sc.nextInt();
            if (secim == 1) sorumlu.gunlukIslemHacmiRaporla();
            else if (secim == 2) sorumlu.islemLimitiGuncelle(sc.next(), sc.nextDouble());
            else if (secim == 0 && sorumlu instanceof BankaSozlesmesi) ((BankaSozlesmesi) sorumlu).mesaiBitir();
        }
    }

    private void subeMuduruPaneli(SubeMuduru mudur) {
        int secim = -1;
        while (secim != 0) {
            System.out.println("\n--- [ŞUBE MÜDÜRÜ PANELİ] ---");
            System.out.println("1- Şube Finansal Durum Raporla | 0- Çıkış");
            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            secim = sc.nextInt();
            if (secim == 1) mudur.subeFinansalDurumRaporla();
            else if (secim == 0 && mudur instanceof BankaSozlesmesi) ((BankaSozlesmesi) mudur).mesaiBitir();
        }
    }

    private void yatirimDanismaniPaneli(YatirimDanismani danisman) {
        int secim = -1;
        while (secim != 0) {
            try {
                System.out.println("\n--- [YATIRIM DANIŞMANLIĞI PANELİ] ---");
                System.out.println("1- Toplam Yatırım Hacmi Hesapla\n2- VIP Varlık Sorgula/Güncelle (Yeni)\n0- Çıkış");
                System.out.print("Seçim: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    continue;
                }
                secim = sc.nextInt();

                switch (secim) {
                    case 1:
                        danisman.toplamYatirimHacmiHesapla();
                        break;
                    case 2:
                        System.out.print("Müşteri TC: ");
                        Musteri m = VeriDeposu.tcIleMusteriBul(sc.next());
                        if (m instanceof VipMusteri vip) {
                            System.out.println("[VIP BİLGİ]: Portföy Analizi Başlatılıyor...");

                            YatirimPortfoyu portfoy = new YatirimPortfoyu("PORT-VIP-01", vip);


                            portfoy.setNakitBakiye(15000.0);
                            System.out.println("> Portföy No: " + portfoy.getPortfoyNo());
                            System.out.println("> Nakit Rezerv: " + portfoy.getNakitBakiye() + " TL");


                            HisseSenedi thyao = new HisseSenedi("THYAO", 100, 280.0);
                            portfoy.hisseEkle(thyao);


                            System.out.println("> Portföy Sahibi: " + portfoy.getSahip().getAdSoyad());
                            System.out.println("> Aktif Hisse Sayısı: " + portfoy.getHisseler().size());


                            thyao.fiyatGuncelle(310.45);
                            thyao.hisseDetayGoster();
                            portfoy.portfoyOzetiniGoster();

                            System.out.println("\n[SİSTEM]: Toplam Portföy Değeri: " + String.format("%.2f", portfoy.getToplamPortfoyDegeri()) + " TL");


                            vip.setToplamVarlik(portfoy.getToplamPortfoyDegeri());
                            VeriDeposu.musteriDosyasiniGuncelle();
                            System.out.println("[BAŞARILI]: VIP verileri yatırım portföyü ile senkronize edildi.");
                        } else {
                            System.out.println("[HATA]: Bu ekran sadece VIP müşteriler içindir.");
                        }
                        break;
                    case 3:
                        System.out.print("Müşteri Adı: ");
                        sc.nextLine();
                        String mAd = sc.nextLine();
                        System.out.print("Yeni Profil (Muhafazakar/Dinamik/Agresif): ");
                        String profil = sc.next();


                        danisman.musteriVarlikProfiliGuncelle(mAd, profil);
                        break;
                    case 0:
                        if (danisman instanceof BankaSozlesmesi) ((BankaSozlesmesi) danisman).mesaiBitir();
                        break;
                }
            } catch (Exception e) {
                System.out.println("Yatırım işlemi hatası: " + e.getMessage());
                if (sc.hasNext()) sc.next();
            }
        }
    }

    private void personelPaneli(Calisan personel) {
        System.out.println("\n[SİSTEM]: " + personel.getAdSoyad() + " için standart yetkiler tanımlandı.");
    }

    private void personelDosyasiniGuncelle() {
        List<String> yeniVeriler = new ArrayList<>();


        for (Calisan c : VeriYukleyici.personelListesi) {
            yeniVeriler.add(c.toFileFormat());
        }
        DosyaServisi.tumListeyiYaz("calisanlar.txt", yeniVeriler);
        System.out.println("[SİSTEM]: Veritabanı güncellendi. Güncel personel sayısı: " + yeniVeriler.size());
    }
}