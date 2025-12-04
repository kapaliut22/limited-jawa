import java.io.File; // Mengimpor kelas File untuk bekerja dengan file di sistem file
import java.io.FileNotFoundException; // Mengimpor kelas untuk menangani kondisi di mana file tidak ditemukan
import java.io.FileOutputStream; // Mengimpor kelas untuk menulis data ke file
import java.io.PrintStream; // Mengimpor kelas untuk mencetak data ke aliran output

public class output1 {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        try {
            // Membuat objek File untuk menyimpan file "err.txt"
            File file = new File("err.txt");
            // Membuat aliran output file untuk menulis ke file
            FileOutputStream fos = new FileOutputStream(file);
            // Membuat PrintStream dari aliran output file
            PrintStream ps = new PrintStream(fos);
            // Mengalihkan aliran kesalahan (System.err) ke PrintStream yang telah dibuat
            System.setErr(ps);

            // Mencetak ke aliran output standar (System.out)
            System.out.print("kata 1");
            // Mencetak ke aliran kesalahan (System.err) yang sekarang diarahkan ke file "err.txt"
            System.err.print("kata 2");
            System.err.print("kata 3");
        } catch (FileNotFoundException e) {
            // Menangani situasi ketika file tidak dapat dibuat atau ditemukan
            e.printStackTrace();
        }
    }
}

    


    

    
    

