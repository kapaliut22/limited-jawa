import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_2 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        System.out.print("Masukkan tinggi piramida terbalik (n): "); // Mencetak pesan untuk meminta pengguna memasukkan tinggi piramida
        int n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n

        System.out.println("Piramida Terbalik menggunakan FOR:"); // Mencetak judul untuk piramida terbalik menggunakan loop FOR
        for (int i = n; i >= 1; i--) { // Loop untuk mengatur baris, dimulai dari n hingga 1
            for (int j = 1; j <= i; j++) { // Loop untuk mencetak bintang pada setiap baris
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
            }
            System.out.println(); // Mencetak baris baru setelah setiap baris bintang
        }

        System.out.println("Piramida Terbalik menggunakan WHILE:"); // Mencetak judul untuk piramida terbalik menggunakan loop WHILE
        int i = n; // Menginisialisasi i dengan nilai n untuk digunakan dalam loop WHILE
        while (i >= 1) { // Loop WHILE untuk mengatur baris, dimulai dari n hingga 1
            int j = 1; // Menginisialisasi j untuk loop di dalamnya
            while (j <= i) { // Loop untuk mencetak bintang pada setiap baris
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
                j++; // Menaikkan nilai j
            }
            System.out.println(); // Mencetak baris baru setelah setiap baris bintang
            i--; // Mengurangi nilai i untuk melanjutkan ke baris berikutnya
        }

        System.out.println("Piramida Terbalik menggunakan DO WHILE:"); // Mencetak judul untuk piramida terbalik menggunakan loop DO WHILE
        i = n; // Menginisialisasi i dengan nilai n untuk digunakan dalam loop DO WHILE
        do {
            int j = 1; // Menginisialisasi j untuk loop di dalamnya
            do {
                System.out.print("* "); // Mencetak bintang diikuti dengan spasi
                j++; // Menaikkan nilai j
            } while (j <= i); // Mengulangi loop hingga j lebih besar dari i
            System.out.println(); // Mencetak baris baru setelah setiap baris bintang
            i--; // Mengurangi nilai i untuk melanjutkan ke baris berikutnya
        } while (i >= 1); // Mengulangi loop DO WHILE hingga i lebih besar dari atau sama dengan 1
    }
}
