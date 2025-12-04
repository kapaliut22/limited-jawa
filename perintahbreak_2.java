// Mendefinisikan kelas dengan nama perintahbreak_2
public class perintahbreak_2 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Memulai loop for yang dimulai dari i = 1 dan terus berjalan selama i > 0
        for (int i = 1; i > 0; i++) {
            
            // Memeriksa apakah nilai i sama dengan 11
            if (i == 11) {
                // Jika i sama dengan 11, keluar dari loop
                break;
            }
            
            // Mencetak nilai i diikuti dengan tab
            System.out.print(i + "\t");
        }
    }
}

