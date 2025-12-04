// Kelas induk: Karyawan
class Karyawan {
    // Atribut gaji
    private double gaji;

    // Konstruktor untuk menginisialisasi gaji
    public Karyawan(double gaji) {
        this.gaji = gaji;
    }

    // Method untuk mendapatkan gaji
    public double getGaji() {
        return gaji;
    }

    // Method untuk menampilkan info gaji
    public void tampilkanInfoGaji() {
        System.out.println("Gaji Karyawan: Rp " + getGaji());
    }
}

// Kelas turunan: Manager
class Manager extends Karyawan {
    // Konstruktor untuk menginisialisasi gaji pada Manager
    public Manager(double gaji) {
        super(gaji); // Memanggil konstruktor Karyawan
    }

    // Overriding method getGaji() pada class Manager
    @Override
    public double getGaji() {
        double gaji = super.getGaji(); // Mendapatkan gaji dari superclass (Karyawan)
        return gaji + (gaji * 0.10); // Menambahkan 10% kenaikan gaji
    }

    // Method untuk menampilkan info gaji yang sudah dihitung
    @Override
    public void tampilkanInfoGaji() {
        System.out.println("Gaji Manager setelah kenaikan 10%: Rp " + getGaji());
    }
}

public class PolymorphismOverridingExample {
    public static void main(String[] args) {
        // Membuat objek Karyawan dengan gaji awal 5000000
        Karyawan karyawan = new Karyawan(5000000);
        karyawan.tampilkanInfoGaji(); // Menampilkan gaji karyawan

        // Membuat objek Manager dengan gaji awal 7000000
        Manager manager = new Manager(7000000);
        manager.tampilkanInfoGaji(); // Menampilkan gaji manager setelah kenaikan 10%
    }
}