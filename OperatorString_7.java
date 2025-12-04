import java.util.Scanner;

public class OperatorString_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        // Mengambil input kalimat dari pengguna
        System.out.print("Masukkan kalimat: ");
        String kalimat = scanner.nextLine(); // Membaca kalimat yang dimasukkan pengguna

        // Mengganti kata-kata sesuai dengan ketentuan
        kalimat = kalimat.replace("hewan", "binatang"); // Mengganti "hewan" dengan "binatang"
        kalimat = kalimat.replace("tangkai", "pohon"); // Mengganti "tangkai" dengan "pohon"
        kalimat = kalimat.replace("tanaman", "tumbuhan"); // Mengganti "tanaman" dengan "tumbuhan"

        // Menampilkan hasil kalimat yang telah diganti
        System.out.println("\nKalimat setelah penggantian:");
        System.out.println(kalimat); // Menampilkan kalimat yang telah dimodifikasi
    }
}
