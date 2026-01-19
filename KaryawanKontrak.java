public class KaryawanKontrak extends Karyawan {
    private final double upahHarian;
    private int jumlahHadir;

    public KaryawanKontrak(int id, String nama, double upahHarian) {
        super(id, nama, 0);
        this.upahHarian = upahHarian;
        this.jumlahHadir = 0;
    }

    public void tambahHadir() {
        jumlahHadir++;
    }

    @Override
    public double hitungGaji() {
        return upahHarian * jumlahHadir;
    }

    @Override
    public void cetakSlip() {
        System.out.println("=== Slip Gaji Karyawan Kontrak ===");
        System.out.println("Nama   : " + nama);
        System.out.println("Hadir  : " + jumlahHadir);
        System.out.println("Total  : " + hitungGaji());
    }
}
