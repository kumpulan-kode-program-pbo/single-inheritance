public class Hewan {
    public String nama;
    private int umur;
    private double berat;

    public Hewan(String nama, int umur, double berat) {
        this.nama = nama;
        this.umur = umur;
        this.berat = berat;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    public int getUmur() {
        return umur;
    }

    public double getBerat() {
        return berat;
    }
}
