//perintah dalam bahasa pemrograman Java yang digunakan untuk mengimpor kelas Scanner dari pustaka java.util
import java.util.Scanner;

public class Konversinilai {
    public static void main(String[] args) {
        //perintah input untuk mengakses file
        Scanner input = new Scanner(System.in);

        //System.out.print adalah perintah untuk menampilkan output yang ada di dalam kurung dalam satu baris
        System.out.print("Inputkan score angka : ");
        //int merupakan tipe data yang digunakan dalam bilangan bulat
        //score merupakan variable yang digunakan untuk menyimpan nilai integer
        //nextInt() merupakan kelas Scanner yang digunakan untuk membaca input dari pengguna dan mengonversinya menjadi tipe data int.
        int score = input.nextInt();
        //String merupakan type data untuk menyimpan teks
        //nilai huruf nerupakan varirabel yang digunakan untuk menyimpan text type data String
        String nilaihuruf;

        //if dimana sebuah pemograman hanya menjalankan perintah benar yang ada di dalam if.
        if (score >= 80 & score <= 100) {
            nilaihuruf = "A";

        //else if merupakan dua percabangan yaitu pada kondisi true dan false sehingga akan mengeluarkan output meskipun bernilai false
        }else if (score >= 71 & score <= 80) {
            //nilai huruf adalah nama variabel yang dipilih untuk menyimpan nilai string
            //B merupakan value yang akan disimpan didalam nilai variable
            nilaihuruf = "B";
        }else if (score >= 51 & score <= 70) {
            //nilai huruf adalah nama variabel yang dipilih untuk menyimpan nilai string
            //C merupakan value yang akan disimpan didalam nilai variable
            nilaihuruf = "c";
        }else if (score >= 20 & score <= 50) {
            //nilai huruf adalah nama variabel yang dipilih untuk menyimpan nilai string
            //D nilai huruf adalah nama variabel yang dipilih untuk menyimpan nilai string
            nilaihuruf = "D";
        }else{
            nilaihuruf = "E";
        }
 
        //perintah untuk menampilkan output yang ada didalam double quotes("....")
        System.out.println("Nilainya adalah " + nilaihuruf); 
    }
  }
    

