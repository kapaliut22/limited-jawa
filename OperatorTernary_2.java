import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class OperatorTernary_2 {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        
        // Menampilkan pertanyaan kepada pengguna
        System.out.print("Jawab pertanyaan dengan masukan (ya) atau (tidak): ");
        System.out.print("Apakah nilai akademik kamu lebih dari 70? ");
        String a = input.next(); // Membaca input dari pengguna untuk pertanyaan pertama
        
        System.out.print("Apakah ketidak hadiranmu selama 1 semester kurang dari 10? ");
        String b = input.next(); // Membaca input dari pengguna untuk pertanyaan kedua

        String hasil; // Deklarasi variabel untuk menyimpan hasil keputusan

        // Menggunakan operator ternary untuk menentukan hasil berdasarkan input
        // Jika nilai akademik lebih dari 70 dan ketidakhadiran kurang dari 10
        hasil = a.equals("ya") && b.equals("ya") ? "Selamat kamu naik kelas...:)" : "Semangat belajar lagi";
        System.out.println(hasil); // Menampilkan hasil keputusan

        // Menggunakan operator ternary untuk menentukan hasil berdasarkan input
        // Jika nilai akademik tidak lebih dari 70 dan ketidakhadiran tidak kurang dari 10
        hasil = a.equals("tidak") && b.equals("tidak") ? "Maaf, kamu tidak naik kelas" : "Pertahankan nilaimu";
        System.out.println(hasil); // Menampilkan hasil keputusan
    }
}

