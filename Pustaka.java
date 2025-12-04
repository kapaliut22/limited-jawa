// Kelas Pustaka
public class Pustaka {
    // Atribut
    private int id;             // ID buku
    private String judul;       // Judul buku
    private int jumlah;         // Jumlah buku

    // Constructor
    public Pustaka(int id, String judul, int jumlah) {
        this.id = id;
        this.judul = judul;
        this.jumlah = jumlah;
    }

    // Method untuk mendapatkan ID
    public int getId() {
        return id;
    }

    // Method untuk mendapatkan Judul
    public String getJudul() {
        return judul;
    }

    // Method untuk mendapatkan Jumlah
    public int getJumlah() {
        return jumlah;
    }

    // Method untuk menampilkan informasi buku
    public void tampilkanInfo() {
        System.out.println("ID: " + id);
        System.out.println("Judul: " + judul);
        System.out.println("Jumlah: " + jumlah);
    }

    // Main method untuk menjalankan program
    public static void main(String[] args) {
        // Membuat objek Pustaka
        Pustaka buku = new Pustaka(101, "Habis Gelap Terbitlah Terang", 10);

        // Menampilkan informasi buku
        buku.tampilkanInfo();
    }
}