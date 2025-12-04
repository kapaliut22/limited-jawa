import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_8 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_8
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        System.out.print("Masukkan angka: "); // Mencetak pesan untuk meminta pengguna memasukkan angka
        int n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n

        System.out.println("Deret angka dan hasil pangkat 2 dari 1 hingga " + n + ":"); // Mencetak header untuk output
        // Menggunakan loop for untuk mencetak deret angka dan hasil pangkat 2
        for (int i = 1; i <= n; i++) { // Inisialisasi i dari 1 hingga n
            int pangkat2 = i * i; // Menghitung hasil pangkat 2 dari i
            System.out.println(i + " -> " + pangkat2); // Mencetak angka dan hasil pangkat 2
        }
    }
}

