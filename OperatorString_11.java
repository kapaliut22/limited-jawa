import java.util.Scanner;

public class OperatorString_11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        // Mengambil input kalimat dari pengguna
        System.out.print("Masukkan kalimat: ");
        String kalimat = scanner.nextLine(); // Membaca kalimat yang dimasukkan pengguna

        // Memisahkan kalimat menjadi array kata
        String[] kataArray = kalimat.split(" "); // Memisahkan kalimat berdasarkan spasi

        // Mengambil nomor karakter yang ingin ditampilkan
        System.out.print("Masukkan nomor karakter yang ingin ditampilkan (1 untuk karakter pertama): ");
        int nomorKarakter = scanner.nextInt(); // Membaca nomor karakter yang diinginkan

        // Membuat StringBuilder untuk menyimpan hasil
        StringBuilder hasil = new StringBuilder();

        // Mengulangi setiap kata dalam array kataArray
        for (String kata : kataArray) {
            // Memeriksa apakah nomor karakter valid
            if (nomorKarakter > 0 && nomorKarakter <= kata.length()) {
                // Menambahkan karakter yang dipilih ke hasil
                hasil.append(kata.charAt(nomorKarakter - 1)); // Menggunakan -1 karena indeks dimulai dari 0
            } else {
                // Jika nomor karakter tidak valid, tambahkan karakter kosong
                hasil.append(""); // Atau bisa menggunakan hasil.append(" ") untuk menambahkan spasi
            }
        }

        // Menampilkan hasil
        System.out.println("Hasil: " + hasil.toString());
    }
}
