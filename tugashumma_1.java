// Mengimpor kelas Scanner dari paket java.util untuk menerima input dari pengguna
import java.util.Scanner;

public class tugashumma_1 {
    // Metode utama yang dijalankan saat program dieksekusi
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari pengguna
        Scanner input = new Scanner(System.in);

        // Input data biodata
        System.out.print("Masukkan nama: ");
        String nama = input.nextLine(); // Menyimpan nama yang dimasukkan pengguna ke variabel 'nama'

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt(); // Menyimpan umur yang dimasukkan pengguna ke variabel 'umur'
        input.nextLine();  // Buang newline setelah input integer

        System.out.print("Masukkan jenis kelamin (L/P): ");
        char gender = input.nextLine().charAt(0); // Menyimpan karakter pertama yang dimasukkan pengguna ke variabel 'gender'

        System.out.print("Masukkan status pendidikan (Pelajar/Mahasiswa): ");
        String statusPendidikan = input.nextLine(); // Menyimpan status pendidikan yang dimasukkan pengguna ke variabel 'statusPendidikan'

        System.out.print("Masukkan pekerjaan: ");
        String pekerjaan = input.nextLine(); // Menyimpan pekerjaan yang dimasukkan pengguna ke variabel 'pekerjaan'

        // If-else untuk menentukan kategori umur
        String kategoriUmur; // Mendeklarasikan variabel untuk menyimpan kategori umur
        if (umur < 18) {
            kategoriUmur = "Anak-anak"; // Jika umur kurang dari 18, kategori adalah "Anak-anak"
        } else if (umur >= 18 && umur < 60) {
            kategoriUmur = "Dewasa"; // Jika umur antara 18 dan 59, kategori adalah "Dewasa"
        } else {
            kategoriUmur = "Lansia"; // Jika umur 60 atau lebih, kategori adalah "Lansia"
        }

        // If-else untuk menentukan jenis kelamin
        String jenisKelamin; // Mendeklarasikan variabel untuk menyimpan jenis kelamin
        if (gender == 'L' || gender == 'l') {
            jenisKelamin = "Laki-laki"; // Jika gender adalah 'L' atau 'l', jenis kelamin adalah "Laki-laki"
        } else if (gender == 'P' || gender == 'p') {
            jenisKelamin = "Perempuan"; // Jika gender adalah 'P' atau 'p', jenis kelamin adalah "Perempuan"
        } else {
            jenisKelamin = "Tidak diketahui"; // Jika input tidak valid, jenis kelamin adalah "Tidak diketahui"
        }

        // Switch-case untuk status pendidikan
        String statusKategori; // Mendeklarasikan variabel untuk menyimpan kategori status pendidikan
        switch (statusPendidikan.toLowerCase()) { // Mengubah input ke huruf kecil untuk perbandingan yang tidak case-sensitive
            case "pelajar":
                statusKategori = "Anda masih pelajar."; // Jika status pendidikan adalah "pelajar"
                break;
            case "mahasiswa":
                statusKategori = "Anda seorang mahasiswa."; // Jika status pendidikan adalah "mahasiswa"
                break;
            default:
                statusKategori = "Status pendidikan tidak dikenal."; // Jika tidak sesuai dengan dua kasus di atas
        }

        // Switch-case untuk pekerjaan
        String pekerjaanKategori; // Mendeklarasikan variabel untuk menyimpan kategori pekerjaan
        switch (pekerjaan.toLowerCase()) { // Mengubah input ke huruf kecil untuk perbandingan yang tidak case-sensitive
            case "pegawai":
                pekerjaanKategori = "Anda bekerja sebagai pegawai."; // Jika pekerjaan adalah "pegawai"
                break;
            case "pengusaha":
                pekerjaanKategori = "Anda seorang pengusaha muda."; // Jika pekerjaan adalah "pengusaha"
                break;
            default:
                pekerjaanKategori = "Pekerjaan tidak terdaftar."; // Jika tidak sesuai dengan dua kasus di atas
        }

        // Output biodata
        System.out.println("\n================================================");
        System.out.println("\nBiodata:"); // Menampilkan judul biodata
        System.out.println("Nama\t\t: " + nama); // Menampilkan nama
        System.out.println("Umur\t\t: " + umur + " tahun (" + kategoriUmur + ")"); // Menampilkan umur dan kategori umur
        System.out.println("Jenis Kelamin\t: " + jenisKelamin); // Menampilkan jenis kelamin
        System.out.println(statusKategori); // Menampilkan status pendidikan
        System.out.println(pekerjaanKategori); // Menampilkan pekerjaan
        System.out.println("==================================================");

        input.close(); // Menutup objek Scanner untuk mencegah kebocoran sumber daya
    }
}
