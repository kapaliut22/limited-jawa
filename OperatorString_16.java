public class OperatorString_16 {
    public static void main(String[] args) {
        // Kalimat yang akan diperiksa
        String kalimat = "Siswa kelas industri sangat antusias untuk belajar di hari sabtu";

        // Menghitung jumlah huruf 's' dan 'S'
        int jumlahHurufS = hitungHurufS(kalimat);

        // Menampilkan hasil
        System.out.println("Kalimat: " + kalimat);
        System.out.println("Jumlah huruf 's' dan 'S': " + jumlahHurufS);
    }

    // Fungsi untuk menghitung jumlah huruf 's' dan 'S'
    public static int hitungHurufS(String kalimat) {
        int count = 0;

        // Mengubah kalimat menjadi karakter array
        char[] karakterArray = kalimat.toCharArray();

        // Menghitung jumlah huruf 's' dan 'S'
        for (char c : karakterArray) {
            if (c == 's' || c == 'S') {
                count++;
            }
        }

        return count;

    }
}
