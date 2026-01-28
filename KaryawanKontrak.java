/**
 * Class KaryawanKontrak
 * Subclass dari Karyawan yang merepresentasikan karyawan kontrak
 * Menerapkan konsep Inheritance dari abstract class Karyawan
 */
public class KaryawanKontrak extends Karyawan {
    // Atribut private untuk enkapsulasi (minimal 3 atribut)
    private double upahHarian;      // Upah per hari
    private int jumlahHadir;        // Jumlah hari hadir
    private int durasiKontrak;      // Durasi kontrak dalam bulan

    /**
     * Constructor berparameter untuk inisialisasi data karyawan kontrak
     * @param id ID karyawan
     * @param nama Nama karyawan
     * @param upahHarian Upah per hari
     * @param durasiKontrak Durasi kontrak dalam bulan
     */
    public KaryawanKontrak(int id, String nama, double upahHarian, int durasiKontrak) {
        super(id, nama, 0);
        this.upahHarian = upahHarian;
        this.jumlahHadir = 0;
        this.durasiKontrak = durasiKontrak;
    }

    /**
     * Method untuk menambah jumlah hari hadir
     * Dipanggil saat karyawan melakukan absensi dengan status HADIR
     */
    public void tambahHadir() {
        jumlahHadir++;
    }

    /**
     * Override method hitungGaji dari abstract class
     * Menghitung total gaji = upah harian × jumlah hari hadir
     * Menerapkan konsep Polymorphism
     * @return Total gaji yang dihitung
     */
    @Override
    public double hitungGaji() {
        return upahHarian * jumlahHadir;
    }

    /**
     * Override method cetakSlip dari interface Penggajian
     * Mencetak slip gaji karyawan kontrak
     * Menerapkan konsep Polymorphism
     */
    @Override
    public void cetakSlip() {
        System.out.println("=== Slip Gaji Karyawan Kontrak ===");
        System.out.println("Nama   : " + getNama());
        System.out.println("Hadir  : " + jumlahHadir);
        System.out.println("Total  : " + hitungGaji());
    }

    /**
     * Override method getInfo untuk menampilkan informasi lengkap
     * @return String berisi informasi lengkap karyawan kontrak
     */
    @Override
    public String getInfo() {
        return super.getInfo() + " | Upah Harian: " + upahHarian + 
               " | Jumlah Hadir: " + jumlahHadir + " | Durasi Kontrak: " + durasiKontrak + " bulan";
    }

    // Getter dan Setter untuk enkapsulasi
    /**
     * Getter untuk mendapatkan upah harian
     * @return Upah per hari
     */
    public double getUpahHarian() {
        return upahHarian;
    }

    /**
     * Setter untuk mengubah upah harian
     * @param upahHarian Upah harian baru
     */
    public void setUpahHarian(double upahHarian) {
        this.upahHarian = upahHarian;
    }

    /**
     * Getter untuk mendapatkan jumlah hari hadir
     * @return Jumlah hari hadir
     */
    public int getJumlahHadir() {
        return jumlahHadir;
    }

    /**
     * Setter untuk mengubah jumlah hari hadir
     * @param jumlahHadir Jumlah hari hadir baru
     */
    public void setJumlahHadir(int jumlahHadir) {
        this.jumlahHadir = jumlahHadir;
    }

    /**
     * Getter untuk mendapatkan durasi kontrak
     * @return Durasi kontrak dalam bulan
     */
    public int getDurasiKontrak() {
        return durasiKontrak;
    }

    /**
     * Setter untuk mengubah durasi kontrak
     * @param durasiKontrak Durasi kontrak baru dalam bulan
     */
    public void setDurasiKontrak(int durasiKontrak) {
        this.durasiKontrak = durasiKontrak;
    }
}
