import java.util.ArrayList;
import java.util.Scanner;

public class TugasArray_18 {
    public static void main(String[] args) {
        // Membuat ArrayList untuk menyimpan angka
        ArrayList<Integer> angkaList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Meminta pengguna untuk menentukan jumlah angka yang ingin diinput
        System.out.print("Berapa banyak angka yang ingin Anda inputkan? ");
        int jumlahAngka = scanner.nextInt();

        // Loop untuk menerima input angka dari pengguna
        for (int i = 0; i < jumlahAngka; i++) {
            System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
            int angka = scanner.nextInt(); // Membaca input angka dari pengguna
            angkaList.add(angka); // Menambahkan angka ke dalam ArrayList
        }

        // Menghitung total dan rata-rata
        int total = 0; // Variabel untuk menyimpan total angka
        for (int num : angkaList) {
            total += num; // Menjumlahkan semua angka
        }

        // Menghitung rata-rata
        double rataRata = (double) total / jumlahAngka; // Menghitung rata-rata

        // Menampilkan hasil
        System.out.println("Total angka: " + total);
        System.out.println("Rata-rata: " + rataRata);
    }
}

