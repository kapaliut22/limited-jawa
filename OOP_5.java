import javax.swing.JOptionPane;

public class OOP_5 {
    // Properti karakter
    private int kesehatan;
    private int kekuatan;
    private int pengalaman;

    // Metode untuk makan
    public void makan() {
        kesehatan += 2;
        kekuatan += 3;
        // pengalaman tetap
    }

    // Metode untuk minum
    public void minum() {
        kesehatan += 1;
        kekuatan += 1;
        // pengalaman tetap
    }

    // Metode untuk berjalan
    public void berjalan() {
        kesehatan -= 1;
        kekuatan -= 1;
        pengalaman += 2;
    }

    // Metode untuk bertarung
    public void bertarung() {
        kesehatan -= 2;
        kekuatan -= 3;
        pengalaman -= 3;
    }

    // Metode untuk menampilkan status karakter
    public String getStatus() {
        return "Kesehatan: " + kesehatan + "\nKekuatan: " + kekuatan + "\nPengalaman: " + pengalaman;
    }

    // Main method untuk menjalankan program
    public static void main(String[] args) {
       OOP_5 kuraKura = new OOP_5();
        String[] options = {"Makan", "Minum", "Berjalan", "Bertarung", "Status", "Keluar"};

        while (true) {
            int choice = JOptionPane.showOptionDialog(null, "Pilih tindakan untuk Kura-Kura:", "Tamagotchi Kura-Kura",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            if (choice == -1 || choice == 5) {
                break; // Keluar jika pengguna menutup dialog atau memilih Keluar
            }

            switch (choice) {
                case 0: // Makan
                    kuraKura.makan();
                    JOptionPane.showMessageDialog(null, "Kura-kura telah makan!");
                    break;
                case 1: // Minum
                    kuraKura.minum();
                    JOptionPane.showMessageDialog(null, "Kura-kura telah minum!");
                    break;
                case 2: // Berjalan
                    kuraKura.berjalan();
                    JOptionPane.showMessageDialog(null, "Kura-kura telah berjalan!");
                    break;
                case 3: // Bertarung
                    kuraKura.bertarung();
                    JOptionPane.showMessageDialog(null, "Kura-kura telah bertarung!");
                    break;
                case 4: // Status
                    JOptionPane.showMessageDialog(null, kuraKura.getStatus());
                    break;
            }
        }
    }
}
