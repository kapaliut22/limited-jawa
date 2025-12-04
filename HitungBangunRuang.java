
 import java.util.Scanner;

// Superclass
abstract class BangunRuang {
    public abstract double hitungVolume();
}            

// Subclass Balok
class Balok extends BangunRuang {
    private double panjang;
    private double lebar;
    private double tinggi;

    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double getPanjang() {
        return panjang;
    }

    public double getLebar() {
        return lebar;
    }

    public double getTinggi() {
        return tinggi;
    }

    @Override
    public double hitungVolume() {
        return panjang * lebar * tinggi;
    }
}

// Subclass Kubus
class Kubus extends BangunRuang {
    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    @Override
    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}


// Subclass Tabung
class Tabung extends BangunRuang {
    private double jariJari;
    private double tinggi;

    public void setJariJari(double jariJari) {
        this.jariJari = jariJari;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double getJariJari() {
        return jariJari;
    }

    public double getTinggi() {
        return tinggi;
    }

    @Override
    public double hitungVolume() {
        return Math.PI * jariJari * jariJari * tinggi;
    }
}

// Subclass Kerucut
class Kerucut extends BangunRuang {
    private double jariJari;
    private double tinggi;

    public void setJariJari(double jariJari) {
        this.jariJari = jariJari;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double getJariJari() {
        return jariJari;
    }

    public double getTinggi() {
        return tinggi;
    }

    @Override
    public double hitungVolume() {
        return (1.0 / 3) * Math.PI * jariJari * jariJari * tinggi;
    }
}

// Kelas utama
public class HitungBangunRuang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Balok");
            System.out.println("2. Kubus");
            System.out.println("3. Tabung");
            System.out.println("4. Kerucut");
            System.out.println("5. Selesai");
            System.out.print("Pilih bangun ruang (1-5): ");
            pilihan = scanner.nextInt();

            BangunRuang bangunRuang = null;

            switch (pilihan) {
                case 1:
                    Balok balok = new Balok();
                    System.out.print("Masukkan panjang: ");
                    balok.setPanjang(scanner.nextDouble());
                    System.out.print("Masukkan lebar: ");
                    balok.setLebar(scanner.nextDouble());
                    System.out.print("Masukkan tinggi: ");
                    balok.setTinggi(scanner.nextDouble());
                    bangunRuang = balok;
                    break;
                case 2:
                    Kubus kubus = new Kubus();
                    System.out.print("Masukkan panjang sisi: ");
                    kubus.setSisi(scanner.nextDouble());
                    bangunRuang = kubus;
                    break;
                case 3:
                    Tabung tabung = new Tabung();
                    System.out.print("Masukkan jari-jari: ");
                    tabung.setJariJari(scanner.nextDouble());
                    System.out.print("Masukkan tinggi: ");
                    tabung.setTinggi(scanner.nextDouble());
                    bangunRuang = tabung;
                    break;
                case 4:
                    Kerucut kerucut = new Kerucut();
                    System.out.print("Masukkan jari-jari: ");
                    kerucut.setJariJari(scanner.nextDouble());
                    System.out.print("Masukkan tinggi: ");
            }
        }
    }
}