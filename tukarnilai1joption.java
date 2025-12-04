// Mengimpor library JOptionPane dari Java untuk menampilkan dialog input dan output
import javax.swing.JOptionPane;

public class tukarnilai1joption {
    public static void main(String[] args) {
        // Menampilkan dialog input untuk meminta pengguna memasukkan nilai A
        // Hasil input berupa string dikonversi menjadi integer menggunakan Integer.parseInt()
        int A = Integer.parseInt(JOptionPane.showInputDialog("Masukan nilai A: "));

        // Menampilkan dialog input untuk meminta pengguna memasukkan nilai B
        // Hasil input berupa string dikonversi menjadi integer menggunakan Integer.parseInt()
        int B = Integer.parseInt(JOptionPane.showInputDialog("Masukan nilai B: "));

        // Menukar nilai antara A dan B tanpa menggunakan variabel tambahan
        A = A + B; // Langkah 1: Menambahkan nilai A dan B, hasilnya disimpan di A
        B = A - B; // Langkah 2: Mengurangi A dengan B, hasilnya disimpan di B (nilai awal A)
        A = A - B; // Langkah 3: Mengurangi A dengan B, hasilnya disimpan di A (nilai awal B)

        // Menampilkan hasil setelah pertukaran nilai di console
        System.out.println("\nOutput:");
        System.out.println("Nilai A: " + A); // Menampilkan nilai akhir A setelah pertukaran
        System.out.println("Nilai B: " + B); // Menampilkan nilai akhir B setelah pertukaran
    }
}
