 import javax.swing.*;

// Kelas induk
class Hewan {
    // Method info() pada kelas induk
    public void info() {
        JOptionPane.showMessageDialog(null, "Ini adalah hewan.");
    }
}

// Kelas Turunan dari Hewan
class Kucing extends Hewan {
    // Overriding method info() untuk kelas Kucing
    @Override
    public void info() {
        JOptionPane.showMessageDialog(null, "Ini adalah Kucing.");
    }
}

// Kelas Turunan dari Hewan
class Anjing extends Hewan {
    // Overriding method info() untuk kelas Anjing
    @Override
    public void info() {
        JOptionPane.showMessageDialog(null, "Ini adalah Anjing.");
    }
}

public class binatang {
    public static void main(String[] args) {
        // Input pengguna untuk memilih hewan
        String pilihan = JOptionPane.showInputDialog("Pilih hewan: \n1. Kucing\n2. Anjing");

        Hewan hewan; // Deklarasi objek hewan

        // Menggunakan Polymorphism berdasarkan pilihan pengguna
        if (pilihan.equals("1")) {
            hewan = new Kucing(); // Menunjuk objek Kucing
        } else if (pilihan.equals("2")) {
            hewan = new Anjing(); // Menunjuk objek Anjing
        } else {
            hewan = new Hewan(); // Jika input tidak valid, menggunakan kelas Hewan
        }

        // Memanggil method info() yang sesuai dengan objek yang dipilih
        hewan.info();
    }
}

