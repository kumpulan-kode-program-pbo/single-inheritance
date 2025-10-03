public class Anjing extends Hewan {
    public String ras;
    private String warna;
    private boolean terlatih;

    public Anjing(String nama, int umur, double berat, String ras, String warna, boolean terlatih) {
        super(nama, umur, berat);
        this.ras = ras;
        this.warna = warna;
        this.terlatih = terlatih;
    }

    public void gonggong() {
        System.out.println("Anjing menggonggong!");
    }

    public String getWarna() {
        return warna;
    }

    public boolean isTerlatih() {
        return terlatih;
    }
}
