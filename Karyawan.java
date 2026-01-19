public abstract class Karyawan implements Penggajian {
    protected int id;
    protected String nama;
    protected double gajiPokok;

    public Karyawan(int id, String nama, double gajiPokok) {
        this.id = id;
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

     public abstract double hitungGaji();

    public String getInfo() {
        return "ID: " + id + " | Nama: " + nama + " | Gaji Pokok: " + gajiPokok;
    }
}
