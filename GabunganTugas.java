import java.util.Scanner;

public class GabunganTugas {

    public static void main(String[] args) {
        // Membuat scanner untuk input dari pengguna
        Scanner input = new Scanner(System.in);
        
        // Menampilkan menu utama
        System.out.println("Menu Program:");
        System.out.println("1. Jalankan Angka Terbesar: ");
        System.out.println("2. Jalankan Ganjil Genap: ");
        System.out.print("Pilih nomor (1/2): ");
        int pilihan = input.nextInt();
        
        // Memilih program berdasarkan input pengguna
        if (pilihan == 1) {
            // Menjalankan program Tugas 7 (Kuis)
            tugas7(input);
        } else if (pilihan == 2) {
            // Menjalankan program Tugas 8 (Operasi Lain)
            tugas8(input);
        } else {
            System.out.println("Pilihan tidak valid. Program berakhir.");
        }
    }
    
    // Program Tugas 7 (Kuis)
    public static void tugas7(Scanner scanner) {
        System.out.println("\nKuis: Berikut ini manakah yang termasuk jenis operator di dalam pemrograman Java?");
        System.out.println("1. Operator Indosat");
        System.out.println("2. Operator Aritmatika");
        System.out.println("3. Operator Telkomsel");
        System.out.println("4. Operator Assignment");
        System.out.print("Masukkan nomor jawaban yang benar (misalnya 2 atau 4): ");
        
        // Menerima input dari pengguna
        int jawaban = scanner.nextInt();
        
        // Mengecek apakah jawaban benar
        if (jawaban == 2 || jawaban == 4) {
            System.out.println("Jawaban benar! Operator Aritmatika dan Operator Assignment adalah jenis operator di Java.");
        } else {
            System.out.println("Jawaban salah! Pilihan yang benar adalah 'Operator Aritmatika' atau 'Operator Assignment'.");
        }
    }

    // Program Tugas 8 (Operasi Lain)
    public static void tugas8(Scanner scanner) {
        System.out.println("\nProgram Tugas 8: Operasi Aritmatika Sederhana");
        System.out.println("Pilih operasi yang ingin dilakukan:");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("3. Perkalian");
        System.out.println("4. Pembagian");
        System.out.print("Masukkan pilihan operasi (1/2/3/4): ");
        
        int operasi = scanner.nextInt();
        
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();
        
        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();
        
        double hasil = 0;
        
        switch (operasi) {
            case 1:
                hasil = angka1 + angka2;
                System.out.println("Hasil Penjumlahan: " + hasil);
                break;
            case 2:
                hasil = angka1 - angka2;
                System.out.println("Hasil Pengurangan: " + hasil);
                break;
            case 3:
                hasil = angka1 * angka2;
                System.out.println("Hasil Perkalian: " + hasil);
                break;
            case 4:
                if (angka2 != 0) {
                    hasil = angka1 / angka2;
                    System.out.println("Hasil Pembagian: " + hasil);
                } else {
                    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
                }
                break;
            default:
                System.out.println("Operasi tidak valid.");
        }
    }
}

