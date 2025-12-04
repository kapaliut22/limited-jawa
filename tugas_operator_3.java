// Mengimpor kelas JOptionPane untuk menampilkan dialog input dan output
import javax.swing.JOptionPane;

// Mendeklarasikan kelas tugas_operator_3
public class tugas_operator_3 {
    // Metode utama yang dijalankan saat program dieksekusi
    public static void main(String[] args) {
        // Mendeklarasikan dan menginisialisasi stok awal barang
        int sirup = 5; // Stok awal sirup
        int detergen = 6; // Stok awal detergen
        int mie = 10; // Stok awal mie instan

        // Mengupdate jumlah stok sirup dengan input dari pengguna
        sirup += Integer.parseInt(javax.swing.JOptionPane.showInputDialog("berapa jumlah sirup yang datang?"));
        
        // Mengupdate jumlah stok detergen dengan input dari pengguna
        detergen += Integer.parseInt(javax.swing.JOptionPane.showInputDialog("berapa jumlah detergen yang datang?"));
        
        // Mengupdate jumlah stok mie dengan input dari pengguna
        mie += Integer.parseInt(javax.swing.JOptionPane.showInputDialog("berapa jumlah mie instan yang akan datang?"));

        // Menampilkan daftar stok yang ada di toko
        System.out.println("berikut ini daftar stok yang ada di toko");
        System.err.println("Sirup : " + sirup + " botol"); // Menampilkan stok sirup
        System.out.println("Detergen : " + detergen + " bungkus"); // Menampilkan stok detergen
        System.out.println("Mie : " + mie + " bungkus"); // Menampilkan stok mie
    }   
}
