// Mendefinisikan kelas dengan nama OperatorBitwise
public class OperatorBitwise {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        // Mendeklarasikan dan menginisialisasi variabel dengan tipe data integer
        int a = 10; // Variabel a diinisialisasi dengan nilai 10
        int b = 12; // Variabel b diinisialisasi dengan nilai 12
        int hasil;  // Mendeklarasikan variabel hasil untuk menyimpan hasil operasi bitwise

        // Melakukan operasi AND bitwise antara a dan b
        hasil = a & b; // Operator & melakukan AND bitwise
        // Mencetak hasil operasi AND
        System.out.println("Hasil dari a & b = " + hasil);

        // Melakukan operasi OR bitwise antara a dan b
        hasil = a | b; // Operator | melakukan OR bitwise
        // Mencetak hasil operasi OR
        System.out.println("Hasil dari a | b = " + hasil); // Hasil seharusnya 14

        // Melakukan operasi XOR bitwise antara a dan b
        hasil = a ^ b; // Operator ^ melakukan XOR bitwise
        // Mencetak hasil operasi XOR
        System.out.println("Hasil dari a ^ b = " + hasil); // Hasil seharusnya 6

        // Melakukan operasi NOT bitwise pada a
        hasil = ~a; // Operator ~ melakukan NOT bitwise
        // Mencetak hasil operasi NOT
        System.out.println("Hasil dari ~a = " + hasil); // Hasil seharusnya -11

        // Melakukan operasi shift left pada a (menggeser bit ke kiri sebanyak 1 posisi)
        hasil = a << 1; // Operator << melakukan shift left
        // Mencetak hasil operasi shift left
        System.out.println("Hasil dari a << 1 = " + hasil); // Hasil seharusnya 20

        // Melakukan operasi shift right pada a (menggeser bit ke kanan sebanyak 1 posisi)
        hasil = a >> 1; // Operator >> melakukan shift right
        // Mencetak hasil operasi shift right
        System.out.println("Hasil dari a >> 1 = " + hasil); // Hasil seharusnya 5
    }
}
