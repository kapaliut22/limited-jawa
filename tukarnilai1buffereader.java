// Mengimpor kelas-kelas yang diperlukan untuk input dan output
import java.io.*;

// Mendefinisikan kelas utama dengan nama tukarnilai1buffereader
public class tukarnilai1buffereader {
    
    // Method utama yang dijalankan saat program dimulai
    public static void main(String[] args) throws IOException {
        
        // Membuat objek BufferedReader untuk membaca input dari user
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        // Menampilkan pesan untuk meminta nilai A dari user
        System.out.print("Masukkan nilai A: ");
        
        // Membaca input dari user, mengubahnya menjadi integer dan menyimpannya dalam variabel A
        int A = Integer.parseInt(input.readLine());

        // Menampilkan pesan untuk meminta nilai B dari user
        System.out.print("Masukkan nilai B: ");
        
        // Membaca input dari user, mengubahnya menjadi integer dan menyimpannya dalam variabel B
        int B = Integer.parseInt(input.readLine());

        // Melakukan operasi untuk menukar nilai A dan B tanpa menggunakan variabel sementara
        A = A + B;  // Menambahkan A dan B, hasilnya disimpan di A
        B = A - B;  // Mengurangi nilai A (yang sekarang berisi A + B) dengan B, hasilnya adalah nilai awal A
        A = A - B;  // Mengurangi nilai A (yang sekarang berisi A + B) dengan B (yang berisi nilai awal A), hasilnya adalah nilai awal B

        // Menampilkan hasil akhir setelah nilai A dan B ditukar
        System.out.println("\nOutput:");
        System.out.println("Nilai A: " + A);  // Menampilkan nilai A setelah ditukar
        System.out.println("Nilai B: " + B);  // Menampilkan nilai B setelah ditukar
    }
}
