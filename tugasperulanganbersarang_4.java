import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_4 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_4
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        int n; // Mendeklarasikan variabel n untuk menyimpan jumlah bilangan yang akan dimasukkan
        
        // Meminta pengguna memasukkan jumlah bilangan dengan validasi
        do {
            System.out.print("Masukkan jumlah bilangan: "); // Mencetak pesan untuk meminta pengguna memasukkan jumlah bilangan
            n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n
        } while (n < 5); // Mengulangi permintaan jika n kurang dari 5

        double total = 0; // Mendeklarasikan dan menginisialisasi total untuk menyimpan jumlah bilangan yang dimasukkan

        // Loop untuk mengambil bilangan dari pengguna
        for (int i = 1; i <= n; i++) { // Menggunakan loop dari 1 hingga n
            System.out.print("Masukkan bilangan " + i + ": "); // Mencetak pesan untuk meminta pengguna memasukkan bilangan ke-i
            double bilangan = scanner.nextDouble(); // Membaca input pengguna sebagai double dan menyimpannya dalam variabel bilangan
            total += bilangan; // Menambahkan bilangan yang dimasukkan ke total
        }
        
        double rataRata = total / n; // Menghitung rata-rata dengan membagi total dengan n
        System.out.println("Rata-rata dari bilangan tersebut adalah: " + rataRata); // Mencetak hasil rata-rata
    }
}
