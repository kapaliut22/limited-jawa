import java.util.Scanner;

public class oop_3 {
    public static void main(String[] args) {
        // Jumlah siswa dan pertanyaan
        final int JUMLAH_SISWA = 5;
        final int JUMLAH_PERTANYAAN = 10;

        // Array untuk menyimpan jawaban siswa
        char[][] jawabanSiswa = new char[JUMLAH_SISWA][JUMLAH_PERTANYAAN];

        // Jawaban yang benar untuk setiap pertanyaan
        char[] jawabanBenar = {'A', 'B', 'C', 'D', 'A', 'C', 'B', 'D', 'A', 'B'};

        // Scanner untuk input
        Scanner scanner = new Scanner(System.in);

        // Menginput jawaban siswa
        for (int i = 0; i < JUMLAH_SISWA; i++) {
            System.out.println("Masukkan jawaban untuk Siswa " + (i + 1) + ":");
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                System.out.print("Jawaban Pertanyaan " + (j + 1) + " (A/B/C/D): ");
                jawabanSiswa[i][j] = scanner.next().toUpperCase().charAt(0);
            }
            System.out.println();
        }

        // Menilai jawaban siswa
        for (int i = 0; i < JUMLAH_SISWA; i++) {
            int skor = 0;
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                if (jawabanSiswa[i][j] == jawabanBenar[j]) {
                    skor++;
                }
            }
            System.out.println("Siswa " + (i + 1) + " mendapatkan skor: " + skor + " dari " + JUMLAH_PERTANYAAN);
        }
    }
}
