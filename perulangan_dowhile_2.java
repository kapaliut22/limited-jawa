// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas dengan nama perulangan_dowhile_2
public class perulangan_dowhile_2 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner input = new Scanner(System.in);
        
        // Variabel untuk menyimpan pilihan menu yang dimasukkan pengguna
        int menu = 0;
        
        // Memulai loop do-while
        do {
            // Menampilkan menu pilihan
            System.out.println("------------------------");
            System.out.println("Menu:\n1. Penjumlahan\n2. Pengurangan\n3. Keluar");
            System.out.print("Masukan menu pilihan anda: ");
            menu = input.nextInt(); // Membaca pilihan menu dari input pengguna
            
            // Menggunakan switch untuk menentukan tindakan berdasarkan pilihan menu
            switch (menu) {
                case 1:
                    System.out.println("Anda memilih menu PENJUMLAHAN");
                    break; // Keluar dari switch case
                case 2:
                    System.out.println("Anda memilih menu PENGURANGAN");
                    break; // Keluar dari switch case
                case 3:
                    System.out.println("Program berhenti!");
                    break; // Keluar dari switch case
                default:
                    // Jika pilihan menu tidak valid, tampilkan pesan kesalahan
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                    break; // Keluar dari switch case
            }
            System.out.println("\n"); // Menambahkan baris kosong untuk tampilan yang lebih baik
        } while (menu != 3); // Loop akan berlanjut sampai pengguna memilih menu 3 untuk keluar
        
        // Menutup objek Scanner untuk membebaskan sumber daya
        input.close();
    }
}

