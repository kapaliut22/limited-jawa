import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class PerulanganBersarang_5 { // Deklarasi kelas publik dengan nama PerulanganBersarang_5
    public static void main(String[] args) { // Metode utama yang menjadi titik masuk program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.print("Input: "); // Meminta pengguna untuk memasukkan nilai
        int n = input.nextInt(); // Membaca input nilai dari pengguna
        
        System.out.println("Output: "); // Mencetak judul output
        // Looping untuk baris 1 hingga n
        for (int i = 1; i <= n; i++) { 
            // Looping untuk kolom 1 hingga n
            for (int j = 1; j <= n; j++) { 
                // Memeriksa apakah berada di batas luar persegi
                    System.out.print("* "); 
                    System.out.print("  ");// Mencetak bintang jika di batas luar
            }
            System.out.println(); // Pindah ke baris baru setelah setiap baris selesai dicetak
        } // Akhir dari looping luar
    }
}