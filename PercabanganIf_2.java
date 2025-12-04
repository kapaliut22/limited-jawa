import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class PercabanganIf_2 { // Mendefinisikan kelas dengan nama PercabanganIf_2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        int belanja; // Deklarasi variabel untuk menyimpan total belanja

        System.out.print("Inputkan total belanja anda : "); // Menampilkan pesan untuk meminta input dari pengguna
        belanja = input.nextInt(); // Membaca input dari pengguna dan menyimpannya dalam variabel belanja

        // Memeriksa apakah total belanja lebih besar atau sama dengan 500000
        if (belanja >= 500000) {
            // Jika syarat terpenuhi, cetak pesan berikut
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");
        } else { // Jika syarat tidak terpenuhi
            // Menghitung selisih antara 499999 dan total belanja
            int selisihbelanja = 499999 - belanja;
            // Menampilkan pesan bahwa belanja kurang dari 500000
            System.out.println("Belanja anda kurang dari 500000");
            // Menampilkan jumlah yang perlu ditambahkan untuk mencapai 500000
            System.out.println("Silahkan tambah lagi belanjanya senilai RP." + selisihbelanja);
            // Menyampaikan bahwa pengguna perlu berbelanja lebih untuk mendapatkan bonus
            System.out.println("Agar bisa mendapatkan bonus gantungan kunci ");
        }

        input.close(); // Menutup objek Scanner untuk mencegah kebocoran memori
    }
}
