import java.util.Scanner;

public class perpustakaan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input jenis buku
        System.out.print("Masukkan jenis buku yang dipinjam (pelajaran/novel/skripsi): ");
        String jenisBuku = input.nextLine().toLowerCase();

        // Input lama pinjam
        System.out.print("Masukkan lama pinjam (dalam hari): ");
        int lamaPinjam = input.nextInt();

        // Menghitung denda
        int denda = 0;
        if (lamaPinjam > 10) {
            int keterlambatan = lamaPinjam - 10; // Hitung keterlambatan
            switch (jenisBuku) {
                case "pelajaran":
                    denda = keterlambatan * 2000;
                    break;
                case "novel":
                    denda = keterlambatan * 5000;
                    break;
                case "skripsi":
                    denda = keterlambatan * 10000;
                    break;
                default:
                    System.out.println("Jenis buku tidak valid.");
                    return; // Keluar dari program jika jenis buku tidak valid
            }
        }

        // Menampilkan hasil
        if (denda > 0) {
            System.out.println("Anda terlambat " + (lamaPinjam - 10) + " hari.");
            System.out.println("Biaya denda yang harus dibayar: Rp. " + denda);
        } else {
            System.out.println("Tidak ada denda. Anda mengembalikan buku tepat waktu.");
        }
    }
}
    
