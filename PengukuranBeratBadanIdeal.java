public class PengukuranBeratBadanIdeal {
    // Class Pengguna untuk menyimpan informasi pengguna

    // Atribut untuk menyimpan jenis kelamin, berat badan, dan tinggi badan
    private String jenisKelamin;
    private double berat;
    private double tinggi;

    // Konstruktor untuk menginisialisasi atribut
    public Pengguna(String jenisKelamin, double berat, double tinggi) {
        this.jenisKelamin = jenisKelamin;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    // Method untuk menghitung BMI (Body Mass Index)
    public double hitungBMI() {
        // Menghitung BMI dengan rumus BMI = berat / (tinggi * tinggi)
        double tinggiDalamMeter = tinggi / 100; // Mengubah tinggi badan dari cm ke meter
        return berat / (tinggiDalamMeter * tinggiDalamMeter);
    }

    // Method untuk menampilkan status BMI
    public String statusBMI() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            return "Berat badan kurang";
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            return "Berat badan ideal";
        } else if (bmi >= 25 && bmi <= 29.9) {
            return "Berat badan berlebih (Overweight)";
        } else {
            return "Obesitas";
        }
    }

    // Method untuk menampilkan informasi lengkap
    public void tampilkanInfo() {
        System.out.println("Jenis Kelamin: " + jenisKelamin);
        System.out.println("Berat Badan: " + berat + " kg");
        System.out.println("Tinggi Badan: " + tinggi + " cm");
        System.out.println("Status BMI: " + statusBMI());
        System.out.println("BMI: " + hitungBMI());
    }
}

public class PengukuranBeratBadanIdeal {
    public static void main(String[] args) {
        // Menerima input dari pengguna
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Masukkan jenis kelamin (Laki-laki/Perempuan): ");
        String jenisKelamin = input.nextLine();

        System.out.print("Masukkan berat badan (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan tinggi badan (cm): ");
        double tinggi = input.nextDouble();

        // Membuat objek Pengguna
        Pengguna pengguna = new Pengguna(jenisKelamin, berat, tinggi);

        // Menampilkan informasi dan status BMI
        pengguna.tampilkanInfo();

        input.close();
    }
}

