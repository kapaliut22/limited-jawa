import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugaspercangan_1 { // Mendefinisikan kelas dengan nama tugaspercangan_1
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna

        System.out.print("Masukkan sebuah bilangan bulat: "); // Mencetak pesan untuk meminta pengguna memasukkan bilangan bulat
        int bilangan = input.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel bilangan
        
        // Memeriksa apakah bilangan lebih besar dari 0
        if (bilangan > 0) { 
            System.out.println("Bilangan tersebut adalah bilangan positif."); // Mencetak bahwa bilangan positif
        } 
        // Memeriksa apakah bilangan kurang dari 0
        else if (bilangan < 0) { 
            System.out.println("Bilangan tersebut adalah bilangan negatif."); // Mencetak bahwa bilangan negatif
        } 
        // Jika bilangan tidak lebih besar dari 0 dan tidak kurang dari 0, maka bilangan tersebut adalah nol
        else { 
            System.out.println("Bilangan tersebut adalah nol."); // Mencetak bahwa bilangan tersebut adalah nol
        }
    }
}
