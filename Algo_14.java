import java.util.Arrays; // Mengimpor kelas Arrays untuk operasi array
import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Algo_14 { // Mendefinisikan kelas Algo_14
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        // Inisialisasi array data angka
        int[] data = {85, 30, 55, 80, 100, 65, 35, 20, 70, 65, 10, 40, 82, 90}; // Mendefinisikan array dengan beberapa nilai integer

        // Mengurutkan array sebelum melakukan pencarian
        Arrays.sort(data); // Mengurutkan array menggunakan metode sort dari kelas Arrays
        
        // Menampilkan array yang telah diurutkan
        System.out.println("Array yang telah diurutkan: " + Arrays.toString(data)); // Menampilkan array setelah diurutkan

        // Input dari pengguna untuk angka yang ingin dicari
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.print("Masukkan angka yang ingin dicari: "); // Meminta pengguna memasukkan angka yang ingin dicari
        int key = scanner.nextInt(); // Membaca nilai kunci yang dimasukkan pengguna

        // Melakukan pencarian menggunakan metode binary search
        int index = binarySearch(data, key); // Memanggil metode pencarian

        // Menampilkan hasil pencarian
        if (index != -1) { // Jika indeks tidak sama dengan -1, berarti nilai ditemukan
            System.out.println("Angka " + key + " ditemukan di indeks: " + index); // Menampilkan indeks
        } else {
            System.out.println("Angka " + key + " tidak ditemukan dalam array."); // Menampilkan pesan jika tidak ditemukan
        }
    }

    // Metode untuk melakukan pencarian secara binary
    public static int binarySearch(int[] arr, int key) { // Mendefinisikan metode untuk pencarian binary
        int left = 0; // Indeks awal
        int right = arr.length - 1; // Indeks akhir

        while (left <= right) { // Selama batas kiri tidak melebihi batas kanan
            int mid = left + (right - left) / 2; // Menghindari overflow

            // Cek apakah key ada di mid
            if (arr[mid] == key) {
                return mid; // Mengembalikan indeks jika ditemukan
            }

            // Jika key lebih besar, maka abaikan bagian kiri
            if (arr[mid] < key) {
                left = mid + 1; // Memperbarui batas kiri
            } else {
                // Jika key lebih kecil, maka abaikan bagian kanan
                right = mid - 1; // Memperbarui batas kanan
            }
        }
        return -1; // Mengembalikan -1 jika tidak ditemukan
    }
}