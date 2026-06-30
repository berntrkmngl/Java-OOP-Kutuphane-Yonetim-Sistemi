public class Kitap  extends Medya{
    private String yazar;

    public Kitap(String id,String baslik, int yayinYili, String yazar){
        super(id,baslik,yayinYili);
        this.yazar = yazar;
    }

    @Override
    public void bilgileriGoster(){
        System.out.println("[KİTAP] [" + getId() + "] " + getBaslik() +
                " - Yazar: " + yazar + " (" + getYayinYili() + ") - Durum: " +
                (isOduncVerildiMi() ? "Ödünç Verildi" : "Kütüphanede"));
    }

    public String getYazar(){
        return yazar;
    }
}
