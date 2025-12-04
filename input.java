//perintah dalam bahasa pemrograman Java yang digunakan untuk mengimpor kelas Scanner dari pustaka java.util
//sehingga cara import class ini dengan cara:
import java.util.Scanner;
public class input {
    public static void main(String[] args) {

        //perintah input untuk mengakses file
        Scanner input = new Scanner(System.in);
        //perintah untuk menampilkan output dalam satu baris karena dia menggunakan print
        System.out.print("Inputkan Nama : ");

        //perintah input untuk mengakses file dengan tipe data String
        String nama = input.nextLine();
        ///perintah untuk menampilkan output dalam satu baris karena dia menggunakan print
        System.out.print("Inputkan Angka :");
 
        //perintah input untuk mengakses file dengan tipe data integer
        int angka = input.nextInt();
        //perintah untuk menampilkan output dalam satu baris karena dia menggunakan print
        System.out.print("Inputkan Angka Desimal :");

        //perintah input untuk mengakses file dengan tipe data double
        double desimal = input.nextDouble();
        //perintah untuk menampilkan output nama,angka,desimal
        System.out.println("\n====== Output ======");
        System.out.println("Nama : " + nama);
        System.out.println("Angka : " + angka);
        System.out.println("Desimal : " + desimal);
    }
    
}
