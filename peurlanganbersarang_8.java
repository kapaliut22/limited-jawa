import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class peurlanganbersarang_8 { // Mendefinisikan kelas dengan nama peurlanganbersarang_8
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        System.out.print("Input: "); // Meminta pengguna memasukkan nilai
        int n = input.nextInt(); // Membaca nilai integer yang dimasukkan pengguna dan menyimpannya dalam variabel n

        System.out.println("Output: "); // Menampilkan judul untuk output
        // Loop untuk mencetak bintang membentuk segitiga
        for (int i = 1; i <= n; i++) { // Loop dari 1 hingga n (jumlah baris)
            for (int j = 1; j <= i; j++) { // Loop untuk mencetak bintang sebanyak i kali pada setiap baris
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
            }
            System.out.println(); // Pindah ke baris berikutnya setelah mencetak bintang pada baris ini
        }
    }
}
