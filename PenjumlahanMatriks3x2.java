// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas utama dengan nama PenjumlahanMatriks3x2
public class PenjumlahanMatriks3x2 {
    
    // Metode utama yang akan dieksekusi saat program dijalankan
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner scanner = new Scanner(System.in);

        // Mendefinisikan matriks A dan B dengan ukuran 3x2
        int[][] matriksA = new int[3][2]; // Matriks A
        int[][] matriksB = new int[3][2]; // Matriks B
        int[][] hasil = new int[3][2];    // Matriks untuk menyimpan hasil penjumlahan

        // Input untuk matriks A
        System.out.println("Masukkan nilai untuk Matriks A (3x2):");
        // Loop untuk mengisi matriks A
        for (int i = 0; i < 3; i++) { // Iterasi untuk setiap baris (0, 1, 2)
            for (int j = 0; j < 2; j++) { // Iterasi untuk setiap kolom (0, 1)
                // Meminta pengguna memasukkan nilai untuk elemen matriks A di posisi [i][j]
                System.out.print("Masukkan nilai untuk A[" + i + "][" + j + "]: ");
                matriksA[i][j] = scanner.nextInt(); // Menyimpan nilai yang dimasukkan ke dalam matriks A
            }
        }

        // Input untuk matriks B
        System.out.println("Masukkan nilai untuk Matriks B (3x2):");
        // Loop untuk mengisi matriks B
        for (int i = 0; i < 3; i++) { // Iterasi untuk setiap baris (0, 1, 2)
            for (int j = 0; j < 2; j++) { // Iterasi untuk setiap kolom (0, 1)
                // Meminta pengguna memasukkan nilai untuk elemen matriks B di posisi [i][j]
                System.out.print("Masukkan nilai untuk B[" + i + "][" + j + "]: ");
                matriksB[i][j] = scanner.nextInt(); // Menyimpan nilai yang dimasukkan ke dalam matriks B
            }
        }

        // Melakukan penjumlahan matriks
        // Loop untuk menjumlahkan elemen matriks A dan B
        for (int i = 0; i < 3; i++) { // Iterasi untuk setiap baris (0, 1, 2)
            for (int j = 0; j < 2; j++) { // Iterasi untuk setiap kolom (0, 1)
                // Menjumlahkan elemen matriks A dan B dan menyimpannya di matriks hasil
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }

        // Mencetak hasil penjumlahan matriks
        System.out.println("Hasil Penjumlahan Matriks A dan B:");
        // Loop untuk mencetak hasil penjumlahan
        for (int i = 0; i < 3; i++) { // Iterasi untuk setiap baris (0, 1, 2)
            for (int j = 0; j < 2; j++) { // Iterasi untuk setiap kolom (0, 1)
                // Mencetak elemen hasil penjumlahan
                System.out.print(hasil[i][j] + " ");
            }
            System.out.println(); // Pindah ke baris berikutnya setelah mencetak satu baris hasil
        }
    }
}