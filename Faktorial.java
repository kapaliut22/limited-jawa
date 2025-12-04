import java.util.Scanner;

public class Faktorial {
    // Metode rekursif untuk menghitung faktorial
    public static long faktorial(int n) {
        // Kasus dasar: faktorial dari 0 dan 1 adalah 1
        if (n == 0 || n == 1) {
            return 1;
        }
        // Kasus rekursif: n * faktorial dari (n - 1)
        else {
            return n * faktorial(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan angka untuk menghitung faktorial: ");
        int angka = scanner.nextInt();

        // Memastikan angka tidak negatif
        if (angka < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk angka negatif.");
        } else {
            // Menghitung faktorial menggunakan metode rekursif
            long hasil = faktorial(angka);

            // Menampilkan hasil
            System.out.println("Faktorial dari " + angka + " adalah: " + hasil);
        }
    }
}
