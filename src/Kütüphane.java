import java.util.ArrayList;
public class Kütüphane {
    private ArrayList<Medya> medyaListesi;

    public Kütüphane(){
        this.medyaListesi = new ArrayList<>();
    }

    public void medyaEkle(Medya yeniMedya){
        medyaListesi.add(yeniMedya);
        System.out.println("=>'" + yeniMedya.getBaslik() + "' başarıyla kütüphaneye eklendi.");
    }

    public void tumMedyalariListele(){
        System.out.println("\n--- KÜTÜPHANE ENVANTERİ---");
        if(medyaListesi.isEmpty()){
            System.out.println("Kütüphane şu an boş.");
            return;
        }

        for (Medya medya : medyaListesi){
            medya.bilgileriGoster();
        }
        System.out.println("----------------\n");
    }

    public Medya medyaBul(String id){
        for (Medya medya : medyaListesi){
            if (medya.getId().equalsIgnoreCase(id)){
                return  medya;
            }
        }
        return null;
    }

    public void medyaOduncVer(String id){
        Medya bulunanMedya = medyaBul(id);

        if (bulunanMedya == null){
            System.out.println("=> HATA: Bu ID'ye sahip bir ürün bulunamadı.");
        } else if (bulunanMedya.isOduncVerildiMi()){
            System.out.println("=> UYARI: '" + bulunanMedya.getBaslik() + "' zaten ödünç verilmiş.");
        }else{
            bulunanMedya.setOduncVerildiMi(true);
            System.out.println("=> İŞLEM BAŞARILI: '" + bulunanMedya.getBaslik() + "' ödünç verildi. Keyifli vakitler!");
        }
    }

    public void medyaIadeAl(String id){
        Medya bulunanMedya = medyaBul(id);
        if (bulunanMedya == null){
            System.out.println("=> HATA: Bu ID'ye sahip bir ürün bulunamadı.");
        } else if (!bulunanMedya.isOduncVerildiMi()) {
            System.out.println("=> UYARI: '" + bulunanMedya.getBaslik() + "' zaten kütüphanede, ödünç verilmemiş.");
        }else{
            bulunanMedya.setOduncVerildiMi(false);
            System.out.println("=> İŞLEM BAŞARILI: '" + bulunanMedya.getBaslik() + "'Kütüphaneye iade edildi. Teşekkürler!");
        }
    }
}
