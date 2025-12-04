// Mengimpor kelas JOptionPane untuk menampilkan dialog input dan output
import javax.swing.JOptionPane;

// Mendeklarasikan kelas tugas_input_3
public class tugas_input_3 {
    // Metode utama yang dijalankan saat program dieksekusi
    public static void main(String[] args) {
        // Mengambil input nama lengkap dari pengguna
        String NamaLengkap = JOptionPane.showInputDialog("Inputkan Nama Lengkap");
        
        // Mengambil input NIS dari pengguna dan mengonversinya menjadi integer
        int NIS = Integer.parseInt(JOptionPane.showInputDialog("Inputkan NIS"));
        
        // Mengambil input umur dari pengguna dan mengonversinya menjadi integer
        int Umur = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Umur"));

        // Menampilkan output informasi yang diinputkan
        System.out.println("Nama Lengkap\t: " + NamaLengkap);
        System.out.println("NIS\t\t: " + NIS);
        System.out.println("Umur\t\t: " + Umur);
    }
}
