// Mengimpor library Scanner dari Java untuk mengambil input dari pengguna
import java.util.Scanner;

public class tukarnilai1Scanner {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Meminta pengguna memasukkan nilai untuk variabel A
        System.out.print("Masukkan nilai A : ");
        int A = input.nextInt(); // Membaca nilai integer yang dimasukkan ke variabel A

        // Meminta pengguna memasukkan nilai untuk variabel B
        System.out.print("Masukkan nilai B : ");
        int B = input.nextInt(); // Membaca nilai integer yang dimasukkan ke variabel B

        // Menukar nilai antara A dan B tanpa menggunakan variabel tambahan
        A = A + B; // Langkah 1: Menambahkan nilai A dan B, hasilnya disimpan di A
        B = A - B; // Langkah 2: Mengurangi A dengan B, hasilnya disimpan di B (nilai awal A)
        A = A - B; // Langkah 3: Mengurangi A dengan B, hasilnya disimpan di A (nilai awal B)

        // Menampilkan hasil setelah pertukaran nilai
        System.out.println("\nOutput:");
        System.out.println("Nilai A : " + A); // Menampilkan nilai akhir A setelah pertukaran
        System.out.println("Nilai B : " + B); // Menampilkan nilai akhir B setelah pertukaran
    }
}
