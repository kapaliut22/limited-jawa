// Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna
import java.util.Scanner; 

// Mendefinisikan kelas dengan nama operatorBitwise_2
public class operatorBitwise_2 {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari pengguna
        Scanner input = new Scanner(System.in);
        
        // Menampilkan pesan untuk meminta pengguna memasukkan nilai A
        System.out.print("Masukan nilai A: ");
        // Membaca input dari pengguna dan menyimpannya dalam variabel a
        int a = input.nextInt();
        
        // Menampilkan pesan untuk meminta pengguna memasukkan nilai B
        System.out.print("Masukan nilai B: ");
        // Membaca input dari pengguna dan menyimpannya dalam variabel b
        int b = input.nextInt();

        // Mendeklarasikan variabel untuk menyimpan hasil operasi bitwise
        int hasil;

        // Melakukan operasi AND bitwise antara a dan b
        hasil = a & b;
        // Mencetak hasil operasi AND
        System.out.println("Hasil dari a & b = " + hasil);

        // Melakukan operasi OR bitwise antara a dan b
        hasil = a | b;
        // Mencetak hasil operasi OR
        System.out.println("Hasil dari a | b = " + hasil);

        // Melakukan operasi XOR bitwise antara a dan b
        hasil = a ^ b;
        // Mencetak hasil operasi XOR
        System.out.println("Hasil dari a ^ b = " + hasil);

        // Melakukan operasi NOT bitwise pada a
        hasil = ~a;
        // Mencetak hasil operasi NOT
        System.out.println("Hasil dari ~a = " + hasil);

        // Melakukan operasi shift left pada a (menggeser bit ke kiri sebanyak 2 posisi)
        hasil = a << 2; 
        // Mencetak hasil operasi shift left
        System.out.println("Hasil dari a << 2 = " + hasil);

        // Melakukan operasi shift right pada a (menggeser bit ke kanan sebanyak 2 posisi)
        hasil = a >> 2; 
        // Mencetak hasil operasi shift right
        System.out.println("Hasil dari a >> 2 = " + hasil);
    }
}
