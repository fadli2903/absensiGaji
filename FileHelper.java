import java.io.*;
import java.util.ArrayList;

/**
 * Class FileHelper
 * Class untuk menangani operasi file (File Handling)
 * Menerapkan konsep File Handling untuk penyimpanan dan pembacaan data
 */
public class FileHelper {
    /**
     * Method untuk menyimpan data ke file absensi.txt
     * Menggunakan append mode (true) untuk menambahkan data baru
     * @param data Data yang akan disimpan ke file
     */
    public static void simpan(String data) {
        try (FileWriter fw = new FileWriter("absensi.txt", true)) {
            fw.write(data + "\n");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file.");
        }
    }

    /**
     * Method untuk membaca data dari file absensi.txt
     * Mengembalikan ArrayList berisi semua baris data dari file
     * @return ArrayList berisi data absensi dari file
     */
    public static ArrayList<String> baca() {
        ArrayList<String> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("absensi.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file atau file tidak ditemukan.");
        }
        return data;
    }
}
