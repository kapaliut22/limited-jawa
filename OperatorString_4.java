 // Mengimpor kelas Scanner dari paket java.util
 import java.util.Scanner;

public class OperatorString_4 {
    public static void main(String[] args) { // Fungsi utama program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        // Deklarasi variabel untuk menyimpan biodata
        String nama;
        String alamat;
        String email;

        // Menginput nama
        while (true) { // Loop tak terbatas hingga input valid diberikan
            System.out.print("Masukkan nama: "); // Meminta pengguna memasukkan nama
            nama = scanner.nextLine(); // Membaca input nama dari pengguna
            if (!nama.isEmpty()) { // Mengecek apakah nama tidak kosong
                break; // Keluar dari loop jika nama tidak kosong
            } else {
                System.out.println("Nama tidak boleh kosong. Silakan coba lagi."); // Pesan jika nama kosong
            }
        }

        // Menginput alamat
        while (true) { // Loop tak terbatas hingga input valid diberikan
            System.out.print("Masukkan alamat: "); // Meminta pengguna memasukkan alamat
            alamat = scanner.nextLine(); // Membaca input alamat dari pengguna
            if (!alamat.isEmpty()) { // Mengecek apakah alamat tidak kosong
                break; // Keluar dari loop jika alamat tidak kosong
            } else {
                System.out.println("Alamat tidak boleh kosong. Silakan coba lagi."); // Pesan jika alamat kosong
            }
        }

        // Menginput email
        while (true) { // Loop tak terbatas hingga input valid diberikan
            System.out.print("Masukkan email: "); // Meminta pengguna memasukkan email
            email = scanner.nextLine(); // Membaca input email dari pengguna
            if (!email.isEmpty()) { // Mengecek apakah email tidak kosong
                break; // Keluar dari loop jika email tidak kosong
            } else {
                System.out.println("Email tidak boleh kosong. Silakan coba lagi."); // Pesan jika email kosong
            }
        }

        // Menampilkan biodata yang telah diisi
        System.out.println("\nBiodata Anda:"); // Menampilkan judul biodata
        System.out.println("Nama: " + nama); // Menampilkan nama
        System.out.println("Alamat: " + alamat); // Menampilkan alamat
        System.out.println("Email: " + email); // Menampilkan email

    }
}

