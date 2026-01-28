import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Class MainApp
 * Class utama aplikasi absensi dan gaji karyawan
 * Menerapkan konsep OOP: Inheritance, Polymorphism, Encapsulation, File Handling
 */
public class MainApp {
    // ArrayList untuk menyimpan data karyawan
    static ArrayList<Karyawan> data = new ArrayList<>();
    // ArrayList untuk menyimpan data absensi (relasi Association)
    static ArrayList<Absensi> dataAbsensi = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    /**
     * Method main - entry point aplikasi
     * Menampilkan menu dan memproses pilihan user
     * @param args Argument command line
     */
    public static void main(String[] args) {
        int pilih;
        do {
            System.out.println("\n=== MENU ABSENSI & GAJI ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data");
            System.out.println("5. Cek Status Data");
            System.out.println("6. Hapus Data");
            System.out.println("7. Keluar");
            System.out.print("Pilih: ");

            // Menggunakan Wrapper Class Integer untuk parsing
            pilih = Integer.parseInt(sc.nextLine());

            switch (pilih) {
                case 1 -> tambah();
                case 2 -> tampil();
                case 3 -> cari();
                case 4 -> ubah();
                case 5 -> cekStatus();
                case 6 -> hapus();
            }
        } while (pilih != 7);
    }

    /**
     * Method untuk menambah data karyawan baru
     * Menerima input untuk karyawan tetap atau kontrak
     * Menggunakan Wrapper Class untuk parsing input
     */
    static void tambah() {
        System.out.print("1.Tetap 2.Kontrak: ");
        int j = Integer.parseInt(sc.nextLine()); // Wrapper Class
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine()); // Wrapper Class
        System.out.print("Nama: ");
        String nama = sc.nextLine();

