import java.util.Scanner;

public class OperatorString_3 {
    public static void cekArray(String[] array) {
        boolean terisi = false; // Variabel untuk menandakan apakah ada elemen yang terisi
        
        // Menggunakan perulangan untuk memeriksa setiap elemen dalam array
        for (String elemen : array) {
            if (!elemen.isEmpty()) { // Mengecek apakah elemen tidak kosong
                terisi = true;
                break; // Jika ditemukan elemen terisi, keluar dari perulangan
            }
        }

        // Menampilkan hasil
        if (terisi) {
            System.out.println("Array terisi.");
        } else {
            System.out.println("Array tidak terisi.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Mengambil input jumlah elemen dari pengguna
        System.out.print("Masukkan jumlah elemen dalam array: ");
        int jumlahElemen = scanner.nextInt();
        scanner.nextLine(); // Membersihkan newline setelah nextInt

        String[] arrayInput = new String[jumlahElemen]; // Membuat array dengan jumlah elemen yang ditentukan
        
        // Mengambil input elemen dari pengguna
        for (int i = 0; i < jumlahElemen; i++) {
            System.out.print("Masukkan elemen ke-" + (i + 1) + ": ");
            arrayInput[i] = scanner.nextLine(); // Menambahkan elemen ke array
        }

        // Mengecek isi array
        cekArray(arrayInput);
        
    }
}

