import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class AngkaTerbesar { // Mendefinisikan kelas AngkaTerbesar
    public static void main(String[] args) { // Metode utama yang dijalankan saat program dieksekusi
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna

        System.out.print("Inputkan Angka Pertama : "); // Meminta pengguna untuk memasukkan angka pertama
        int angka1 = input.nextInt(); // Membaca angka pertama dari input

        System.out.print("Inputkan Angka Kedua   : "); // Meminta pengguna untuk memasukkan angka kedua
        int angka2 = input.nextInt(); // Membaca angka kedua dari input

        // Memeriksa dan membandingkan kedua angka
        if (angka1 > angka2) {
            System.out.println("Angka Pertama : " + angka1 + " Lebih besar dari angka kedua : " + angka2); // Menampilkan hasil jika angka pertama lebih besar
        } else {
            System.out.println("Angka Kedua : " + angka2 + " Lebih besar dari angka pertama : " + angka1); // Menampilkan hasil jika angka kedua lebih
        }
    }
}
