// Mendefinisikan kelas dengan nama perintahcontinue
public class perintahcontinue {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Memulai loop for yang dimulai dari i = 1 hingga i <= 10
        for (int i = 1; i <= 10; i++) {
            // Memeriksa apakah i sama dengan 5
            if (i == 5) {
                // Jika i sama dengan 5, lewati iterasi ini dan lanjutkan ke iterasi berikutnya
                continue;
            }
            //menampilkan output yang ada didalam double quotes
            System.out.print(i + "\t");
        }
    }
}
