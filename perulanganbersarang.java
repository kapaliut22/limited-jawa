public class perulanganbersarang { // Mendefinisikan kelas dengan nama perulanganbersarang
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        // Loop untuk mengontrol jumlah baris
        for (int i = 1; i <= 5; i++) {
            // Loop untuk mencetak angka dari 1 hingga 5 di setiap baris
            for (int j = 1; j <= 5; j++) {
                System.out.print(j + " "); // Mencetak angka j di setiap iterasi loop kedua
            }
            System.out.println(); // Pindah ke baris berikutnya setelah mencetak angka di baris yang sama
        }
    }
}
