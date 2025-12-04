// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas dengan nama perulangan_dowhile_3
public class perulangan_dowhile_3 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner input = new Scanner(System.in);
        
        // Mendeklarasikan variabel untuk menyimpan nilai deret Fibonacci
        int deret = 1; // Nilai deret saat ini
        int deretsebelumnya = 1; // Nilai deret sebelumnya
        int penjumlah = 0; // Variabel untuk menyimpan hasil penjumlahan

        // Meminta pengguna untuk memasukkan jumlah deret Fibonacci yang diinginkan
        System.out.print("Jumlah deret: ");
        int jumlahderet = input.nextInt(); // Membaca input dari pengguna
        
        int i = 1; // Inisialisasi variabel i untuk menghitung iterasi
        // Memulai loop do-while
        do {
            // Menampilkan nilai deret saat ini
            System.out.print(deret + " ");
            
            // Menghitung nilai deret Fibonacci berikutnya
            deret = deretsebelumnya + penjumlah; // Deret saat ini adalah penjumlahan deret sebelumnya dan penjumlah
            penjumlah = deretsebelumnya; // Menyimpan nilai deret sebelumnya ke dalam penjumlah
            deretsebelumnya = deret; // Menyimpan nilai deret saat ini sebagai deret sebelumnya
            
            i++; // Increment nilai i
        } while (i <= jumlahderet); // Loop akan berlanjut sampai i lebih besar dari jumlahderet
    }
}

