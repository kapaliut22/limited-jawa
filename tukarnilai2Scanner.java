// Mengimpor kelas Scanner untuk menerima input dari pengguna
import java.util.Scanner;

public class tukarnilai2Scanner {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari sistem (keyboard)
        Scanner input = new Scanner(System.in);

        // Meminta pengguna untuk memasukkan nilai A
        System.out.print("Masukkan nilai A: ");
        // Membaca nilai integer yang dimasukkan oleh pengguna untuk variabel A
        int A = input.nextInt();

        // Meminta pengguna untuk memasukkan nilai B
        System.out.print("Masukkan nilai B: ");
        // Membaca nilai integer yang dimasukkan oleh pengguna untuk variabel B
        int B = input.nextInt();

        // Meminta pengguna untuk memasukkan nilai C
        System.out.print("Masukkan nilai C: ");
        // Membaca nilai integer yang dimasukkan oleh pengguna untuk variabel C
        int C = input.nextInt();

        // Menukar nilai A dan C tanpa menggunakan variabel tambahan
        A = A + C; // Langkah 1: Menambahkan nilai A dan C, hasilnya disimpan di A
        C = A - C; // Langkah 2: Mengurangi A dengan C, hasilnya disimpan di C (nilai awal A)
        A = A - C; // Langkah 3: Mengurangi A dengan C, hasilnya disimpan di A (nilai awal C)

        // Menampilkan hasil setelah pertukaran nilai
        System.out.println("\nOutput:");
        System.out.println("A = " + A); // Menampilkan nilai akhir A setelah pertukaran
        System.out.println("B = " + B); // Menampilkan nilai B yang tidak berubah
        System.out.println("C = " + C); // Menampilkan nilai akhir C setelah pertukaran
    }
}
