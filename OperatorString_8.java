import java.util.Scanner;

public class OperatorString_8 {
    public static void main(String[] args) { // Metode utama yang dijalankan saat program dieksekusi
    Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

    // Mengambil input kalimat dari pengguna
    System.out.print("Masukkan kalimat: "); // Mencetak pesan untuk meminta pengguna memasukkan kalimat
    String kalimat = scanner.nextLine(); // Membaca kalimat yang dimasukkan pengguna dan menyimpannya dalam variabel kalimat

    // Mengganti kalimat sesuai dengan ketentuan
    String kalimat1 = "hummasoft technology malang"; // Kalimat yang harus diubah menjadi lowercase
    String kalimat2 = "KELAS INDUSTRI BERGENGSI DI INDONESIA"; // Kalimat yang harus diubah menjadi uppercase
    String kalimat3 = "HUMMASOFT"; // Kalimat yang sudah uppercase
    String kalimat4 = "sistem sekolah"; // Kalimat yang harus diubah menjadi lowercase
    String kalimat5 = "SISTEM SEKOLAH"; // Kalimat yang harus diubah menjadi uppercase

    // Mengubah format kalimat sesuai dengan instruksi
    kalimat1 = kalimat1.toLowerCase(); // Mengubah kalimat1 menjadi lowercase
    kalimat2 = kalimat2.toUpperCase(); // Mengubah kalimat2 menjadi uppercase
    kalimat3 = kalimat3.toUpperCase(); // Kalimat3 sudah dalam format uppercase, tidak ada perubahan
    kalimat4 = kalimat4.toLowerCase(); // Mengubah kalimat4 menjadi lowercase
    kalimat5 = kalimat5.toUpperCase(); // Kalimat5 sudah dalam format uppercase, tidak ada perubahan

    // Menampilkan hasil kalimat yang telah diubah
    System.out.println("\nHasil format kalimat:"); // Mencetak judul untuk hasil yang akan ditampilkan
    System.out.println(kalimat1); // Menampilkan kalimat1 yang telah diubah
    System.out.println(kalimat2); // Menampilkan kalimat2 yang telah diubah
    System.out.println(kalimat3); // Menampilkan kalimat3 yang sudah uppercase
    System.out.println(kalimat4); // Menampilkan kalimat4 yang telah diubah
    System.out.println(kalimat5); // Menampilkan kalimat5 yang sudah uppercase
    }
}
