import java.util.Scanner;

public class tugasarray_6 {
    public static void main(String[] args) {// Metode utama yang merupakan titik masuk program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna

        System.out.print("Inputkan jumlah angka: "); // Mencetak pesan untuk meminta pengguna memasukkan jumlah angka
        int n = input.nextInt(); // Membaca input jumlah angka yang dimasukkan pengguna dan menyimpannya dalam variabel n

        int angka[] = new int[n]; // Membuat array bertipe int dengan ukuran n untuk menyimpan angka yang dimasukkan

        // Loop untuk meminta pengguna memasukkan angka ke dalam array
        for(int i = 0; i < angka.length; i++) { // Mengulangi sebanyak jumlah elemen dalam array
            System.out.print("inputkan angka ke_" + (i + 1) + " = "); // Mencetak pesan untuk meminta input angka ke-i
            angka[i] = input.nextInt(); // Membaca angka yang dimasukkan pengguna dan menyimpannya di posisi i dalam array
        }

        int max = 0; 
        for(int i = 0; i < angka.length; i++) {
           if (angka[i] > max);
           max = angka[i]; 
        }

      
        System.out.println("\n maka angka terbesarnya adalah: " + max); // Menampilkan angka terbesar
    }
}


