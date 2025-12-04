// Mendefinisikan kelas dengan nama perintahcontinue_1
public class perintahcontinue_1 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Memulai loop for yang dimulai dari i = 1 hingga i <= 20
        for (int i = 1; i <= 20; i++) {
            // Memeriksa apakah i adalah bilangan ganjil
            if (i % 2 != 0) {
                // Jika i ganjil, lewati iterasi ini dan lanjutkan ke iterasi berikutnya
                continue;
            }
            // Mencetak nilai i diikuti dengan tab
            System.out.print(i + "\t");
        }
    }
}