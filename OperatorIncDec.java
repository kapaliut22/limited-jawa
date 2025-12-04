// Mendefinisikan kelas dengan nama OperatorIncDec
public class OperatorIncDec {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        // Mendeklarasikan dan menginisialisasi variabel dengan tipe data integer
        int a = 10; // Variabel a diinisialisasi dengan nilai 10
        int b = 8;  // Variabel b diinisialisasi dengan nilai 8
        int c = 6;  // Variabel c diinisialisasi dengan nilai 6
        int d = 15; // Variabel d diinisialisasi dengan nilai 15

        // Mencetak nilai a, kemudian menambahkan 1 ke a setelah pencetakan (post-increment)
        System.err.println("nilai a = " + a++); // Menggunakan System.err untuk output kesalahan
        // Nilai a yang ditampilkan adalah 10, tapi a akan bertambah menjadi 11 setelah ini

        // Mencetak nilai b, kemudian menambahkan 1 ke b sebelum pencetakan (pre-increment)
        System.out.println("nilai b = " + ++b); // b akan menjadi 9 sebelum dicetak
        // Nilai b yang ditampilkan adalah 9

        // Mencetak nilai c, kemudian mengurangi 1 dari c setelah pencetakan
        System.out.println("nilai c = " + c--); // Nilai c yang ditampilkan adalah 6, tapi c akan berkurang menjadi 5 setelah ini

        // Mencetak nilai d, kemudian mengurangi 1 dari d sebelum pencetakan 
        System.out.println("nilai d = " + --d); // d akan menjadi 14 sebelum dicetak
        // Nilai d yang ditampilkan adalah 14
    }
}

