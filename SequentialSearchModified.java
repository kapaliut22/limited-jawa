import java.util.Scanner;

public class SequentialSearchModified {

    public static void main(String[] args) {
        // Inisialisasi array dengan data yang diberikan
        int[] data = {5, 6, 9, 2, 8, 1, 7};

        // Input dari pengguna untuk kunci yang ingin dicari
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nilai kunci yang ingin dicari: ");
        int key = scanner.nextInt();

        // Melakukan pencarian menggunakan algoritma sequential search
        int index = sequentialSearch(data, key);

        // Menampilkan hasil pencarian
        if (index != -1) {
            System.out.println("Nilai " + key + " ditemukan di indeks: " + index);
        } else {
            System.out.println("Nilai " + key + " tidak ditemukan dalam array.");
        }
    }

    // Metode untuk melakukan pencarian secara sequential
    public static int sequentialSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // Mengembalikan indeks jika ditemukan
            }
        }
        return -1; // Mengembalikan -1 jika tidak ditemukan
    }
}