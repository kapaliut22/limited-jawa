// Mendefinisikan kelas dengan nama perintahbreak_1
public class perintahbreak_1 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Memulai loop for yang dimulai dari i = 1 hingga i <= 10
        for (int i = 1; i <= 10; i++) {
            
            // Memeriksa apakah nilai i sama dengan 6
            if (i == 6) {
                // Jika i sama dengan 6, keluar dari loop
                break;
            }
            
            // Mencetak nilai i diikuti dengan tab
            System.out.print(i + "\t");
        }
    }
}

