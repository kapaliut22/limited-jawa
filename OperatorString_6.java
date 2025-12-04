import java.util.Scanner;

public class OperatorString_6 {
    public static void main(String[] args) { // Fungsi utama program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        // Mengambil input jumlah kalimat dari pengguna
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

        // Menampilkan hasil dengan nomor di awal setiap kalimat
        System.out.println("\nHasil kalimat dengan nomor:"); // Menampilkan judul untuk hasil
        for (int i = 0; i < kalimatArray.length; i++) { // Loop untuk iterasi setiap kalimat dalam array
            System.out.println((i + 1) + ". " + kalimatArray[i]); // Menambahkan nomor di awal kalimat dan menampilkannya
        }
    }
}
