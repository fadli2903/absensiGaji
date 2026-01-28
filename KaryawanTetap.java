/**
 * Class KaryawanTetap
 * Subclass dari Karyawan yang merepresentasikan karyawan tetap
 * Menerapkan konsep Inheritance dari abstract class Karyawan
 */
public class KaryawanTetap extends Karyawan {
    // Atribut private untuk enkapsulasi (minimal 3 atribut)
    private double tunjangan;       // Tunjangan karyawan tetap
    private String tanggalMasuk;    // Tanggal masuk kerja
    private String departemen;      // Departemen karyawan

    /**
     * Constructor berparameter untuk inisialisasi data karyawan tetap
     * @param id ID karyawan
     * @param nama Nama karyawan
     * @param gajiPokok Gaji pokok karyawan
     * @param tunjangan Tunjangan karyawan
     * @param tanggalMasuk Tanggal masuk kerja
     * @param departemen Departemen karyawan
     */
    public KaryawanTetap(int id, String nama, double gajiPokok, double tunjangan, 
                         String tanggalMasuk, String departemen) {
        super(id, nama, gajiPokok);
        this.tunjangan = tunjangan;
        this.tanggalMasuk = tanggalMasuk;
        this.departemen = departemen;
    }

    /**
     * Override method hitungGaji dari abstract class
     * Menghitung total gaji = gaji pokok + tunjangan
     * Menerapkan konsep Polymorphism
     * @return Total gaji yang dihitung
     */
    @Override
    public double hitungGaji() {
        return getGajiPokok() + tunjangan;
    }

    /**
     * Override method cetakSlip dari interface Penggajian
     * Mencetak slip gaji karyawan tetap
     * Menerapkan konsep Polymorphism
     */
    @Override
    public void cetakSlip() {
        System.out.println("=== Slip Gaji Karyawan Tetap ===");
        System.out.println("Nama  : " + getNama());
        System.out.println("Total : " + hitungGaji());
    }

    /**
     * Override method getInfo untuk menampilkan informasi lengkap
     * @return String berisi informasi lengkap karyawan tetap
     */
    @Override
    public String getInfo() {
        return super.getInfo() + " | Tunjangan: " + tunjangan + 
               " | Tanggal Masuk: " + tanggalMasuk + " | Departemen: " + departemen;
    }

    // Getter dan Setter untuk enkapsulasi
    /**
     * Getter untuk mendapatkan tunjangan
     * @return Tunjangan karyawan
     */
    public double getTunjangan() {
        return tunjangan;
    }

    /**
     * Setter untuk mengubah tunjangan
     * @param tunjangan Tunjangan baru
     */
    public void setTunjangan(double tunjangan) {
        this.tunjangan = tunjangan;
    }

    /**
     * Getter untuk mendapatkan tanggal masuk
     * @return Tanggal masuk kerja
     */
    public String getTanggalMasuk() {
        return tanggalMasuk;
    }

    /**
     * Setter untuk mengubah tanggal masuk
     * @param tanggalMasuk Tanggal masuk baru
     */
    public void setTanggalMasuk(String tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    /**
     * Getter untuk mendapatkan departemen
     * @return Departemen karyawan
     */
    public String getDepartemen() {
        return departemen;
    }

    /**
     * Setter untuk mengubah departemen
     * @param departemen Departemen baru
     */
    public void setDepartemen(String departemen) {
        this.departemen = departemen;
    }
}
