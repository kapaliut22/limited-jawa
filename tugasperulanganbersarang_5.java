import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_5 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_5
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        System.out.print("Masukkan panjang zig-zag: "); // Mencetak pesan untuk meminta pengguna memasukkan panjang zig-zag
        int n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n

        // Loop untuk mencetak angka zig-zag
        for (int i = 1; i <= n; i++) { // Menggunakan loop dari 1 hingga n
            if (i <= (n + 1) / 2) { // Memeriksa apakah i kurang dari atau sama dengan setengah dari n
                System.out.print(i + " "); // Jika benar, mencetak i
            } else { // Jika i lebih besar dari setengah n
                System.out.print((n - i + 1) + " "); // Mencetak (n - i + 1) untuk membuat pola zig-zag
            }
        }
        System.out.println(); // Mencetak newline setelah selesai mencetak semua angka
    }
}
