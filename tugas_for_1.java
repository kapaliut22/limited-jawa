import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class tugas_for_1 { // Mendefinisikan kelas dengan nama tugas_for_1
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input

        System.out.print("Masukkan nilai awal: "); // Mengarahkan pengguna untuk memasukkan nilai awal
        int nilaiAwal = input.nextInt(); // Membaca nilai awal yang dimasukkan oleh pengguna

        System.out.print("Masukkan nilai kelipatan: "); // Mengarahkan pengguna untuk memasukkan nilai kelipatan
        int kelipatan = input.nextInt(); // Membaca nilai kelipatan yang dimasukkan oleh pengguna

        System.out.print("Masukkan batas perulangan: "); // Mengarahkan pengguna untuk memasukkan batas perulangan
        int batas = input.nextInt(); // Membaca batas perulangan yang dimasukkan oleh pengguna

        System.out.println("Deret bilangan:"); // Menampilkan judul deret bilangan
        for (int i = nilaiAwal; i <= batas; i += kelipatan) { // Perulangan dari nilaiAwal hingga batas
            System.out.print(i + " "); // Mencetak nilai i pada setiap iterasi
        }
    }
}
