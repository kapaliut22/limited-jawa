import java.io.*;

/**
 * penentuanmerk
 */
public class penentuanmerk_1 {

    // Fungsi utama yang akan dijalankan saat program dieksekusi
    public static void main(String[] args) throws IOException {
        // Membuat objek BufferedReader untuk membaca input dari pengguna
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        // Menampilkan pertanyaan untuk input merk
        System.err.print("Merk apa : ");
        String merk = input.readLine(); // Membaca input merk

        int ukuran = 0; // Inisialisasi variabel ukuran
        int harga = 0;  // Inisialisasi variabel harga

        // Mengecek merk yang diinput
        if (merk.equals("ABC")) {
            // Jika merk adalah ABC, minta ukuran
            System.out.print("Ukurannya apa : ");
            ukuran = Integer.parseInt(input.readLine()); // Membaca ukuran

            // Menentukan harga berdasarkan ukuran
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 160000; // Harga untuk ukuran 26-30
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 180000; // Harga untuk ukuran 31-34
            }

            // Menampilkan hasil
            System.out.println("Merk " + merk);
            System.out.println("Ukuran " + ukuran);
            System.out.println("Harga : Rp." + harga);

        } else if (merk.equals("DEF")) {
            // Jika merk adalah DEF, minta ukuran
            System.out.print("Ukurannya apa : ");
            ukuran = Integer.parseInt(input.readLine()); // Membaca ukuran

            // Menentukan harga berdasarkan ukuran
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 210000; // Harga untuk ukuran 26-30
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 220000; // Harga untuk ukuran 31-34
            }

            // Menampilkan hasil
            System.out.println("Merk " + merk);
            System.out.println("Ukuran " + ukuran);
            System.out.println("Harga : Rp." + harga);
        }
    }
}
