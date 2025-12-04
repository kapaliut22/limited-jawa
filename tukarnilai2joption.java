// Mengimpor library JOptionPane dari Java untuk menampilkan dialog input dan output
import javax.swing.JOptionPane;

public class tukarnilai2joption {
    public static void main(String[] args) {
        // Menampilkan dialog input untuk meminta pengguna memasukkan nilai A
        // Hasil input berupa string dikonversi menjadi integer menggunakan Integer.parseInt()
        int A = Integer.parseInt(JOptionPane.showInputDialog("Masukan nilai A: "));
        
        // Menampilkan dialog input untuk meminta pengguna memasukkan nilai B
        // Hasil input berupa string dikonversi menjadi integer menggunakan Integer.parseInt()
        int B = Integer.parseInt(JOptionPane.showInputDialog("Masukan nilai B: "));
        
        // Menampilkan dialog input untuk meminta pengguna memasukkan nilai C
        // Hasil input berupa string dikonversi menjadi integer menggunakan Integer.parseInt()
        int C = Integer.parseInt(JOptionPane.showInputDialog("Masukan nilai C: "));

        // Menukar nilai A dan C tanpa menggunakan variabel tambahan
        A = A + C; // Langkah 1: Menambahkan nilai A dan C, hasilnya disimpan di A
        C = A - C; // Langkah 2: Mengurangi A dengan C, hasilnya disimpan di C (nilai awal A)
        A = A - C; // Langkah 3: Mengurangi A dengan C, hasilnya disimpan di A (nilai awal C)

        // Menampilkan hasil setelah pertukaran nilai
        System.out.println("\nOutput:");
        System.out.println("A = " + A); // Menampilkan nilai akhir A setelah pertukaran
        System.out.println("B = " + B); // Menampilkan nilai B yang tidak berubah
        System.out.println("C = " + C); // Menampilkan nilai akhir C setelah pertukaran
    }
}
