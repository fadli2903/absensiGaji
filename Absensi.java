/**
 * Class Absensi
 * Class ini merepresentasikan data absensi karyawan
 * Menggunakan relasi Association dengan class Karyawan
 */
public class Absensi {
    // Atribut private untuk enkapsulasi
    private Karyawan karyawan;      // Relasi Association dengan Karyawan
    private StatusHadir status;     // Status kehadiran (HADIR/SAKIT/TANPA_KETERANGAN)
    private String tanggal;          // Tanggal absensi
    private String waktu;            // Waktu absensi (HH:mm:ss)
    private String keterangan;       // Keterangan custom (opsional, untuk isi sendiri)

    /**
     * Constructor berparameter untuk inisialisasi data absensi
     * @param karyawan Karyawan yang melakukan absensi
     * @param status Status kehadiran karyawan
     * @param tanggal Tanggal absensi
     * @param waktu Waktu absensi
     * @param keterangan Keterangan custom (bisa null)
     */
    public Absensi(Karyawan karyawan, StatusHadir status, String tanggal, String waktu, String keterangan) {
        this.karyawan = karyawan;
        this.status = status;
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.keterangan = keterangan;
    }

    // Getter dan Setter untuk enkapsulasi
    /**
     * Getter untuk mendapatkan objek karyawan
     * @return Karyawan yang melakukan absensi
     */
    public Karyawan getKaryawan() {
        return karyawan;
    }

    /**
     * Setter untuk mengubah objek karyawan
     * @param karyawan Karyawan baru
     */
    public void setKaryawan(Karyawan karyawan) {
        this.karyawan = karyawan;
    }

    /**
     * Getter untuk mendapatkan status kehadiran
     * @return Status kehadiran (HADIR/SAKIT/TANPA_KETERANGAN)
     */
    public StatusHadir getStatus() {
        return status;
    }

    /**
     * Setter untuk mengubah status kehadiran
     * @param status Status kehadiran baru
     */
    public void setStatus(StatusHadir status) {
        this.status = status;
    }

    /**
     * Getter untuk mendapatkan tanggal absensi
     * @return Tanggal absensi
     */
    public String getTanggal() {
        return tanggal;
    }

    /**
     * Setter untuk mengubah tanggal absensi
     * @param tanggal Tanggal absensi baru
     */
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    /**
     * Getter untuk mendapatkan waktu absensi
     * @return Waktu absensi
     */
    public String getWaktu() {
        return waktu;
    }

    /**
     * Setter untuk mengubah waktu absensi
     * @param waktu Waktu absensi baru
     */
    public void setWaktu(String waktu) {
        this.waktu = waktu;
    }

    /**
     * Getter untuk mendapatkan keterangan
     * @return Keterangan custom
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Setter untuk mengubah keterangan
     * @param keterangan Keterangan baru
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Method untuk mendapatkan informasi absensi dalam bentuk string
     * @return String berisi informasi lengkap absensi
     */
    public String getInfoAbsensi() {
        String info = "Tanggal: " + tanggal + " " + waktu + " | Nama: " + karyawan.getNama() + 
                      " | ID: " + karyawan.getId() + " | Status: " + status;
        if (keterangan != null && !keterangan.isEmpty()) {
            info += " | Keterangan: " + keterangan;
        }
        return info;
    }
}
