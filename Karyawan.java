/**
 * Abstract Class Karyawan
 * Superclass untuk KaryawanTetap dan KaryawanKontrak
 * Menerapkan konsep Inheritance dan Abstract Class
 * Mengimplementasikan interface Penggajian untuk Polymorphism
 */
public abstract class Karyawan implements Penggajian {
    // Atribut private untuk enkapsulasi
    private int id;                 // ID karyawan
    private String nama;            // Nama karyawan
    private double gajiPokok;       // Gaji pokok karyawan

    /**
     * Constructor berparameter untuk inisialisasi data karyawan
     * @param id ID karyawan
     * @param nama Nama karyawan
     * @param gajiPokok Gaji pokok karyawan
     */
    public Karyawan(int id, String nama, double gajiPokok) {
        this.id = id;
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    /**
     * Abstract method untuk menghitung gaji
     * Akan diimplementasikan di subclass (Polymorphism)
     * @return Total gaji yang dihitung
     */
    public abstract double hitungGaji();

    /**
     * Method untuk mendapatkan informasi karyawan
     * @return String berisi informasi karyawan
     */
    public String getInfo() {
        return "ID: " + id + " | Nama: " + nama + " | Gaji Pokok: " + gajiPokok;
    }

    // Getter dan Setter untuk enkapsulasi
    /**
     * Getter untuk mendapatkan ID karyawan
     * @return ID karyawan
     */
    public int getId() {
        return id;
    }

    /**
     * Setter untuk mengubah ID karyawan
     * @param id ID karyawan baru
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter untuk mendapatkan nama karyawan
     * @return Nama karyawan
     */
    public String getNama() {
        return nama;
    }

    /**
     * Setter untuk mengubah nama karyawan
     * @param nama Nama karyawan baru
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * Getter untuk mendapatkan gaji pokok
     * @return Gaji pokok karyawan
     */
    public double getGajiPokok() {
        return gajiPokok;
    }

    /**
     * Setter untuk mengubah gaji pokok
     * @param gajiPokok Gaji pokok baru
     */
    public void setGajiPokok(double gajiPokok) {
        this.gajiPokok = gajiPokok;
    }
}
