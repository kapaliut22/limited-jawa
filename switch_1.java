import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class switch_1 { // Mendefinisikan kelas dengan nama switch_1
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
    
        System.err.print("Inputkan angka hari : "); // Meminta pengguna untuk memasukkan angka hari
        int angkahari = input.nextInt(); // Membaca input angka hari dari pengguna

        // Menggunakan switch untuk menentukan hari berdasarkan input
        switch (angkahari) {
            case 1: // Jika angkahari adalah 1
                System.out.println("Hari Minggu"); // Menampilkan nama hari Minggu
                break; // Keluar dari switch

            case 2: // Jika angkahari adalah 2
                System.out.println("Hari Senin"); // Menampilkan nama hari Senin
                break; // Keluar dari switch

            case 3: // Jika angkahari adalah 3
                System.out.println("Hari Selasa"); // Menampilkan nama hari Selasa
                break; // Keluar dari switch

            case 4: // Jika angkahari adalah 4
                System.out.println("Hari Rabu"); // Menampilkan nama hari Rabu
                break; // Keluar dari switch

            case 5: // Jika angkahari adalah 5
                System.out.println("Hari Kamis"); // Menampilkan nama hari Kamis
                break; // Keluar dari switch

            case 6: // Jika angkahari adalah 6
                System.out.println("Hari Jumat"); // Menampilkan nama hari Jumat
                break; // Keluar dari switch

            case 7: // Jika angkahari adalah 7
                System.out.println("Hari Sabtu"); // Menampilkan nama hari Sabtu
                break; // Keluar dari switch

            default: // Jika angkahari tidak sesuai dengan case di atas
                System.out.println("Angka yang anda inputkan tidak tersedia"); // Menampilkan pesan error
        }
    }
}
