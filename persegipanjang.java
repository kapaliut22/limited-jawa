// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas dengan nama persegipanjang
public class persegipanjang {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner input = new Scanner(System.in);
        
        // Meminta pengguna untuk memasukkan panjang
        System.out.print("Inputkan panjang: ");
        int panjang = input.nextInt(); // Membaca nilai panjang dari input pengguna
        
        // Meminta pengguna untuk memasukkan lebar
        System.out.print("Inputkan lebar: ");
        int lebar = input.nextInt(); // Membaca nilai lebar dari input pengguna

        // Menghitung luas persegi panjang
        int luas = panjang * lebar;

        // Menampilkan hasil luas
        System.out.println("Luas dari persegi panjang adalah: ");
        System.out.println("Luas persegi panjang " + luas);     
    }
}