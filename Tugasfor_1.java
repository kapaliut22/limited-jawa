import java.util.Scanner;

public class Tugasfor_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Membuat objek Scanner

        // Meminta pengguna memasukkan angka
        System.out.print("Masukkan sebuah angka: ");
        int angka = input.nextInt(); // Membaca angka yang dimasukkan pengguna

        // Menampilkan angka yang dimasukkan
        System.out.println("Anda telah memasukkan angka: " + angka);

        input.close(); // Menutup objek Scanner
    }
}
