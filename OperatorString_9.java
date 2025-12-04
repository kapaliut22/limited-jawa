import java.util.Scanner;

public class OperatorString_9 {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        // Mengambil input kalimat dari pengguna
        System.out.print("Masukkan kalimat: ");
        String kalimat = scanner.nextLine(); // Membaca kalimat yang dimasukkan pengguna

        // Memisahkan kalimat berdasarkan spasi
        String[] kataArray = kalimat.split(" "); // Memisahkan kalimat menjadi array kata berdasarkan spasi

        System.out.println("\nHasil pemisahan dan perubahan kata:");

        // Mengulangi setiap kata dalam array kataArray
        for (String kata : kataArray) {
            // Menghitung panjang kata
            int panjangKata = kata.length(); // Menghitung panjang kata

            // Mengubah kata menjadi huruf besar
            String kataHurufBesar = kata.toUpperCase(); // Mengubah kata menjadi huruf besar

            // Menampilkan hasil
            System.out.println("Kata: " + kata + " | Panjang: " + panjangKata + " | Huruf Besar: " + kataHurufBesar);
        }
    }
}
