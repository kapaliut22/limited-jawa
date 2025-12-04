import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class PercabanganIf { // Mendefinisikan kelas dengan nama PercabanganIf
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        int belanja; // Deklarasi variabel untuk menyimpan total belanja

        System.out.print("Inputkan total belanja Anda: "); // Menampilkan pesan untuk meminta input dari pengguna
        belanja = input.nextInt(); // Membaca input dari pengguna dan menyimpannya dalam variabel belanja

        // Memeriksa apakah total belanja lebih besar atau sama dengan 500000
        if(belanja >= 500000) {
            // Jika syarat terpenuhi, cetak pesan berikut
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");
        }
    }
}

