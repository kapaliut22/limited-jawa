public class OperatorString_13 {
    public static void main(String[] args) {
        // Kata yang akan dibalik
        String kata = "hummasoft";

        // Menggunakan metode untuk membalik kata
        String kataTerbalik = balikKata(kata);

        // Menampilkan hasil
        System.out.println("Kata Asli: " + kata);
        System.out.println("Kata Setelah Dibalik: " + kataTerbalik);
    }

    // Fungsi untuk membalik kata
    public static String balikKata(String kata) {
        // Mengubah string menjadi array karakter
        char[] karakterArray = kata.toCharArray();

        // Membuat array untuk menyimpan karakter yang dibalik
        char[] karakterTerbalik = new char[karakterArray.length];

        // Mengisi array karakter terbalik
        for (int i = 0; i < karakterArray.length; i++) {
            karakterTerbalik[i] = karakterArray[karakterArray.length - 1 - i];
        }

        // Mengubah array karakter terbalik kembali menjadi string
        return new String(karakterTerbalik);
    }
}
