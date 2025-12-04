import javax.swing.JOptionPane;

public class tugas_operator_1 {
    public static void main(String[] args) {
        // Input nilai a
        String inputA = JOptionPane.showInputDialog("Masukkan nilai a:");
        double a = Double.parseDouble(inputA);

        // Input nilai b
        String inputB = JOptionPane.showInputDialog("Masukkan nilai b:");
        double b = Double.parseDouble(inputB);

        // Input nilai c
        String inputC = JOptionPane.showInputDialog("Masukkan nilai c:");
        double c = Double.parseDouble(inputC);

        // Menghitung rumus a + b * c
        double hasil = a + b * c;

        // Menampilkan hasil perhitungan
        System.out.println("hasil: " + hasil);
    }
}
