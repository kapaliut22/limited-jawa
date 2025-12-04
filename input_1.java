//perintah khusus untuk mengakses fitur / fungsional tertentu
import java.io.*;
/**
 * input_1
 */
public class input_1 {

    public static void main(String[] args) throws IOException {
        //perintah input untuk mengakses file
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //perintah untuk menampilkan sebuah tulisan di layar
        System.out.print("Inputkan nama: ");
        //String: tipe data untuk menyimpan teks atau kalimat yang mana nilainya dituliskan di antara sepasang double quotes("Zackly")
        String namaLengkap = "Zackly";
        //input.readLine(): membaca baris teks dari input standar dan mengembalikan string.
        String nama = input.readLine();
        //perintah untuk menampilkan sebuah tulisan di layar.
        System.out.print("Inputkan angka: ");
        int angka = Integer.parseInt(input.readLine());

        System.out.print("Inputkan angka desimal: ");
        //perintah dalam bahasa pemrograman Java untuk membaca input dari pengguna, mengonversinya menjadi nilai desimal bertipe double, dan menyimpannya ke dalam variabel desimal
        double desimal = Double.parseDouble(input.readLine());

        // menampilkan output
        System.out.println("\n=======Output=======");
        System.out.println("Nama: " + nama );
        System.out.println("Angka: " + angka );
        System.out.println("Desimal: " + desimal);
    }
}