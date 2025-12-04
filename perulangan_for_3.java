// Mendefinisikan kelas dengan nama perulangan_for_3
public class perulangan_for_3 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        // Menampilkan pesan bahwa program akan mencetak bilangan ganjil
        System.out.println("Bilangan GANJIL");
        
        // Memulai perulangan dari 1 hingga 100
        for (int i = 1; i <= 100; i++) {
            // Memeriksa apakah i adalah bilangan ganjil
            if (i % 2 == 1) {
                // Mencetak i jika ganjil
                System.out.print(i + " ");
            }
        }
    }
}
