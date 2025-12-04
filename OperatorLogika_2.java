// Mendefinisikan kelas dengan nama OperatorLogika_2
public class OperatorLogika_2 { 
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        // Mendeklarasikan dan menginisialisasi variabel boolean
        boolean a = true;  // Variabel a diinisialisasi dengan nilai true
        boolean b = false; // Variabel b diinisialisasi dengan nilai false

        // Menggunakan operator logika OR (||) untuk mengevaluasi ekspresi
        System.out.println(a || a); // true || true --> output: true
        // Kedua operand adalah true, sehingga hasilnya adalah true.

        System.out.println(a || b); // true || false --> output: true
        // Salah satu operand (a) adalah true, sehingga hasilnya adalah true.

        System.out.println(b || a); // false || true --> output: true
        // Salah satu operand (a) adalah true, sehingga hasilnya adalah true.

        System.out.println(b || b); // false || false --> output: false
        // Kedua operand adalah false, sehingga hasilnya adalah false.
    }
}