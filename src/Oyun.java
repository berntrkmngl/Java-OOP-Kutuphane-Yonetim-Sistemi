public class Oyun extends Medya{
    private String tur;

    public Oyun(String id, String baslik, int yayinYili, String tur){
        super(id, baslik, yayinYili);
        this.tur = tur;
    }

    @Override
    public void bilgileriGoster(){
        System.out.println("[OYUN] [" + getId() + "] " + getBaslik() +
                " - Tür: " + tur + " (" + getYayinYili() + ") - Durum: " +
                (isOduncVerildiMi() ? "Ödünç Verildi" : "Kütüphanede"));
    }

    public String getTur(){
        return tur;
    }
}
