// Mengimpor kelas Scanner dari paket java.util untuk menerima input dari pengguna
import java.util.Scanner; 

// Mendeklarasikan kelas publik bernama tugas_for_2
public class tugas_for_2 {
    // Metode utama yang dijalankan saat program dieksekusi
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari pengguna
        Scanner input = new Scanner(System.in);
    
        // Meminta pengguna untuk memasukkan nilai awal
        System.out.print("Nilai awal: ");
        int nilai = input.nextInt(); // Menyimpan nilai yang dimasukkan pengguna ke variabel 'nilai'

        // Meminta pengguna untuk memasukkan batas bilangan ganjil
        System.out.print("Batas bilangan Ganjil: ");
        int batas = input.nextInt(); // Menyimpan batas yang dimasukkan pengguna ke variabel 'batas'
    
        // Memulai perulangan dari 1 hingga batas yang ditentukan oleh pengguna
        for (int i = 1; i <= batas; i++) {
            // Menghitung hasil perkalian antara 'nilai' dan 'i' dan menyimpannya dalam variabel 'bilangan'
            int bilangan = nilai * i; 
            
            // Memeriksa apakah 'bilangan' adalah bilangan ganjil
            if (bilangan % 2 != 0) {
                // Jika 'bilangan' ganjil, mencetak nilai 'i'
                System.out.print(i + " ");
            }
        }
        
        // Menutup objek Scanner untuk mencegah kebocoran sumber daya
        input.close();
    }
}
