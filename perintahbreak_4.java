// Mendefinisikan kelas dengan nama perintahbreak_4
public class perintahbreak_4 {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        
        // Inisialisasi variabel untuk deret Fibonacci
        int deret = 1;                 // Bilangan saat ini dalam deret
        int deretsebelumnya = 1;      // Bilangan sebelumnya dalam deret
        int penjumlah = 0;            // Menyimpan nilai deret sebelumnya untuk perhitungan

        // Memulai loop while yang akan berjalan terus menerus
        while (true) {
            // Mencetak bilangan saat ini dalam deret
            System.out.print(deret + " ");
            
            // Menghitung nilai deret berikutnya
            deret = deretsebelumnya + penjumlah; // Deret adalah penjumlahan dari deret sebelumnya dan penjumlah
            penjumlah = deretsebelumnya;          // Memperbarui penjumlah untuk iterasi berikutnya
            deretsebelumnya = deret;              // Memperbarui deretsebelumnya untuk iterasi berikutnya
            
            // Memeriksa apakah deret telah mencapai atau melebihi 200
            if (deret >= 200) {
                break; // Jika ya, keluar dari loop
            }
        }
    }
}

