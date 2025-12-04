import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class Tugaspercabangan_2 { // Mendefinisikan kelas dengan nama Tugaspercabangan_2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        System.out.print("Masukkan tahun: "); // Mencetak pesan untuk meminta pengguna memasukkan tahun
        int tahun = input.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel tahun

        // Memeriksa apakah tahun yang dimasukkan adalah tahun kabisat
        if (tahun % 400 == 0) { // Tahun kabisat jika dapat dibagi 400
            System.out.println(tahun + " adalah tahun kabisat."); // Menampilkan pesan bahwa tahun adalah tahun kabisat
        } else if (tahun % 100 == 0) { // Tahun bukan kabisat jika dapat dibagi 100 tetapi tidak 400
            System.out.println(tahun + " bukan tahun kabisat."); // Menampilkan pesan bahwa tahun bukan tahun kabisat
        } else if (tahun % 4 == 0) { // Tahun kabisat jika dapat dibagi 4 tetapi tidak 100
            System.out.println(tahun + " adalah tahun kabisat."); // Menampilkan pesan bahwa tahun adalah tahun kabisat
        } else { // Jika tidak memenuhi semua kondisi sebelumnya
            System.out.println(tahun + " bukan tahun kabisat."); // Menampilkan pesan bahwa tahun bukan tahun kabisat
        }
        
        input.close(); // Menutup objek Scanner untuk membebaskan sumber daya
    }
}
