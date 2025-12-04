import java.util.Scanner;

public class OperatorString_1 {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input
        Scanner scanner = new Scanner(System.in);

        // Meminta pengguna untuk memasukkan sebuah kalimat
        System.out.print("Masukkan kalimat: ");
        String kalimat = scanner.nextLine(); // Membaca input kalimat dari pengguna

        // Menghitung panjang kalimat
        int panjangKalimat = kalimat.length(); // Mendapatkan panjang string

        // Menentukan kategori berdasarkan panjang kalimat
        if (panjangKalimat < 10) {
            System.out.println("Panjang kalimat: " + panjangKalimat);
            System.out.println("Kategori: LOW");
        } else if (panjangKalimat >= 10 && panjangKalimat < 50) {
            System.out.println("Panjang kalimat: " + panjangKalimat);
            System.out.println("Kategori: MEDIUM");
        } else {
            System.out.println("Panjang kalimat: " + panjangKalimat);
            System.out.println("Kategori: HIGH");
        }
    }
}
