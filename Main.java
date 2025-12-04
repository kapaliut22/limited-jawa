// Abstract class Binatang
abstract class Binatang {
    protected String nama;

    // Konstruktor untuk inisialisasi nama binatang
    public Binatang(String nama) {
        this.nama = nama;
    }

    // Method abstrak suara() yang harus diimplementasikan oleh kelas turunan
    abstract void suara();

    // Method untuk menampilkan informasi binatang
    public void info() {
        System.out.println("Binatang: " + nama);
        suara();
    }
}

// Kelas Kucing turunan dari Binatang
class Kucing extends Binatang {
    public Kucing(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println("Suara: Meong...");
    }
}

// Kelas Gajih turunan dari Binatang
class Gajih extends Binatang {
    public Gajih(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println("Suara: Gajih Gajih...");
    }
}

// Kelas Burung turunan dari Binatang
class Burung extends Binatang {
    public Burung(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println("Suara: Ciap Ciiap...");
    }
}

// Kelas Kelinci turunan dari Binatang
class Kelinci extends Binatang {
    public Kelinci(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println("Suara: Sss Sss...");
    }
}

// Kelas Bonbin turunan dari Binatang
class Bonbin extends Binatang {
    public Bonbin(String nama) {
        super(nama);
    }

    @Override
    void suara() {
        System.out.println("Suara: Oooo Oooo...");
    }
}

public class Main {
    public static void main(String[] args) {
        // Membuat objek dari masing-masing binatang
        Binatang kucing = new Kucing("Tommy");
        Binatang gajih = new Gajih("Gajih A");
        Binatang burung = new Burung("Cica");
        Binatang kelinci = new Kelinci("Kelinci B");
        Binatang bonbin = new Bonbin("Bonbin X");

        // Menampilkan informasi dan suara dari setiap binatang
        kucing.info();
        gajih.info();
        burung.info();
        kelinci.info();
        bonbin.info();
    }
}