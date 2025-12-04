public class OperatorPerbandingan_2 {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {

        // Mendeklarasikan variabel karakter untuk perbandingan
        char B = 'B'; // Mendefinisikan karakter B
        char Z = 'Z'; // Mendefinisikan karakter Z
        char b = 'b'; // Mendefinisikan karakter b (huruf kecil)

        // Membandingkan huruf kapital B dengan Z
        System.out.println("Apakah B > Z ? " + (B > Z)); // Memeriksa apakah B lebih besar dari Z
        System.out.println("Apakah B < Z ? " + (B < Z)); // Memeriksa apakah B lebih kecil dari Z

        // Membandingkan huruf kecil b dengan huruf besar B
        System.out.println("Apakah b == B ? " + (b == B)); // Memeriksa apakah b sama dengan B
        System.out.println("Apakah b > B ? " + (b > B)); // Memeriksa apakah b lebih besar dari B
    }
}
