import java.util.Scanner;

public class OperatorString_2 {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input
        Scanner scanner = new Scanner(System.in);

        // Meminta pengguna untuk memasukkan jumlah karakter yang ditulis
        System.out.print("Masukkan jumlah kalimat: ");
        int jumlahKalimat = scanner.nextInt(); // Membaca input jumlah karakter dari pengguna

        // Variabel untuk menyimpan gaji
        int gaji = 0;

        // Menghitung gaji berdasarkan jumlah karakter
        if (jumlahKalimat >= 100) {
            // Setiap 100 karakter mendapatkan Rp. 10.000
            gaji = (jumlahKalimat / 100) * 10000; // Menghitung gaji berdasarkan kelipatan 100
        } else if (jumlahKalimat >= 50) {
            // Kurang dari 100 dan lebih dari sama dengan 50 karakter
            gaji = 5000; // Mendapatkan Rp. 5000
        } else if (jumlahKalimat >= 0) {
            // Kurang dari 50 karakter
            gaji = 2000; // Mendapatkan Rp. 2000
        } else {
            System.out.println("Jumlah karakter tidak valid.");
            return; // Keluar dari program jika input tidak valid
        }

        // Menambahkan bonus jika jumlah karakter lebih dari 1000
        if (jumlahKalimat > 1000) {
            gaji += gaji * 0.10; // Menambahkan 10% dari gaji sebagai bonus
        }

        // Menampilkan hasil perhitungan gaji
        System.out.println("Gaji Penulis: Rp. " + gaji);

    }
}

