// Mengimpor kelas Scanner dari paket java.util
import java.util.Scanner;

public class OperatorString_5 {
    public static void main(String[] args) { // Fungsi utama program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        // Mengambil input jumlah elemen dari pengguna
        System.out.print("Masukkan jumlah kalimat: "); // Meminta pengguna untuk memasukkan jumlah kalimat
        int jumlahKalimat = scanner.nextInt(); // Membaca input jumlah kalimat
        scanner.nextLine(); // Membersihkan newline setelah nextInt agar tidak terpengaruh saat membaca kalimat

        // Membuat array untuk menyimpan kalimat
        String[] kalimatArray = new String[jumlahKalimat]; // Mendeklarasikan array kalimat dengan ukuran yang ditentukan oleh pengguna

        // Mengambil input kalimat dari pengguna
        for (int i = 0; i < jumlahKalimat; i++) { // Loop untuk meminta input sebanyak jumlah kalimat
            System.out.print("Masukkan kalimat ke-" + (i + 1) + ": "); // Meminta pengguna memasukkan kalimat ke-i
            kalimatArray[i] = scanner.nextLine(); // Menyimpan kalimat yang dimasukkan pengguna ke dalam array
        }

        // Menampilkan hasil yang telah dirapikan
        System.out.println("\nHasil kalimat yang dirapikan:"); // Menampilkan judul untuk hasil
        for (String kalimat : kalimatArray) { // Loop untuk iterasi setiap kalimat dalam array
            String kalimatRapi = kalimat.trim(); // Menggunakan trim untuk menghapus spasi di awal dan akhir kalimat
            if (kalimatRapi.isEmpty()) { // Mengecek apakah kalimat setelah trim kosong
                System.out.println("-"); // Menampilkan tanda "-" jika kalimat kosong
            } else {
                System.out.println(kalimatRapi); // Menampilkan kalimat yang telah dirapikan
            }
        }
    }
}
