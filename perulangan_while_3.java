import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class perulangan_while_3 { // Mendefinisikan kelas dengan nama perulangan_while_3
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        String jawabanUser = ""; // Menginisialisasi variabel jawabanUser dengan string kosong

        // Loop while akan terus berjalan selama jawabanUser tidak sama dengan "ya" (tidak case-sensitive)
        while (!jawabanUser.equalsIgnoreCase("ya")) { 
            System.out.print("Apakah anda yakin ingin keluar? jawab (ya/tidak): "); // Menampilkan pertanyaan kepada pengguna
            jawabanUser = input.nextLine(); // Membaca input jawaban dari pengguna
        }
    }
}
