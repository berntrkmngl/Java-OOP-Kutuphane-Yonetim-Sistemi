import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Kütüphane kutuphane = new Kütüphane();
        Scanner input = new Scanner(System.in);

        kutuphane.medyaEkle(new Kitap("K-1", "Dune", 1965, "Frank Herbert"));
        kutuphane.medyaEkle(new Kitap("K-2", "Yüzüklerin Efendisi", 1954, "J.R.R. Tolkien"));
        kutuphane.medyaEkle(new Oyun("O-1", "Baldur's Gate 3", 2023, "RPG"));
        kutuphane.medyaEkle(new Oyun("O-2", "Valorant", 2020, "FPS"));
        kutuphane.medyaEkle(new Kitap("K-3", "Uğultulu Tepeler", 1945, "Emily Bronte"));

        System.out.println("\n=== SİSTEM BAŞLATILDI ===");

        boolean calisiyorMu = true;

        while (calisiyorMu) {
            System.out.println("\n--- MİNİ KÜTÜPHANE MENÜSÜ ---");
            System.out.println("1. Tüm Medyaları Listele");
            System.out.println("2. Medya Ödünç Al");
            System.out.println("3. Medya İade Et");
            System.out.println("4. Yeni Medya Ekle (Kitap/Oyun)");
            System.out.println("5. Çıkış");
            System.out.print("Lütfen bir işlem seçin (1-5): ");

            int secim = input.nextInt();
            input.nextLine();

            switch (secim) {
                case 1:
                    kutuphane.tumMedyalariListele();
                    break;
                case 2:
                    System.out.print("Ödünç almak istediğiniz medyanın ID'sini girin: ");
                    String oduncId = input.nextLine();
                    kutuphane.medyaOduncVer(oduncId);
                    break;
                case 3:
                    System.out.print("İade etmek istediğiniz medyanın ID'sini girin: ");
                    String iadeId = input.nextLine();
                    kutuphane.medyaIadeAl(iadeId);
                    break;
                case 4:
                    // Dinamik olarak yeni ürün ekleme alanı
                    System.out.print("Eklenecek tür (1: Kitap, 2: Oyun): ");
                    int turSecim = input.nextInt();
                    input.nextLine();

                    System.out.print("ID girin (Örn: K-3 veya O-3): ");
                    String yeniId = input.nextLine();


                    if (kutuphane.medyaBul(yeniId) != null) {
                        System.out.println("=> HATA: '" + yeniId + "' ID'sine sahip bir ürün zaten mevcut! Farklı bir ID deneyin.");
                        break;
                    }


                    System.out.print("Başlık/İsim girin: ");
                    String yeniBaslik = input.nextLine();
                    System.out.print("Yayın Yılı girin: ");
                    int yeniYil = input.nextInt();
                    input.nextLine();

                    if (turSecim == 1) {
                        System.out.print("Yazar adı girin: ");
                        String yazar = input.nextLine();
                        kutuphane.medyaEkle(new Kitap(yeniId, yeniBaslik, yeniYil, yazar));
                    } else if (turSecim == 2) {
                        System.out.print("Oyun türünü girin (RPG, FPS vb.): ");
                        String oyunTuru = input.nextLine();
                        kutuphane.medyaEkle(new Oyun(yeniId, yeniBaslik, yeniYil, oyunTuru));
                    } else {
                        System.out.println("=> Geçersiz tür seçimi! Ekleme iptal edildi.");
                    }
                    break;
                case 5:
                    System.out.println("Kütüphane sisteminden çıkılıyor. İyi günler!");
                    calisiyorMu = false;
                    break;
                default:
                    System.out.println("=> Geçersiz seçim! Lütfen 1 ile 5 arasında bir sayı girin.");
            }
        }
        input.close();

    }

}