        if (j == 1) {
            // Input untuk karyawan tetap
            System.out.print("Gaji Pokok: ");
            double gp = Double.parseDouble(sc.nextLine()); // Wrapper Class
            System.out.print("Tunjangan: ");
            double t = Double.parseDouble(sc.nextLine()); // Wrapper Class
            System.out.print("Tanggal Masuk (dd/MM/yyyy): ");
            String tanggalMasuk = sc.nextLine();
            System.out.print("Departemen: ");
            String departemen = sc.nextLine();
            data.add(new KaryawanTetap(id, nama, gp, t, tanggalMasuk, departemen));
        } else {
            // Input untuk karyawan kontrak
            System.out.print("Upah Harian: ");
            double uh = Double.parseDouble(sc.nextLine()); // Wrapper Class
            System.out.print("Durasi Kontrak (bulan): ");
            int durasi = Integer.parseInt(sc.nextLine()); // Wrapper Class
            data.add(new KaryawanKontrak(id, nama, uh, durasi));
        }
        System.out.println("Data karyawan ditambahkan.");
    }

    /**
     * Method untuk menampilkan semua data karyawan
     * Menggunakan polymorphism melalui method getInfo()
     */
    static void tampil() {
        if (data.isEmpty()) {
            System.out.println("Tidak ada data karyawan.");
            return;
        }
        System.out.println("\n=== DAFTAR KARYAWAN ===");
        for (Karyawan k : data) {
            System.out.println(k.getInfo());
        }
    }

    /**
     * Method untuk mencari data karyawan berdasarkan ID
     * Menggunakan getter untuk mengakses atribut private (enkapsulasi)
     */
    static void cari() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine()); // Wrapper Class
        for (Karyawan k : data) {
            if (k.getId() == id) { // Menggunakan getter, bukan akses langsung
                System.out.println(k.getInfo());
                return;
            }
        }
        System.out.println("Tidak ditemukan.");
    }

    /**
     * Method untuk mencatat absensi karyawan
     * Menggunakan Enum StatusHadir dan File Handling
     * Menerapkan relasi Association dengan membuat objek Absensi
     */
    static void absensi() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine()); // Wrapper Class
        for (Karyawan k : data) {
            if (k.getId() == id) { // Menggunakan getter
                System.out.print("1.Hadir 2.Tidak Hadir: ");
                int s = Integer.parseInt(sc.nextLine()); // Wrapper Class
                
                StatusHadir st;
                String keterangan = null;
                
                if (s == 1) {
                    // Status Hadir
                    st = StatusHadir.HADIR;
                } else {
                    // Status Tidak Hadir - tampilkan submenu
                    System.out.println("\nPilih alasan tidak hadir:");
                    System.out.println("1. Sakit");
                    System.out.println("2. Tanpa Keterangan");
                    System.out.println("3. Isi Sendiri");
                    System.out.print("Pilih: ");
                    int alasan = Integer.parseInt(sc.nextLine()); // Wrapper Class
                    
                    if (alasan == 1) {
                        st = StatusHadir.SAKIT;
                        keterangan = "Sakit";
                    } else if (alasan == 2) {
                        st = StatusHadir.TANPA_KETERANGAN;
                        keterangan = "Tanpa Keterangan";
                    } else {
                        // Isi Sendiri - input keterangan custom
                        st = StatusHadir.TANPA_KETERANGAN;
                        System.out.print("Masukkan keterangan: ");
                        keterangan = sc.nextLine();
                    }
                }

                // Jika karyawan kontrak dan hadir, tambahkan jumlah hadir
                if (k instanceof KaryawanKontrak && st == StatusHadir.HADIR) {
                    ((KaryawanKontrak) k).tambahHadir();
                }

                // Mendapatkan tanggal dan waktu realtime saat ini
                LocalDateTime now = LocalDateTime.now();
                String tanggal = now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                String waktu = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                
                // Membuat objek Absensi (relasi Association)
                Absensi absensi = new Absensi(k, st, tanggal, waktu, keterangan);
                dataAbsensi.add(absensi);

                // Menyimpan ke file (File Handling)
                String dataFile = k.getNama() + " - " + st;
                if (keterangan != null && !keterangan.isEmpty()) {
                    dataFile += " (" + keterangan + ")";
                }
                dataFile += " - " + tanggal + " " + waktu;
                FileHelper.simpan(dataFile);
                System.out.println("Absensi dicatat.");
                return;
            }
        }
        System.out.println("Karyawan tidak ada.");
    }

    /**
     * Method untuk mengubah data karyawan
     * Menggunakan getter dan setter untuk enkapsulasi
     */
    static void ubah() {
        System.out.print("ID Karyawan yang akan diubah: ");
        int id = Integer.parseInt(sc.nextLine()); // Wrapper Class
        for (Karyawan k : data) {
            if (k.getId() == id) {
                System.out.println("Data saat ini: " + k.getInfo());
                System.out.println("\nPilih data yang akan diubah:");
                System.out.println("1. Nama");
                System.out.println("2. Gaji Pokok");
                
                if (k instanceof KaryawanTetap) {
                    System.out.println("3. Tunjangan");
                    System.out.println("4. Tanggal Masuk");
                    System.out.println("5. Departemen");
                } else if (k instanceof KaryawanKontrak) {
                    System.out.println("3. Upah Harian");
                    System.out.println("4. Durasi Kontrak");
                }
                
                System.out.print("Pilih: ");
                int pilih = Integer.parseInt(sc.nextLine()); // Wrapper Class
                
                switch (pilih) {
                    case 1 -> {
                        System.out.print("Nama baru: ");
                        k.setNama(sc.nextLine());
                    }
                    case 2 -> {
                        System.out.print("Gaji Pokok baru: ");
                        k.setGajiPokok(Double.parseDouble(sc.nextLine())); // Wrapper Class
                    }
                    case 3 -> {
                        if (k instanceof KaryawanTetap) {
                            System.out.print("Tunjangan baru: ");
                            ((KaryawanTetap) k).setTunjangan(Double.parseDouble(sc.nextLine())); // Wrapper Class
                        } else if (k instanceof KaryawanKontrak) {
                            System.out.print("Upah Harian baru: ");
                            ((KaryawanKontrak) k).setUpahHarian(Double.parseDouble(sc.nextLine())); // Wrapper Class
                        }
                    }
                    case 4 -> {
                        if (k instanceof KaryawanTetap) {
                            System.out.print("Tanggal Masuk baru: ");
                            ((KaryawanTetap) k).setTanggalMasuk(sc.nextLine());
                        } else if (k instanceof KaryawanKontrak) {
                            System.out.print("Durasi Kontrak baru (bulan): ");
                            ((KaryawanKontrak) k).setDurasiKontrak(Integer.parseInt(sc.nextLine())); // Wrapper Class
                        }
                    }
                    case 5 -> {
                        if (k instanceof KaryawanTetap) {
                            System.out.print("Departemen baru: ");
                            ((KaryawanTetap) k).setDepartemen(sc.nextLine());
                        }
                    }
                }
                System.out.println("Data berhasil diubah.");
                return;
            }
        }
        System.out.println("Karyawan tidak ditemukan.");
    }

    /**
     * Method untuk mengecek status data (absensi)
     * Menampilkan data absensi dari ArrayList dan file
     * Juga menyediakan opsi untuk mencatat absensi baru
     */
    static void cekStatus() {
        System.out.println("\n=== CEK STATUS DATA ===");
        System.out.println("1. Catat Absensi");
        System.out.println("2. Status Absensi dari Memory");
        System.out.println("3. Status Absensi dari File");
        System.out.print("Pilih: ");
        int pilih = Integer.parseInt(sc.nextLine()); // Wrapper Class
        
        if (pilih == 1) {
            absensi();
        } else if (pilih == 2) {
            if (dataAbsensi.isEmpty()) {
                System.out.println("Tidak ada data absensi.");
                return;
            }
            System.out.println("\n=== DATA ABSENSI ===");
            for (Absensi a : dataAbsensi) {
                System.out.println(a.getInfoAbsensi());
            }
        } else if (pilih == 3) {
            ArrayList<String> dataFile = FileHelper.baca();
            if (dataFile.isEmpty()) {
                System.out.println("Tidak ada data absensi di file.");
                return;
            }
            System.out.println("\n=== DATA ABSENSI DARI FILE ===");
            for (String line : dataFile) {
                System.out.println(line);
            }
        }
    }

    /**
     * Method untuk menghapus data karyawan berdasarkan ID
     */
    static void hapus() {
        System.out.print("ID Karyawan yang akan dihapus: ");
        int id = Integer.parseInt(sc.nextLine()); // Wrapper Class
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == id) {
                System.out.println("Data yang akan dihapus: " + data.get(i).getInfo());
                System.out.print("Yakin ingin menghapus? (y/n): ");
                String konfirmasi = sc.nextLine();
                if (konfirmasi.equalsIgnoreCase("y")) {
                    data.remove(i);
                    System.out.println("Data berhasil dihapus.");
                } else {
                    System.out.println("Penghapusan dibatalkan.");
                }
                return;
            }
        }
        System.out.println("Karyawan tidak ditemukan.");
    }

    /**
     * Method untuk menghitung dan mencetak slip gaji semua karyawan
     * Menerapkan konsep Polymorphism melalui method cetakSlip()
     */
    static void gaji() {
        if (data.isEmpty()) {
            System.out.println("Tidak ada data karyawan.");
            return;
        }
        System.out.println("\n=== SLIP GAJI KARYAWAN ===");
        for (Karyawan k : data) {
            k.cetakSlip(); // Polymorphism - memanggil method yang berbeda sesuai subclass
            System.out.println();
        }
    }
}
