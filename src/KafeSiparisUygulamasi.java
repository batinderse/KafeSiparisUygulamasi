import java.util.Scanner;

public class KafeSiparisUygulamasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String musteriTipi = "Bireysel";
        String kuponKodu = "";
        double kuponIndirimYuzde = 0;
        double kuponIndirimTL = 0;

        String rapor = "";
        double araToplam = 0;
        int satirSayisi = 0;

        int secim = 0;

        System.out.println("Menu\n");

        while (secim != 5) {
            System.out.println("1- Yeni siparis ekle");
            System.out.println("2- Kupon uygula");
            System.out.println("3- Müsteri tipini sec");
            System.out.println("4- Sepeti göster");
            System.out.println("5- Cikis ve raporlama");
            System.out.print("Seçiminiz: ");
            secim = input.nextInt();
            input.nextLine();

            switch (secim) {
                case 1:
                    String devam = "E";
                    while (devam.equalsIgnoreCase("E")) {
                        System.out.print("Urun kodunu giriniz.(C-101, L-202, T-303, T-304-XL): ");
                        String kod = input.nextLine().trim();

                        String urunAdi = "";
                        double birimFiyat = 0;

                        if (kod.equalsIgnoreCase("C-101")) {
                            urunAdi = "Cappuccino";
                            birimFiyat = 85;
                        } else if (kod.equalsIgnoreCase("L-202")) {
                            urunAdi = "Latte";
                            birimFiyat = 80;
                        } else if (kod.equalsIgnoreCase("T-303")) {
                            urunAdi = "Turk Kahvesi";
                            birimFiyat = 60;
                        } else if (kod.equalsIgnoreCase("T-304-XL")) {
                            urunAdi = "Turk Kahvesi (XL)";
                            birimFiyat = 75;
                        } else {
                            System.out.println("Gecersiz!");
                            continue;
                        }

                        System.out.print("Adet: ");
                        int adet = input.nextInt();
                        input.nextLine();

                        if (adet <= 0) {
                            System.out.println("Adet 0 veya negatif oamaz..");
                            continue;
                        }

                        double araTutar = birimFiyat * adet;
                        araToplam += araTutar;
                        satirSayisi++;

                        rapor += String.format("%-5s  Adet: %2d  Fiyat: %.2f  Ara Tutar: %.2f TL%n",
                                urunAdi, adet, birimFiyat, araTutar);

                        System.out.print("Baska urun ekle?(E/H): ");
                        devam = input.nextLine();
                    }
                    break;

                case 2:
                    System.out.print("Kupon kodu giriniz (INDIRIM20,YAZ10,KAHVE5): ");
                    kuponKodu = input.nextLine().trim();
                    kuponIndirimYuzde = 0;
                    kuponIndirimTL = 0;

                    if (kuponKodu.equalsIgnoreCase("INDIRIM20")) {
                        kuponIndirimYuzde = 20;
                        System.out.println("%20 indirim kuponu uygulandı.");
                    } else if (kuponKodu.equalsIgnoreCase("YAZ10")) {
                        kuponIndirimYuzde = 10;
                        System.out.println("%10 indirim kuponu uygulandı.");
                    } else if (kuponKodu.equalsIgnoreCase("KAHVE5")) {
                        kuponIndirimTL = 5;
                        System.out.println("5 TL sabit indirim uygulandı.");
                    } else {
                        System.out.println("Geceriz kupon!");
                    }
                    break;

                case 3:
                    System.out.print("Musteri tipi (Bireysel,Öğrenci,Kurumsal): ");
                    String giris = input.nextLine().trim();
                    if (giris.equalsIgnoreCase("Bireysel") ||
                        giris.equalsIgnoreCase("Öğrenci") ||
                        giris.equalsIgnoreCase("Kurumsal")) {
                        musteriTipi = giris;
                        System.out.println("Müşteri tipi: " + musteriTipi);
                    } else {
                        System.out.println("Gecersiz tip!");
                        musteriTipi = "Bireysel";
                    }
                    break;

                case 4:
                    if (satirSayisi == 0) {
                        System.out.println("Sepet bos!");
                    } else {
                        
                       double musteriIndirimYuzde = 0;
                        if (musteriTipi.equalsIgnoreCase("Öğrenci")) musteriIndirimYuzde = 10;
                        else if (musteriTipi.equalsIgnoreCase("Kurumsal")) musteriIndirimYuzde = 5;

                    
                        double indirimliAraToplam = araToplam - (araToplam * musteriIndirimYuzde / 100.0);

                      
                        if (kuponIndirimYuzde > 0) {
                            indirimliAraToplam -= (indirimliAraToplam * kuponIndirimYuzde / 100.0);
                        } else if (kuponIndirimTL > 0) {
                            indirimliAraToplam -= kuponIndirimTL;
                        }

                        if (indirimliAraToplam < 0) indirimliAraToplam = 0;

                        System.out.println("\nSepet\n");
                        System.out.print(rapor);
                        
                        System.out.printf("Ara Toplam: %.2f TL%n", araToplam);
                        System.out.printf("Musteri indirimi (%.1f%%): -%.2f TL%n", musteriIndirimYuzde, araToplam * musteriIndirimYuzde / 100.0);
                        if (kuponIndirimYuzde > 0)
                            System.out.printf("Kupon İndirimi (%.1f%%): -%.2f TL%n", kuponIndirimYuzde, (araToplam - (araToplam * musteriIndirimYuzde / 100.0)) * kuponIndirimYuzde / 100.0);
                        else if (kuponIndirimTL > 0)
                            System.out.printf("Kupon İndirimi: -%.2f TL%n", kuponIndirimTL);
                        System.out.printf("İndirimli Ara Toplam: %.2f TL%n%n", indirimliAraToplam);
                    }
                    break;

                case 5:
                    if (satirSayisi == 0) {
                        System.out.println("Hic siparis yok cikilyor...");
                        break;
                    }

                    double musteriIndirimYuzde = 0;
                    if (musteriTipi.equalsIgnoreCase("Öğrenci")) musteriIndirimYuzde = 10;
                    else if (musteriTipi.equalsIgnoreCase("Kurumsal")) musteriIndirimYuzde = 5;

                    double indirimliTutar = araToplam - (araToplam * musteriIndirimYuzde / 100.0);

                    if (kuponIndirimYuzde > 0)
                        indirimliTutar -= (indirimliTutar * kuponIndirimYuzde / 100.0);
                    else if (kuponIndirimTL > 0)
                        indirimliTutar -= kuponIndirimTL;

                    if (indirimliTutar < 0) indirimliTutar = 0;

                    double kdv = indirimliTutar * 0.10;
                    double genelToplam = indirimliTutar + kdv;
                    double ortalama = indirimliTutar / satirSayisi;

                    System.out.print(rapor);
                    System.out.printf("Ozet");

                    System.out.printf("\nAra toplam: %.2f TL%n", araToplam);
                    System.out.printf("Müşteri indirimi: %.1f%%%n", musteriIndirimYuzde);
                    if (kuponIndirimYuzde > 0)
                        System.out.printf("Kupon indirimi: %.1f%%%n", kuponIndirimYuzde);
                    else if (kuponIndirimTL > 0)
                        System.out.printf("Kupon indirimi: %.2f TL%n", kuponIndirimTL);
                    System.out.printf("KDV (%%10): %.2f TL%n", kdv);
                    System.out.printf("GENEL TOPLAM: %.2f TL%n", genelToplam);
                    
                    break;

                default:
                    System.out.println("Gecersiz giris");
            }
        }

        input.close();
    }
}
