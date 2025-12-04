import java.util.Scanner;

public class TugasPercabangan_4 {
    public static void main(String[] args) {
        // Gaji pokok per jam
        final int GAJI_POKOK_PER_JAM = 50000;
        // Batas jam kerja normal
        final int JAM_KERJA_NORMAL = 8;

        // Membuat Scanner untuk input
        Scanner scanner = new Scanner(System.in);
        
        // Meminta input jumlah jam kerja
        System.out.print("Masukkan jumlah jam kerja dalam sehari: ");
        int jamKerja = scanner.nextInt();

        // Menghitung gaji
        double totalGaji;
        if (jamKerja <= JAM_KERJA_NORMAL) {
            totalGaji = jamKerja * GAJI_POKOK_PER_JAM; // Gaji normal
        } else {
            // Menghitung jam lembur
            int jamLembur = jamKerja - JAM_KERJA_NORMAL;
            // Gaji lembur dihitung 1.5 kali
            double gajiLembur = jamLembur * GAJI_POKOK_PER_JAM * 1.5;
            totalGaji = (JAM_KERJA_NORMAL * GAJI_POKOK_PER_JAM) + gajiLembur; // Total gaji
        }
        // Menampilkan total gaji
        System.out.println("Total gaji harian karyawan: Rp " + totalGaji);
    }
}
