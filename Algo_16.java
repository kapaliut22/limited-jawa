import java.util.Arrays; // Mengimpor kelas Arrays untuk operasi array
import java.util.Random; // Mengimpor kelas Random untuk menghasilkan angka acak (tidak digunakan dalam kode ini)

public class Algo_16 { // Mendefinisikan kelas Algo_16
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        // Data yang akan dicari
        int[] data = {9, 6, 4, 3, 7, 1, 6, 10, 20, 61, 43, 80, 100, 54, 32, 36, 75, 81, 17, 19, 1020, 55, 57, 82, 84, 16, 21, 28, 99, 89, 87, 73, 74, 76, 78, 79, 83, 85}; // Array data

        // Angka yang ingin dicari
        int key = 55; // Anda bisa mengubah nilai ini sesuai kebutuhan

        // Mengukur waktu eksekusi Sequential Search
        long startTime = System.nanoTime(); // Mencatat waktu mulai
        int sequentialIndex = sequentialSearch(data, key); // Melakukan pencarian sequential
        long endTime = System.nanoTime(); // Mencatat waktu selesai
        long sequentialDuration = endTime - startTime; // Menghitung durasi

        // Mengukur waktu eksekusi Binary Search
        Arrays.sort(data); // Mengurutkan data untuk Binary Search
        startTime = System.nanoTime(); // Mencatat waktu mulai
        int binaryIndex = binarySearch(data, key); // Melakukan pencarian binary
        endTime = System.nanoTime(); // Mencatat waktu selesai
        long binaryDuration = endTime - startTime; // Menghitung durasi

        // Menampilkan hasil
        System.out.println("Hasil Pencarian:");
        System.out.println("Sequential Search: Indeks " + sequentialIndex + ", Waktu: " + sequentialDuration + " nanodetik");
        System.out.println("Binary Search: Indeks " + binaryIndex + ", Waktu: " + binaryDuration + " nanodetik");
    }

    // Metode untuk melakukan pencarian secara sequential
    public static int sequentialSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) { // Loop melalui setiap elemen dalam array
            if (arr[i] == key) { // Jika elemen sama dengan kunci
                return i; // Mengembalikan indeks jika ditemukan
            }
        }
        return -1; // Mengembalikan -1 jika tidak ditemukan
    }

    // Metode untuk melakukan pencarian secara binary
    public static int binarySearch(int[] arr, int key) {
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