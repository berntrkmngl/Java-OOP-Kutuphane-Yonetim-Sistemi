public abstract class Medya {
    private String id;
    private String baslik;
    private int yayinYili;
    private boolean oduncVerildiMi;

    public Medya(String id, String baslik, int yayinYili) {
        this.id = id;
        this.baslik = baslik;
        this.yayinYili = yayinYili;
        this.oduncVerildiMi = false;
    }
    public abstract void bilgileriGoster();

    public String getId() {
        return id;
    }
    public String getBaslik() {
        return baslik;
    }
    public int getYayinYili() {
        return yayinYili;
    }
    public boolean isOduncVerildiMi() {
        return oduncVerildiMi;
    }
    public void setOduncVerildiMi(boolean oduncVerildiMi) {
        this.oduncVerildiMi = oduncVerildiMi;
    }
}