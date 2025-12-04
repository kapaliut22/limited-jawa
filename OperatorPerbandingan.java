public class OperatorPerbandingan {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        // Deklarasi variabel boolean untuk menyimpan hasil perbandingan
        boolean hasilperbandingan;
        
        // Deklarasi dan inisialisasi dua variabel integer
        int a = 10; // Variabel a diinisialisasi dengan nilai 10
        int b = 15; // Variabel b diinisialisasi dengan nilai 15

        // Menampilkan nilai a dan b
        System.out.println("nilai a = " + a + "\nnilai b = " + b + "\n");

        // Membandingkan apakah a sama dengan b
        hasilperbandingan = a == b; // Operator == digunakan untuk membandingkan kesetaraan
        System.out.println("a == b ? " + hasilperbandingan); // Output: false karena 10 tidak sama dengan 15

        // Menampilkan apakah a tidak sama dengan b
        hasilperbandingan = a != b; // Operator != digunakan untuk membandingkan ketidaksamaan
        System.out.println("a != b ? " + hasilperbandingan); // Output: true karena 10 tidak sama dengan 15

        // Membandingkan apakah a lebih besar dari b
        hasilperbandingan = a > b; // Operator > digunakan untuk membandingkan apakah a lebih besar dari b
        System.out.println("a > b ? " + hasilperbandingan); // Output: false karena 10 tidak lebih besar dari 15

        // Menampilkan apakah a lebih kecil dari b
        hasilperbandingan = a < b; // Operator < digunakan untuk membandingkan apakah a lebih kecil dari b
        System.out.println("a < b ? " + hasilperbandingan); // Output: true karena 10 lebih kecil dari 15

        // Menampilkan apakah a lebih besar sama dengan b
        hasilperbandingan = a >= b; // Operator >= digunakan untuk membandingkan apakah a lebih besar atau sama dengan b
        System.out.println("a >= b ? " + hasilperbandingan); // Output: false karena 10 tidak lebih besar atau sama dengan 15

        // Menampilkan apakah a lebih kecil sama dengan b
        hasilperbandingan = a <= b; // Operator <= digunakan untuk membandingkan apakah a lebih kecil atau sama dengan b
        System.out.println("a <= b ? " + hasilperbandingan); // Output: true karena 10 lebih kecil atau sama dengan 15
    }
}
