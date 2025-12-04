import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class perulangan_while_2 { // Mendefinisikan kelas dengan nama perulangan_while_2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        int hasil = 1; // Menginisialisasi variabel hasil dengan nilai awal 1

        System.out.print("Nilai: "); // Menampilkan pesan untuk meminta input nilai
        int nilai = input.nextInt(); // Membaca input nilai dari pengguna

        // Menggunakan loop while untuk menghitung faktorial
        while (nilai >= 1) { // Selama nilai lebih besar atau sama dengan 1
            hasil *= nilai; // Mengalikan hasil dengan nilai saat ini
            nilai--; // Mengurangi nilai sebanyak 1 untuk iterasi berikutnya
        }
        System.out.println("Faktorialnya = " + hasil); // Menampilkan hasil faktorial

    }
}
