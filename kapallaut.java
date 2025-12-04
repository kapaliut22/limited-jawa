//perintah dalam bahasa pemrograman Java yang digunakan untuk mengimpor kelas Scanner dari pustaka java.util
import java.util.Scanner;

public class kapallaut {
    public static void main(String[] args) {
        //perintah input untuk mengakses file dengan tipe data String
         Scanner input = new Scanner(System.in);
         //perintah untuk menampilkan output yang ada didalam kurung ("..")
         System.out.print("Inputkan Angka Pertama: ");
         //perintah input untuk mengakses file dengan tipe data integer
         //nextInt() dari kelas Scanner digunakan untuk membaca input dari pengguna dan mengonversinya menjadi tipe data int.
         int angka1 = input.nextInt();
         //perintah untuk menampilkan tulisan yang ada disepasang double quotes("...")
         System.out.print("Inputkan Angka Kedua: ");
         int angka2 = input.nextInt();

        //if: dimana sebuah pemograman hanya menjalankan perintah benar yang ada di dalam if.
        if (angka1 > angka2) {
            System.out.println("Angka pertama: " + angka1 + "Lebih besar dari angka kedua: " + angka2);
        //else perintah untuk menjalankan statement yang salah yang ada didalam else
        } else {
            System.out.println("Angka kedua: " + angka2 + " Lebih besar dari angka pertama: " + angka1);

        }
    }
}
        
        