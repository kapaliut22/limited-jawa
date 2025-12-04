import java.util.Scanner;

public class p {
    public static void main(String[] args) {
        //perintah input untuk mengakses file
        Scanner input = new Scanner(System.in);
        //perintah untuk menampilkan output dalam satu baris karena dia menggunakan print
        System.out.print("Inputkan Nama : ");

        //perintah input untuk mengakses file dengan tipe data String
        String nama = input.nextLine();
        ///perintah untuk menampilkan output dalam satu baris karena dia menggunakan print
        System.out.print("Inputkan Umur :");
 
        //perintah input untuk mengakses file dengan tipe data integer
        int Umur = input.nextInt();
        //perintah untuk menampilkan output nama,angka,desimal
        System.out.println("\n====== Output ======");
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + Umur);
    }

}
