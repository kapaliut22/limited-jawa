public class tugas_5 { // Mendefinisikan kelas dengan nama tugas_5
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        final String NAMATOKO = "Parfum PakVincen"; // Mendeklarasikan konstanta untuk nama toko
        final int HARGAPOKOK = 50000; // Mendeklarasikan konstanta untuk harga pokok

        int hargaPromo = HARGAPOKOK - 10000; // Menghitung harga setelah promo
        int hargaReseller = HARGAPOKOK - 20000; // Menghitung harga untuk reseller

        // Menampilkan data
        System.out.println(NAMATOKO); // Mencetak nama toko
        System.out.println(HARGAPOKOK); // Mencetak harga pokok
        System.out.println(hargaPromo); // Mencetak harga setelah promo
        System.out.println(hargaReseller); // Mencetak harga untuk reseller
    }
}
