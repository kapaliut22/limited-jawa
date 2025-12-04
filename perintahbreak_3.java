// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas dengan nama perintahbreak_3
public class perintahbreak_3 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner input = new Scanner(System.in);

        // Memulai loop while yang akan berjalan terus menerus
        while (true) {
            // Menampilkan pesan kepada pengguna untuk memasukkan angka
            System.out.print("Ketikan angka berapapun (kecuali 0): ");
            
            // Membaca angka yang dimasukkan pengguna
            int angka = input.nextInt();

            // Memeriksa apakah angka yang dimasukkan adalah 0
            if (angka == 0) {
                // Jika angka sama dengan 0, keluar dari loop
                break;
            }
        }
    }
}

