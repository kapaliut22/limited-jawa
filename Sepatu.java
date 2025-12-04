import java.io.Console;

public class Sepatu {
    public static void main(String[] args) { // Metode utama yang dijalankan saat program dieksekusi
        Console input = System.console(); // Membuat objek Console untuk membaca input dari pengguna

        System.out.print("Inputkan Jenis Kelamin :"); // Meminta pengguna memasukkan jenis kelamin
        String jeniskelamin = input.readLine(); // Membaca jenis kelamin dari input

        System.out.print("Inputkan Nomor Sepatu :"); // Meminta pengguna memasukkan nomor sepatu
        int nomorsepatu = Integer.parseInt(input.readLine()); // Membaca nomor sepatu dan mengonversinya menjadi tipe integer

        System.out.print("Inputkan Sudah Menikah :"); // Meminta pengguna memasukkan status pernikahan
        boolean sudahmenikah = Boolean.parseBoolean(input.readLine()); // Membaca status pernikahan dan mengonversinya menjadi tipe boolean

        // Menampilkan output
        System.out.println("\n=======Output======="); // Mencetak header untuk output
        System.out.println("Jenis kelamin : " + jeniskelamin); // Mencetak jenis kelamin
        System.out.println("Nomor Sepatu  : " + nomorsepatu); // Mencetak nomor sepatu
        System.out.println("Sudah menikah : " + sudahmenikah); // Mencetak status pernikahan
    }
}
