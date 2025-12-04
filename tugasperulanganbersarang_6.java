import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_6 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_6
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        System.out.print("Masukkan bilangan bulat positif: "); // Mencetak pesan untuk meminta pengguna memasukkan bilangan bulat positif
        int angka = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel angka

        // Memeriksa apakah input kurang dari 0
        if (angka < 0) { // Jika angka negatif
            System.out.println("Input harus berupa bilangan bulat positif."); // Menampilkan pesan kesalahan
        } else { // Jika input valid
            int jumlah = 0; // Variabel untuk menyimpan jumlah dari digit
            StringBuilder hasilPenjumlahan = new StringBuilder(); // Membuat objek StringBuilder untuk membangun string hasil penjumlahan

            int i = angka; // Menyimpan nilai angka ke dalam variabel i untuk pengolahan
            // Menggunakan loop while untuk memproses setiap digit dari angka
            while (i > 0) { // Selama i lebih besar dari 0
                int digit = i % 10; // Mengambil digit terakhir dari i
                jumlah += digit; // Menambahkan digit ke jumlah
                hasilPenjumlahan.insert(0, digit + " + "); // Menyisipkan digit ke depan hasilPenjumlahan
                i /= 10; // Menghapus digit terakhir dari i
            }
            // Menghapus tanda " + " terakhir dari hasil penjumlahan
            if (hasilPenjumlahan.length() > 0) { // Jika ada isi di hasilPenjumlahan
                hasilPenjumlahan.setLength(hasilPenjumlahan.length() - 3); // Mengurangi panjang hasilPenjumlahan
            }
            // Menampilkan hasil penjumlahan digit
            System.out.println("Jumlah dari setiap digit angka adalah: " + hasilPenjumlahan + " = " + jumlah);
        }
    }
}
