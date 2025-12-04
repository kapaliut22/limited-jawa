import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class TugasPercabangan_3 { // Mendefinisikan kelas dengan nama TugasPercabangan_3
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        System.out.print("Masukkan panjang sisi pertama: "); // Mencetak pesan untuk meminta pengguna memasukkan panjang sisi pertama
        int sisi1 = input.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel sisi1

        System.out.print("Masukkan panjang sisi kedua: "); // Mencetak pesan untuk meminta pengguna memasukkan panjang sisi kedua
        int sisi2 = input.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel sisi2

        System.out.print("Masukkan panjang sisi ketiga: "); // Mencetak pesan untuk meminta pengguna memasukkan panjang sisi ketiga
        int sisi3 = input.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel sisi3

        // Memeriksa apakah sisi-sisi dapat membentuk segitiga
        if (sisi1 + sisi2 > sisi3 && sisi1 + sisi3 > sisi2 && sisi2 + sisi3 > sisi1) {
            // Memeriksa jenis segitiga berdasarkan panjang sisinya
            if (sisi1 == sisi2 && sisi2 == sisi3) {
                System.out.println("Segitiga adalah segitiga sama sisi."); // Segitiga sama sisi jika semua sisinya sama
            } else if (sisi1 == sisi2 || sisi1 == sisi3 || sisi2 == sisi3) {
                System.out.println("Segitiga adalah segitiga sama kaki."); // Segitiga sama kaki jika dua sisi sama
            } else {
                System.out.println("Segitiga adalah segitiga sembarang."); // Segitiga sembarang jika semua sisi berbeda
            }
        } else {
            System.out.println("Sisi-sisi tersebut tidak dapat membentuk segitiga yang valid."); // Jika sisi tidak dapat membentuk segitiga
        }
    }
}
