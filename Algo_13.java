import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Algo_13 { // Mendefinisikan kelas Algo_13
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        // Contoh array data
        int[] data = {5, 6, 9, 2, 8, 1, 7}; // Mendefinisikan array dengan beberapa nilai integer

        // Input dari pengguna untuk kunci yang ingin dicari
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.print("Masukkan nilai kunci yang ingin dicari: "); // Meminta pengguna memasukkan nilai kunci
        int key = scanner.nextInt(); // Membaca nilai kunci yang dimasukkan pengguna

        // Melakukan pencarian menggunakan metode sequential search
        int index = sequentialSearch(data, key); // Memanggil metode pencarian

        // Menampilkan hasil pencarian
        if (index != -1) { // Jika indeks tidak sama dengan -1, berarti nilai ditemukan
            System.out.println("Nilai " + key + " ditemukan di indeks: " + index); // Menampilkan indeks
        } else {
            System.out.println("Nilai " + key + " tidak ditemukan dalam array."); // Menampilkan pesan jika tidak ditemukan
        }
    }

    // Metode untuk melakukan pencarian secara sequential
    public static int sequentialSearch(int[] arr, int key) { // Mendefinisikan metode untuk pencarian sequential
        for (int i = 0; i < arr.length; i++) { // Loop untuk setiap elemen dalam array
            if (arr[i] == key) { // Membandingkan elemen dengan kunci
                return i; // Mengembalikan indeks jika ditemukan
            }
        }
        return -1; // Mengembalikan -1 jika tidak ditemukan
    }
}