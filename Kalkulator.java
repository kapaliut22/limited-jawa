import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk mengambil input dari pengguna

public class Kalkulator { // Mendefinisikan kelas Kalkulator
    public static void main(String[] args) { // Metode utama yang menjadi titik masuk program
        // Membuat objek Scanner untuk input pengguna
        Scanner input = new Scanner(System.in); // Inisialisasi objek Scanner untuk membaca input dari pengguna
        
        // Menjalankan loop agar pengguna bisa terus melakukan operasi
        while (true) { // Loop tak terbatas yang akan terus berjalan hingga dihentikan
            // Menampilkan menu pilihan operasi
            System.out.println("\nPilih operasi matematika:"); // Menampilkan pesan untuk memilih operasi
            System.out.println("1. Penjumlahan"); // Pilihan 1 untuk penjumlahan
            System.out.println("2. Pengurangan"); // Pilihan 2 untuk pengurangan
            System.out.println("3. Perkalian"); // Pilihan 3 untuk perkalian
            System.out.println("4. Pembagian"); // Pilihan 4 untuk pembagian
            System.out.println("5. Keluar"); // Pilihan 5 untuk keluar dari program
            
            // Meminta input pilihan operasi
            System.out.print("Masukkan pilihan (1/2/3/4/5): "); // Meminta pengguna untuk memasukkan pilihan
            int pilihan = input.nextInt(); // Membaca input pilihan dari pengguna
            
            // Jika memilih keluar, hentikan program
            if (pilihan == 5) { // Jika pengguna memilih 5
                System.out.println("Terima kasih telah menggunakan kalkulator."); // Menampilkan pesan terima kasih
                break; // Menghentikan loop dan keluar dari program
            }
            
            // Memasukkan angka pertama dan kedua
            System.out.print("Masukkan angka pertama: "); // Meminta pengguna untuk memasukkan angka pertama
            double angka1 = input.nextDouble(); // Membaca angka pertama dari input
            System.out.print("Masukkan angka kedua: "); // Meminta pengguna untuk memasukkan angka kedua
            double angka2 = input.nextDouble(); // Membaca angka kedua dari input
            
            // Variabel untuk hasil operasi
            double hasil = 0; // Inisialisasi variabel hasil dengan nilai 0

            // Melakukan operasi sesuai pilihan
            switch (pilihan) { // Memeriksa pilihan pengguna
                case 1: // Jika pilihan adalah 1
                    hasil = angka1 + angka2; // Melakukan penjumlahan
                    System.out.println("Hasil Penjumlahan: " + hasil); // Menampilkan hasil penjumlahan
                    break; // Keluar dari switch
                case 2: // Jika pilihan adalah 2
                    hasil = angka1 - angka2; // Melakukan pengurangan
                    System.out.println("Hasil Pengurangan: " + hasil); // Menampilkan hasil pengurangan
                    break; // Keluar dari switch
                case 3: // Jika pilihan adalah 3
                    hasil = angka1 * angka2; // Melakukan perkalian
                    System.out.println("Hasil Perkalian: " + hasil); // Menampilkan hasil perkalian
                    break; // Keluar dari switch
                case 4: // Jika pilihan adalah 4
                    hasil = angka1 / angka2; // Melakukan pembagian
                    System.out.println("Hasil Pembagian: " + hasil); // Menampilkan hasil pembagian
                    break; // Keluar dari switch
                default: // Jika pilihan tidak valid
                    System.out.println("Pilihan tidak valid."); // Menampilkan pesan kesalahan
                    break; // Keluar dari switch
            }

            // Menanyakan apakah pengguna ingin melanjutkan
            System.out.print("\nApakah Anda ingin melakukan operasi lain? (y/n): "); // Menanyakan pengguna untuk melanjutkan
            char lanjut = input.next().charAt(0); // Membaca input karakter untuk melanjutkan
            
            if (lanjut == 'n' || lanjut == 'N') { // Jika pengguna memilih 'n' atau 'N'
                System.out.println("Terima kasih telah menggunakan kalkulator."); // Menampilkan pesan terima kasih
                break; // Menghentikan loop jika pengguna memilih 'n' atau 'N'
            }
        }
    }
}
