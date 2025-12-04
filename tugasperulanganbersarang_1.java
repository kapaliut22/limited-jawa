import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_1 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_1
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        System.out.print("Masukkan tinggi segitiga (n): "); // Mencetak pesan untuk meminta pengguna memasukkan tinggi segitiga
        int n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n

        System.out.println("Segitiga Bintang menggunakan FOR:"); // Mencetak judul untuk segitiga bintang menggunakan loop FOR
        for (int i = 1; i <= n; i++) { // Loop untuk mengatur baris segitiga, dimulai dari 1 hingga n
            for (int j = 1; j <= i; j++) { // Loop untuk mencetak bintang pada setiap baris
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
            }
            System.out.println(); // Mencetak baris baru setelah setiap baris bintang
        }

        System.out.println("Segitiga Bintang menggunakan WHILE:"); // Mencetak judul untuk segitiga bintang menggunakan loop WHILE
        int i = 1; // Menginisialisasi i dengan 1 untuk digunakan dalam loop WHILE
        while (i <= n) { // Loop WHILE untuk mengatur baris segitiga, dimulai dari 1 hingga n
            int j = 1; // Menginisialisasi j untuk loop di dalamnya
            while (j <= i) { // Loop untuk mencetak bintang pada setiap baris
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
                j++; // Menaikkan nilai j
            }
            System.out.println(); // Mencetak baris baru setelah setiap baris bintang
            i++; // Menaikkan nilai i untuk melanjutkan ke baris berikutnya
        }

        System.out.println("Segitiga Bintang menggunakan DO WHILE:"); // Mencetak judul untuk segitiga bintang menggunakan loop DO WHILE
        i = 1; // Menginisialisasi kembali i dengan 1 untuk digunakan dalam loop DO WHILE
        do {
            int j = 1; // Menginisialisasi j untuk loop di dalamnya
            do {
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
                j++; // Menaikkan nilai j
            } while (j <= i); // Mengulangi loop hingga j lebih besar dari i
            System.out.println(); // Mencetak baris baru setelah setiap baris bintang
            i++; // Menaikkan nilai i untuk melanjutkan ke baris berikutnya
        } while (i <= n); // Mengulangi loop DO WHILE hingga i lebih besar dari n
    }
}
