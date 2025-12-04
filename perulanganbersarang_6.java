import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class perulanganbersarang_6 { // Mendefinisikan kelas dengan nama perulanganbersarang_6
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        System.out.print("Input: "); // Meminta pengguna untuk memasukkan nilai n
        int n = input.nextInt(); // Membaca input dari pengguna dan menyimpannya ke variabel n

        System.out.println("Output: "); // Menampilkan header untuk output
        // Loop pertama untuk kontrol baris
        for (int i = 1; i <= n; i++){ 
            // Loop kedua untuk kontrol kolom
            for (int j = 1; j <= n; j++){ 
                // Memeriksa kondisi untuk mencetak bintang
                if (i == 1 ||  i == n || j == 1 || j == n || i == j || j + i == n + 1 ) {
                    System.out.print("* "); // Mencetak bintang jika kondisi terpenuhi
                } else {
                    System.out.print("  "); // Mencetak spasi jika kondisi tidak terpenuhi
                } 
            }
            System.out.println(); // Pindah ke baris berikutnya setelah mencetak kolom
        }
    }
}
