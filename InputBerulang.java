import java.util.Scanner;

public class InputBerulang {
    public static void main(String[] args) {
        // Membuat scanner untuk input dari user
        Scanner input = new Scanner(System.in);
        
        // Variabel untuk menampung input pengguna
        int angka;
        
        // Menggunakan loop while untuk menerima input berulang
        while (true) {
            // Meminta input dari pengguna
            System.out.print("Masukkan angka: ");
            angka = input.nextInt();
            
            // Cek apakah input adalah 0, jika iya berhenti
            if (angka == 0) {
                System.out.println("Program selesai.");
                break;  // Keluar dari loop jika angka 0
            }
            
            // Jika angka bukan 0, cetak angka yang dimasukkan
            System.out.println("Angka yang Anda masukkan: " + angka);
        }

    }
        
}

