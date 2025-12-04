import javax.swing.JOptionPane;

public class Operator_3 {
     public static void main(String[] args) {
        // Jumlah awal barang
        int sirup = 5;
        int detergen = 6;
        int mieInstan = 10;

        // Mengambil input tambahan dari pengguna
        String inputSirup = JOptionPane.showInputDialog(null, "Masukkan jumlah tambahan untuk sirup:");
        String inputDetergen = JOptionPane.showInputDialog(null, "Masukkan jumlah tambahan untuk detergen:");
        String inputMieInstan = JOptionPane.showInputDialog(null, "Masukkan jumlah tambahan untuk mie instan:");

        // Mengkonversi input menjadi tipe data numerik
        int tambahanSirup = Integer.parseInt(inputSirup);
        int tambahanDetergen = Integer.parseInt(inputDetergen);
        int tambahanMieInstan = Integer.parseInt(inputMieInstan);

        // Menambahkan jumlah barang menggunakan operator assignment
        sirup += tambahanSirup;
        detergen += tambahanDetergen;
        mieInstan += tambahanMieInstan;

        // Menampilkan hasil update jumlah barang
        JOptionPane.showMessageDialog(null, 
            "Jumlah akhir barang:\n" +
            "Sirup: " + sirup + " botol\n" +
            "Detergen: " + detergen + " bungkus\n" +
            "Mie Instan: " + mieInstan + " bungkus");
    }
}
