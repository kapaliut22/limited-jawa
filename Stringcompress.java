import java.util.Scanner;

public class Stringcompress {
    public static void main(String[] args) {
        // Membuat Scanner untuk menerima input dari pengguna
        Scanner scanner = new Scanner(System.in);
        
        // Meminta pengguna untuk memasukkan string
        System.out.print("Masukkan string yang ingin dikompres: ");
        String input = scanner.nextLine();  // Membaca input pengguna
        
        // Memanggil fungsi untuk mengompres string
        compressString(input);
        
        // Menutup scanner
        scanner.close();
    }

    public static void compressString(String str) {
        // Mengecek apakah string kosong atau hanya satu karakter
        if (str == null || str.length() == 0) {
            System.out.println(str); // Tidak ada yang perlu dikompres
            return;
        }

        // Iterasi untuk setiap karakter dalam string
        int i = 0;
        while (i < str.length()) {
            // Ambil karakter saat ini
            char currentChar = str.charAt(i);
            // Menambahkan karakter ke hasil
            System.out.print(currentChar);

            // Pencocokan karakter berturut-turut
            int j = i + 1;
            while (j < str.length() && str.charAt(i) == str.charAt(j)) {
                j++;
            }

            // Jika pengulangan lebih dari 1, langsung cetak jumlah pengulangan
            if (j - i > 1) {
                System.out.print(j - i);  // Cetak jumlah pengulangan
            }

            // Pindah ke karakter berikutnya
            i = j;
        }
        
        System.out.println();  // Untuk membuat baris baru setelah mencetak string terkompresi
    }
}