public class KaryawanTetap extends Karyawan {
    private final double tunjangan;

    public KaryawanTetap(int id, String nama, double gajiPokok, double tunjangan) {
        super(id, nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjangan;
    }

    @Override
    public void cetakSlip() {
        System.out.println("=== Slip Gaji Karyawan Tetap ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Total : " + hitungGaji());
    }
}
