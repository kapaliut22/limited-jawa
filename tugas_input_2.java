// Mengimpor kelas Console untuk mendapatkan input dari konsol
import java.io.Console;

// Mendeklarasikan kelas tugas_input_2
public class tugas_input_2 {
    // Metode utama yang dijalankan saat program dieksekusi
    public static void main(String[] args) {
        // Mendapatkan objek Console untuk membaca input dari konsol
        Console input = System.console();

        // Meminta pengguna untuk memasukkan jenis kelamin
        System.out.print("Inputkan Jenis kelamin: ");
        String Jeniskelamin = input.readLine();

        // Meminta pengguna untuk memasukkan nomor sepatu dan mengonversinya menjadi integer
        System.out.print("Inputkan Nomor sepatu: ");
        int Nomersepatu = Integer.parseInt(input.readLine());

        // Meminta pengguna untuk memasukkan status menikah dan mengonversinya menjadi boolean
        System.out.print("Inputkan Sudah menikah: ");
        boolean Sudahmenikah = Boolean.parseBoolean(input.readLine());

        // Menampilkan output informasi yang diinputkan
        System.out.println("\n========== Output ==========");
        System.out.println("Jenis kelamin\t: " + Jeniskelamin);
        System.out.println("Nomor sepatu\t: " + Nomersepatu);
        System.out.println("Sudah menikah\t: " + Sudahmenikah);
    }
}
