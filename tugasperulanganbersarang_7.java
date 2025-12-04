import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_7 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_7
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        System.out.print("Masukkan angka: "); // Mencetak pesan untuk meminta pengguna memasukkan angka
        int n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n

        System.out.print("Kelipatan dari " + n + " hingga 100:"); // Mencetak header untuk output
        // Menggunakan loop for untuk mencetak kelipatan dari n hingga 100
        for (int i = n; i <= 100; i += n) { // Inisialisasi i dengan n, dan iterasi i dengan menambahkan n pada setiap langkah
            System.out.print(i + " "); // Mencetak nilai i (kelipatan n)
        }
    }
}

