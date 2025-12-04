import java.io.Console;

public class p_3 {
    public static void main(String[] args) {
        //perintah input untuk mengakses file
        Console input = System.console();
        // System.out.print adalh sebuah perintah untuk menghasilkan output dalam satu baris
        System.out.print("Inputkan nama: ");
        //perintah dalam bahasa pemrograman Java untuk membaca input pengguna dari konsol dan menyimpannya dalam variabel nama bertipe String
        //readLine() digunakan untuk membaca satu baris penuh teks yang diinputkan oleh pengguna.
        String nama = input.readLine();
        
        //System.out.println adalah sebuah perintah untuk menghasilkan output dalam garis baru.
        System.out.print("Inputkan Usia: ");
        //perintah dalam bahasa pemrograman Java untuk membaca input pengguna dari konsol dan menyimpannya dalam variabel nama bertipe double
        //readLine() digunakan untuk membaca satu baris penuh teks yang diinputkan oleh pengguna.
        int TahunLahir = Integer.parseInt(input.readLine());

        //perintah untuk menampilkan output nama,angka,dan angka desimal
        System.out.println("n====== Otput ======");
        System.out.println("Nama: " + nama);
        System.out.println("Usia: " + TahunLahir);

        
    }
}
