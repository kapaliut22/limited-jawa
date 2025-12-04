import java.util.Scanner;

public class Pangkat {
    // Metode rekursif untuk menghitung pangkat
    public static double hitungPangkat(double angka, int pangkat) {
        // Kasus dasar: jika pangkat adalah 0, hasilnya 1
        if (pangkat == 0) {
            return 1;
        }
        // Kasus negatif: jika pangkat negatif, gunakan invers
        else if (pangkat < 0) {
            return 1 / hitungPangkat(angka, -pangkat);
        }
        // Kasus rekursif: kalikan angka dengan hasil pangkat dari (pangkat - 1)
        else {
            return angka * hitungPangkat(angka, pangkat - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan angka yang akan dipangkatkan: ");
        double angka = scanner.nextDouble();
        System.out.print("Masukkan pangkat: ");
        int pangkat = scanner.nextInt();

        // Menghitung pangkat menggunakan metode rekursif
        double hasil = hitungPangkat(angka, pangkat);

        // Menampilkan hasil
        System.out.println(angka + " dipangkatkan " + pangkat + " adalah: " + hasil);
    }
}

