import java.io.*;

public class FileHelper {
    public static void simpan(String data) {
        try (FileWriter fw = new FileWriter("absensi.txt", true)) {
            fw.write(data + "\n");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file.");
        }
    }
}
