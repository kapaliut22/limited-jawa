import java.util.Arrays; // Mengimpor kelas Arrays untuk operasi array
import java.util.Random; // Mengimpor kelas Random untuk menghasilkan angka acak
import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Algo_15 { // Mendefinisikan kelas Algo_15
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        // Menghasilkan array acak dengan jumlah elemen yang variatif
        int size = getRandomArraySize(); // Mendapatkan ukuran array acak
        int[] data = generateRandomArray(size); // Menghasilkan array acak berdasarkan ukuran

        // Menampilkan array yang dihasilkan
        System.out.println("Array yang dihasilkan: " + Arrays.toString(data)); // Menampilkan array acak

        // Mengurutkan array sebelum melakukan pencarian
        Arrays.sort(data); // Mengurutkan array menggunakan metode sort dari kelas Arrays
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

    // Metode untuk menghasilkan ukuran array acak
    public static int getRandomArraySize() { // Mendefinisikan metode untuk mendapatkan ukuran array acak
        Random random = new Random(); // Membuat objek Random
        return random.nextInt(10) + 5; // Menghasilkan ukuran antara 5 hingga 14
    }

    // Metode untuk menghasilkan array acak
    public static int[] generateRandomArray(int size) { // Mendefinisikan metode untuk menghasilkan array acak
        Random random = new Random(); // Membuat objek Random
        int[] array = new int[size]; // Membuat array dengan ukuran yang ditentukan
        for (int i = 0; i < size; i++) { // Loop untuk mengisi array
            array[i] = random.nextInt(100); // Menghasilkan angka acak antara 0 hingga 99
        }
        return array; // Mengembalikan array yang dihasilkan
    }
}