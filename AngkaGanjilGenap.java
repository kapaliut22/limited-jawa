import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class AngkaGanjilGenap { // Mendefinisikan kelas AngkaGanjilGenap
    public static void main(String[] args) { // Metode utama yang dijalankan saat program dieksekusi
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna

        System.out.print("Inputkan Angka Pertama : "); // Meminta pengguna untuk memasukkan angka pertama
        int angka1 = input.nextInt();// Membaca angka pertama dari input

        System.out.print("Inputkan Angka Kedua   : "); // Meminta pengguna untuk memasukkan angka kedua
        int angka2 = input.nextInt(); // Membaca angka kedua dari input

        // Memeriksa apakah angka pertama genap atau ganjil
        if (angka1 % 2 == 0) {
            System.out.println("Angka Pertama : " + angka1 + " Adalah BILANGAN GENAP"); // Menampilkan jika genap
        } else {
            System.out.println("Angka Pertama : " + angka1 + " Adalah BILANGAN GANJIL"); // Menampilkan jika ganjil
        }

        // Memeriksa apakah angka kedua genap atau ganjil
        if (angka2 % 2 == 0) 
            System.out.println("Angka Kedua : " + angka2 + " Adalah BILANGAN GENAP"); // Menampilkan jika genap
         else {
            System.out.println("Angka Kedua : " + angka2 + " Adalah BILANGAN GANJIL"); // Menampilkan jika ganjil
        }
    }
}

