import java.util.*;

public class MainApp {
    static ArrayList<Karyawan> data = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int pilih;
        do {
            System.out.println("\n=== MENU ABSENSI & GAJI ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Absensi");
            System.out.println("5. Hitung Gaji");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");

            pilih = Integer.parseInt(sc.nextLine()); // Wrapper Class

            switch (pilih) {
                case 1 -> tambah();
                case 2 -> tampil();
                case 3 -> cari();
                case 4 -> absensi();
                case 5 -> gaji();
            }
        } while (pilih != 6);
    }

    static void tambah() {
        System.out.print("1.Tetap 2.Kontrak: ");
        int j = Integer.parseInt(sc.nextLine());
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nama: ");
        String nama = sc.nextLine();

        if (j == 1) {
            System.out.print("Gaji Pokok: ");
            double gp = Double.parseDouble(sc.nextLine());
            System.out.print("Tunjangan: ");
            double t = Double.parseDouble(sc.nextLine());
            data.add(new KaryawanTetap(id, nama, gp, t));
        } else {
            System.out.print("Upah Harian: ");
            double uh = Double.parseDouble(sc.nextLine());
            data.add(new KaryawanKontrak(id, nama, uh));
        }
        System.out.println("Data karyawan ditambahkan.");
    }

    static void tampil() {
        for (Karyawan k : data) {
            System.out.println(k.getInfo());
        }
    }

    static void cari() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
        for (Karyawan k : data) {
            if (k.id == id) {
                System.out.println(k.getInfo());
                return;
            }
        }
        System.out.println("Tidak ditemukan.");
    }

    static void absensi() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
        for (Karyawan k : data) {
            if (k.id == id) {
                System.out.print("1.Hadir 2.Alpha: ");
                int s = Integer.parseInt(sc.nextLine());
                StatusHadir st = (s == 1) ? StatusHadir.HADIR : StatusHadir.ALPHA;

                if (k instanceof KaryawanKontrak && st == StatusHadir.HADIR) {
                    ((KaryawanKontrak) k).tambahHadir();
                }

                FileHelper.simpan(k.nama + " - " + st);
                System.out.println("Absensi dicatat.");
                return;
            }
        }
        System.out.println("Karyawan tidak ada.");
    }

    static void gaji() {
        for (Karyawan k : data) {
            k.cetakSlip(); // Polymorphism
        }
    }
}
