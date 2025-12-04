// Mendefinisikan kelas dengan nama operator
public class operator {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        // Mendeklarasikan variabel 'var' bertipe integer dan menginisialisasinya dengan nilai 10
        int var = 10;

        // Mencetak nilai awal dari variabel 'var'
        System.out.println("var = " + var);

        // Menambahkan 10 ke nilai 'var' dan menyimpannya kembali ke 'var'
        var += 10;
        System.out.println("var += 10 = " + var);

        // Mengubah nilai 'var' menjadi 5
        var = 5;
        System.out.println("var = 5 = " + var);

        // Mengalikan nilai 'var' dengan 2
        var *= 2;
        System.out.println("var *= 2 = " + var);

        // Membagi nilai 'var' dengan 4
        var /= 4;
        System.out.println("var /= 4 = " + var);

        // Mengambil sisa dari pembagian nilai 'var' dengan 2
        var %= 2;
        System.out.println("var %= 2 = " + var);
    }
}