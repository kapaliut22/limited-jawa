import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class perulangan_for_5 { // Mendefinisikan kelas dengan nama perulangan_for_5
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        int penambahan = 2; // Menginisialisasi variabel penambahan dengan nilai awal 2
        int nilai = 3; // Menginisialisasi variabel nilai dengan nilai awal 3

        System.out.print("Inputkan jumlah deret: "); // Menampilkan pesan untuk meminta input jumlah deret
        int jumlahderet = input.nextInt(); // Membaca input jumlah deret dari pengguna

        // Menggunakan loop for untuk mencetak deret
        for (int i = 1; i <= jumlahderet; i++) { // Loop dari 1 hingga jumlahderet
            System.out.print(nilai + "\t"); // Mencetak nilai saat ini diikuti dengan tab
            nilai += penambahan; // Menambahkan nilai penambahan ke nilai
            penambahan++; // Meningkatkan nilai penambahan untuk iterasi berikutnya
        }
    }
}
