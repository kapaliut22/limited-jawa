// Mengimpor kelas BufferedReader dan InputStreamReader untuk mengambil input dari pengguna
import java.io.*;

public class tukarnilai2buffereader {
    public static void main(String[] args) throws IOException {
        // Membuat objek BufferedReader untuk membaca input dari sistem (keyboard)
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        // Meminta pengguna untuk memasukkan nilai A melalui BufferedReader
        System.out.print("Masukkan nilai A: ");
        // Membaca input dari pengguna dan mengonversinya menjadi integer menggunakan Integer.parseInt()
        int A = Integer.parseInt(input.readLine());

        // Meminta pengguna untuk memasukkan nilai B melalui BufferedReader
        System.out.print("Masukkan nilai B: ");
        // Membaca input dari pengguna dan mengonversinya menjadi integer menggunakan Integer.parseInt()
        int B = Integer.parseInt(input.readLine());

        // Meminta pengguna untuk memasukkan nilai C melalui BufferedReader
        System.out.print("Masukkan nilai C: ");
        // Membaca input dari pengguna dan mengonversinya menjadi integer menggunakan Integer.parseInt()
        int C = Integer.parseInt(input.readLine());

        // Menukar nilai A dan C tanpa menggunakan variabel tambahan
        A = A + C; // Langkah 1: Menambahkan nilai A dan C, hasilnya disimpan di A
        C = A - C; // Langkah 2: Mengurangi A dengan C, hasilnya disimpan di C (nilai awal A)
        A = A - C; // Langkah 3: Mengurangi A dengan C, hasilnya disimpan di A (nilai awal C)

        // Menampilkan hasil setelah pertukaran nilai di console
        System.out.println("\nNilai setelah ditukar:");
        System.out.println("A = " + A); // Menampilkan nilai akhir A setelah pertukaran
        System.out.println("B = " + B); // Nilai B tetap tidak berubah, jadi langsung ditampilkan
        System.out.println("C = " + C); // Menampilkan nilai akhir C setelah pertukaran
    }
}
