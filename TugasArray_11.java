import java.util.Scanner;

public class TugasArray_11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Meminta input jumlah siswa
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = scanner.nextInt();
        scanner.nextLine(); // Membersihkan newline setelah nextInt

        // Mendefinisikan array untuk menyimpan data siswa
        String[][] dataSiswa = new String[jumlahSiswa][4]; // 4 kolom: Nama, Nilai1, Nilai2, Nilai3

        // Mengumpulkan data siswa
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.print("Masukkan nama siswa ke-" + (i + 1) + ": ");
            dataSiswa[i][0] = scanner.nextLine(); // Nama siswa

            System.out.print("Masukkan nilai 1: ");
            dataSiswa[i][1] = scanner.nextLine(); // Nilai 1

            System.out.print("Masukkan nilai 2: ");
            dataSiswa[i][2] = scanner.nextLine(); // Nilai 2

            System.out.print("Masukkan nilai 3: ");
            dataSiswa[i][3] = scanner.nextLine(); // Nilai 3
        }

        // Mencetak header tabel
        System.out.printf("%-20s %-6s %-6s %-6s %-6s %-6s\n", "Nama", "Nilai1", "Nilai2", "Nilai3", "Rata-rata", "Nilai Huruf");

        // Loop untuk menghitung rata-rata dan konversi nilai
        for (int i = 0; i < dataSiswa.length; i++) {
            String nama = dataSiswa[i][0]; // Mengambil nama siswa
            int nilai1 = Integer.parseInt(dataSiswa[i][1]); // Mengambil dan mengonversi nilai1
            int nilai2 = Integer.parseInt(dataSiswa[i][2]); // Mengambil dan mengonversi nilai2
            int nilai3 = Integer.parseInt(dataSiswa[i][3]); // Mengambil dan mengonversi nilai3
            
            // Menghitung rata-rata
            double rataRata = (nilai1 + nilai2 + nilai3) / 3.0;

            // Mengonversi rata-rata ke nilai huruf
            char nilaiHuruf;
            if (rataRata >= 81 && rataRata <= 100) {
                nilaiHuruf = 'A';
            } else if (rataRata >= 71 && rataRata < 81) {
                nilaiHuruf = 'B';
            } else if (rataRata >= 51 && rataRata < 71) {
                nilaiHuruf = 'C';
            } else if (rataRata >= 31 && rataRata < 51) {
                nilaiHuruf = 'D';
            } else {
                nilaiHuruf = 'E';
            }

            // Mencetak data siswa, rata-rata, dan nilai huruf
            System.out.printf("%-20s %-6d %-6d %-6d %-6.2f %-6c\n", nama, nilai1, nilai2, nilai3, rataRata, nilaiHuruf);
        }

        scanner.close(); // Menutup scanner
    }
}

