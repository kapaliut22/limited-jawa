import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class PerulanganBersarang_9 { // Deklarasi kelas publik dengan nama PerulanganBersarang_9
    public static void main(String[] args) { // Metode utama yang menjadi titik masuk program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.print("Input: "); // Meminta pengguna untuk memasukkan nilai
        int tinggi = input.nextInt(); // Membaca input tinggi segitiga dari pengguna
        
        System.out.println("Output: "); // Mencetak judul output
        // Looping untuk baris 1 hingga tinggi
        for (int i = 1; i <= tinggi; i++) {
            // Looping untuk mencetak spasi di sebelah kiri
            for (int j = i; j <= tinggi - 1; j++) {
                System.out.print(" "); // Mencetak spasi untuk meratakan segitiga
            }
            // Looping untuk mencetak bintang
            for (int k = 1; k <= (i * 2) - 1; k++) {
                System.out.print("*"); // Mencetak bintang
            }
            System.out.println(); // Pindah ke baris baru setelah selesai mencetak bintang
        } // Akhir dari looping luar
    }
}