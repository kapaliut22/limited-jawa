public class perulanganbersarang_2 { // Mendefinisikan kelas dengan nama perulanganbersarang_2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        // Loop pertama untuk kontrol baris
        for (int i = 1; i <= 5; i++) { 
            // Loop kedua untuk kontrol kolom
            for (int j = 1; j <= 5; j++) { 
                System.out.print(i + "\t"); // Mencetak nilai i diikuti oleh tab
            }
            System.out.println(); // Pindah ke baris berikutnya setelah mencetak kolom
        }
    }
}
