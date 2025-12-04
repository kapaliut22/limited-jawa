public class OperatorString_14 {
    public static void main(String[] args) {
        // String yang akan diubah
        String kalimat = "Aksara Jawa Hanacaraka Padajayanya";

        // Mengubah huruf 'a' atau 'A' menjadi 'o' atau 'O'
        String hasil = ubahHuruf(kalimat);

        // Menampilkan hasil
        System.out.println("Kalimat Asli: " + kalimat);
        System.out.println("Kalimat Setelah Diubah: " + hasil);
    }

    // Fungsi untuk mengubah huruf 'a' atau 'A' menjadi 'o' atau 'O'
    public static String ubahHuruf(String kalimat) {
        // Menggunakan metode replaceAll untuk mengganti huruf
        return kalimat.replaceAll("(?i)a", "o"); // ?i untuk case-insensitive
    }
}
