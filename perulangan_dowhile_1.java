// Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna
import java.util.Scanner;

// Mendefinisikan kelas dengan nama perulangan_dowhile_1
public class perulangan_dowhile_1 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Membuat objek Scanner untuk mengambil input dari pengguna
        Scanner input = new Scanner(System.in);
        
        // Mendeklarasikan dua string untuk menyimpan bilangan ganjil dan genap
        String ganjil = "";
        String genap = "";

        // Meminta pengguna untuk memasukkan panjang deret
        System.out.print("Inputkan panjang deret: ");
        int deret = input.nextInt(); // Membaca nilai panjang deret dari input pengguna

        int i = 1; // Inisialisasi variabel i untuk menghitung deret
        // Memulai loop do-while
        do {
            // Memeriksa apakah i adalah bilangan ganjil
            if (i % 2 == 1) {
                // Jika ganjil, tambahkan i ke string ganjil
                ganjil = ganjil + i + " ";
            } else {
                // Jika genap, tambahkan i ke string genap
                genap = genap + i + " ";
            }
            i++; // Increment nilai i
        } while (i <= deret); // Loop akan berlanjut sampai i lebih besar dari deret

        // Menampilkan hasil deret ganjil dan genap
        System.out.println("Bilangan GANJIL: " + ganjil);
        System.out.println("Bilangan GENAP: " + genap);
    }
}
