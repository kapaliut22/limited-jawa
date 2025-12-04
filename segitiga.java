import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        // Membuat scanner untuk input dari pengguna
        Scanner input = new Scanner(System.in);

        // Menampilkan soal dan pilihan jawabannya
        System.out.print("Kuis: Berikut ini manakah yang termasuk jenis operator di dalam pemrograman Java?");
        System.out.print("1. Operator Indosat: ");
        System.out.print("2. Operator Aritmatika: ");
        System.out.print("3. Operator Telkomsel: ");
        System.out.print("4. Operator Assignment: ");
        System.out.print("Masukkan nomor jawaban yang benar: ");
        
        // Menerima input dari pengguna
        int jawaban = input.nextInt();
        
        // Mengecek apakah jawaban benar
        if (jawaban == 2 || jawaban == 4) {
            System.out.println("Jawaban benar! Operator Aritmatika dan Operator Assignment adalah jenis operator di Java.");
        } else {
            System.out.println("Jawaban salah! Pilihan yang benar adalah 'Operator Aritmatika' atau 'Operator Assignment'.");
        }
    }
}
