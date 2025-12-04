public class OperatorAssigment {
    public static void main(String[] args) { // Metode utama yang dijalankan saat program dieksekusi
        // Nilai dari lima siswa
        int nilai1 = 80; // Menginisialisasi nilai siswa pertama
        int nilai2 = 95; // Menginisialisasi nilai siswa kedua
        int nilai3 = 75; // Menginisialisasi nilai siswa ketiga
        
        // Menghitung total nilai
        int totalNilai = 0; // Inisialisasi total nilai
        totalNilai += nilai1; // Menambahkan nilai siswa pertama ke total
        totalNilai += nilai2; // Menambahkan nilai siswa kedua ke total
        totalNilai += nilai3; // Menambahkan nilai siswa ketiga ke total
        
        // Menghitung rata-rata nilai
        int jumlahSiswa = 5; // Menyimpan jumlah siswa
        double rataRata = (double) totalNilai / jumlahSiswa; // Menghitung rata-rata nilai dengan casting totalNilai ke double
  
        // Menampilkan hasil
        System.out.println("Total nilai ketiga siswa: " + totalNilai); // Mencetak total nilai
        System.out.println("Rata-rata nilai ketiga siswa: " + rataRata); // Mencetak rata-rata nilai
    }
}
