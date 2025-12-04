// Mendefinisikan kelas dengan nama perintahcontinue_2
public class perintahcontinue_2 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Memulai loop for yang dimulai dari i = 1 hingga i <= 20
        for (int i = 1; i <= 5; i++) {
            // Memeriksa apakah i berada dalam rentang 6 hingga 15
            if (i >= 6 && i <= 15) {
                // Jika i dalam rentang tersebut, lewati iterasi ini dan lanjutkan ke iterasi berikutnya
                continue;
            }
            // Mencetak nilai i diikuti dengan tab
            System.out.print(i + "\t");
        }
    }
}
