import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class perulanganbersarang_3 { // Mendefinisikan kelas dengan nama perulanganbersarang_3
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input dari pengguna
        System.out.print("Inputkan jumlah baris/kolom: "); // Meminta pengguna untuk memasukkan jumlah baris dan kolom
        int jumlah = input.nextInt(); // Membaca input dari pengguna dan menyimpannya ke variabel jumlah

        // Loop pertama untuk kontrol baris
        for (int i = 1; i <= jumlah; i++){ 
            // Loop kedua untuk kontrol kolom
            for (int j =  1; j <= jumlah; j++){ 
                System.out.print(i + "\t"); // Mencetak nilai i diikuti oleh tab
            } 
            System.out.println(); // Pindah ke baris berikutnya setelah mencetak kolom
        }
    }
}
