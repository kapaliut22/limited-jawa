import javax.swing.JOptionPane;

public class TugasZoom_Joptiom {
    public static void main(String[] args) {
        // Meminta pengguna untuk memasukkan nama lengkap
        String NamaLengkap = JOptionPane.showInputDialog("Inputkan Nama Lengkap");
        // Meminta pengguna untuk memasukkan NIS dan mengonversinya ke integer
        int NIS = Integer.parseInt(JOptionPane.showInputDialog("Inputkan NIS"));
        // Meminta pengguna untuk memasukkan umur dan mengonversinya ke integer
        int Umur = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Usia"));

        // Menampilkan output
        System.out.println("\n=========== Output ===========");
        System.out.println("Nama Lengkap: " + NamaLengkap); // Menampilkan nama lengkap
        System.out.println("NIS: " + NIS); // Menampilkan NIS
        System.out.println("Umur: " + Umur); // Menampilkan umur
    }
}
