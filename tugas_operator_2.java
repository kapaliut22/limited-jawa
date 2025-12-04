public class tugas_operator_2 {
    public static void main(String[] args) {
        // Nilai dari 5 siswa
        int nilai1 = 75;
        int nilai2 = 80;
        int nilai3 = 85;
        int nilai4 = 90;
        int nilai5 = 95;

        // Menghitung total nilai dengan operator assignment
        int totalNilai = 0;
        totalNilai += nilai1; // totalNilai = totalNilai + nilai1
        totalNilai += nilai2; // totalNilai = totalNilai + nilai2
        totalNilai += nilai3; // totalNilai = totalNilai + nilai3
        totalNilai += nilai4; // totalNilai = totalNilai + nilai4
        totalNilai += nilai5; // totalNilai = totalNilai + nilai5

        // Menghitung rata-rata nilai
        double rataRata = totalNilai / 5.0;

        // Menampilkan hasil
        System.out.println("Total nilai kelima siswa: " + totalNilai);
        System.out.println("Rata-rata nilai: " + rataRata);
    }
}
