// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas dengan nama perintahcontinue_3
public class perintahcontinue_3 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner input = new Scanner(System.in);
        int angka;      // Variabel untuk menyimpan angka yang dimasukkan pengguna
        int total = 0;  // Variabel untuk menyimpan total penjumlahan

        // Memulai loop for yang akan meminta pengguna memasukkan angka sebanyak 5 kali
        for (int i = 1; i <= 4; i++) {
            // Menampilkan pesan kepada pengguna untuk memasukkan angka
            System.out.print("Masukan angka ke-" + i + " : ");
            angka = input.nextInt(); // Membaca angka yang dimasukkan pengguna
            
            // Memeriksa apakah angka tidak habis dibagi 5
            if (angka % 5 != 0) {
                // Jika angka tidak habis dibagi 5, lewati iterasi ini dan lanjutkan ke iterasi berikutnya
                continue;
            }
            // Menambahkan angka ke total jika habis dibagi 5
            total += angka;
        }
        
        // Menampilkan hasil penjumlahan
        System.out.println("Hasil penjumlahannya adalah: " + total);
    }
}
