// Mengimpor kelas-kelas yang diperlukan untuk input/output
import java.io.*;

// Mendeklarasikan kelas tugas_input_1
public class tugas_input_1{

    // Metode utama yang dijalankan saat program dieksekusi
    public static void main(String[] args) throws IOException {
        // Membuat objek BufferedReader untuk membaca input dari konsol
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        // Meminta pengguna untuk memasukkan nama sekolah
        System.out.print("Inputkan nama Sekolah: ");
        String namaSekolah = input.readLine();

        // Meminta pengguna untuk memasukkan jarak rumah ke sekolah
        System.out.print("Inputkan Jarak rumah kesekolah: ");
        String Jarakrumahkesekolah = input.readLine();

        // Meminta pengguna untuk memasukkan kode plat nomor
        System.out.print("Inputkan Kode plat nomer: ");
        String Kodeplatnomer = input.readLine();

        // Meminta pengguna untuk memasukkan anak keberapa dan mengonversi hasil input menjadi integer
        System.out.print("Inputkan Anak keberapa: ");
        int anakkeberapa = Integer.parseInt(input.readLine());

        // Menampilkan output informasi yang diinputkan
        System.out.println("\n==================== Output =====================");
        System.out.println("Nama sekolah\t\t: " + namaSekolah);
        System.out.println("Jarak rumah kesekolah\t: " + Jarakrumahkesekolah);
        System.out.println("Kode plat nomer\t\t: " + Kodeplatnomer);
        System.out.println("Anak keberapa\t\t: " + anakkeberapa);
    }
}
