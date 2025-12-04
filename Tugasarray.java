import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna

public class Tugasarray { // Mendefinisikan kelas publik bernama Tugasarray
    public static void main(String[] args) { // Metode utama yang merupakan titik masuk program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna

        System.out.print("Inputkan jumlah angka: "); // Mencetak pesan untuk meminta pengguna memasukkan jumlah angka
        int n = input.nextInt(); // Membaca input jumlah angka yang dimasukkan pengguna dan menyimpannya dalam variabel n

        int angka[] = new int[n]; // Membuat array bertipe int dengan ukuran n untuk menyimpan angka yang dimasukkan

        // Loop untuk meminta pengguna memasukkan angka ke dalam array
        for(int i = 0; i < angka.length; i++) { // Mengulangi sebanyak jumlah elemen dalam array
            System.out.print("inputkan angka ke_" + (i + 1) + " = "); // Mencetak pesan untuk meminta input angka ke-i
            angka[i] = input.nextInt(); // Membaca angka yang dimasukkan pengguna dan menyimpannya di posisi i dalam array
        }

        int total = 0; // Inisialisasi variabel total untuk menyimpan jumlah total angka
        // Loop untuk menghitung total dari semua angka dalam array
        for(int i = 0; i < angka.length; i++) { // Mengulangi sebanyak jumlah elemen dalam array
            total = total + angka[i]; // Menambahkan angka pada posisi i ke total
        }

        // Mencetak hasil total dari semua angka yang dimasukkan
        System.out.println("\n maka totalnya adalah: " + total); // Menampilkan total angka
    }
}