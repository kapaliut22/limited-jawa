import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Algo_11 { // Mendefinisikan kelas Algo_11
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        // Inisialisasi array dengan nama siswa
        String[] names = {"Misbahul", "Andre", "Ivan", "Andika", "Riyan", "Afrizal"}; // Mendefinisikan array dengan nama siswa

        // Input dari pengguna untuk nama yang ingin dicari
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.print("Masukkan nama siswa yang ingin dicari: "); // Meminta pengguna memasukkan nama siswa
        String key = scanner.nextLine(); // Membaca nama yang dimasukkan pengguna

        // Melakukan pencarian menggunakan algoritma sequential search
        int index = sequentialSearch(names, key); // Memanggil metode pencarian

        // Menampilkan hasil pencarian
        if (index != -1) { // Jika indeks tidak sama dengan -1, berarti nama ditemukan
            System.out.println("Nama " + key + " ditemukan di indeks: " + index); // Menampilkan indeks
        } else {
            System.out.println("Nama " + key + " tidak ditemukan dalam daftar siswa."); // Menampilkan pesan jika tidak ditemukan
        }
    }

    // Metode untuk melakukan pencarian secara sequential
    public static int sequentialSearch(String[] arr, String key) { // Mendefinisikan metode untuk pencarian sequential
        for (int i = 0; i < arr.length; i++) { // Loop untuk setiap elemen dalam array
            if (arr[i].equalsIgnoreCase(key)) { // Membandingkan nama tanpa memperhatikan huruf besar/kecil
                return i; // Mengembalikan indeks jika ditemukan
            }
        }
        return -1; // Mengembalikan -1 jika tidak ditemukan
    }
}