
    // Kelas Mobil
public class Mobil {
    // Atribut
    private int kecepatan; // Kecepatan dalam km/h
    private int roda;      // Jumlah roda
    private String tipe;   // Tipe mobil

    // Setter untuk kecepatan
    public void setKecepatan(int kecepatan) {
        this.kecepatan = kecepatan;
    }

    // Getter untuk kecepatan
    public int getKecepatan() {
        return kecepatan;
    }

    // Setter untuk roda
    public void setRoda(int roda) {
        this.roda = roda;
    }

    // Getter untuk roda
    public int getRoda() {
        return roda;
    }

    // Setter untuk tipe
    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    // Getter untuk tipe
    public String getTipe() {
        return tipe;
    }

    // Method untuk menampilkan informasi mobil
    public void tampilkanInfo() {
        System.out.println("Tipe Mobil: " + tipe);
        System.out.println("Kecepatan: " + kecepatan + " km/h");
        System.out.println("Jumlah Roda: " + roda);
    }

    // Main method untuk menjalankan program
    public static void main(String[] args) {
        // Membuat objek Mobil Avanza
        Mobil avanza = new Mobil();
        
        // Mengatur atribut mobil Avanza
        avanza.setKecepatan(270);
        avanza.setRoda(4);
        avanza.setTipe("CUV");

        // Menampilkan informasi mobil Avanza
        avanza.tampilkanInfo();
    }
}

