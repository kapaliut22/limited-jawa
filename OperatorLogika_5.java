// Mengimpor kelas Scanner dari paket java.util untuk membaca input pengguna
import java.util.Scanner;

public class OperatorLogika_5 {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari pengguna
        Scanner input = new Scanner(System.in);

        // Menampilkan pesan untuk meminta pengguna memasukkan NIS
        System.out.print("Inputkan NIS: ");
        // Membaca input NIS dari pengguna dan menyimpannya dalam variabel nis
        int nis = input.nextInt();

        // Mengevaluasi apakah NIS yang dimasukkan adalah salah satu dari nilai yang ditentukan
        boolean luluskah = (nis == 1001) || (nis == 1002) || (nis == 1003) || (nis == 1004);
        // Menampilkan hasil apakah siswa tersebut luluskah berdasarkan NIS yang dimasukkan
        System.out.println("Luluskah: " + luluskah);
    }
}
