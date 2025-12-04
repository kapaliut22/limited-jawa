import java.util.Scanner; // Mengimpor kelas Scanner dari paket java.util untuk membaca input dari pengguna

public class tugasperulanganbersarang_3 { // Mendefinisikan kelas dengan nama tugasperulanganbersarang_3
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input dari pengguna
        System.out.print("Masukkan nilai: "); // Mencetak pesan untuk meminta pengguna memasukkan nilai
        int n = scanner.nextInt(); // Membaca input pengguna sebagai integer dan menyimpannya dalam variabel n

        System.out.print("Bilangan prima dari 1 hingga " + n + ":"); // Mencetak pesan untuk menunjukkan batas atas bilangan prima
        for (int i = 2; i <= n; i++) { // Loop dari 2 hingga n untuk memeriksa setiap bilangan
            if (isPrima(i)) { // Memanggil metode isPrima untuk memeriksa apakah i adalah bilangan prima
                System.out.print(i + " "); // Mencetak bilangan prima jika isPrima mengembalikan true
            }
        }
    }
    
    // Metode untuk memeriksa apakah suatu angka adalah bilangan prima
    public static boolean isPrima(int num) {
        if (num < 2) { // Bilangan kurang dari 2 bukan bilangan prima
            return false; 
        }
        // Memeriksa apakah num dapat dibagi oleh angka dari 2 hingga akar kuadrat dari num
        for (int i = 2; i <= Math.sqrt(num); i++) { 
            if (num % i == 0) { // Jika num habis dibagi i, berarti num bukan bilangan prima
                return false; 
            }
        }
        return true; // Jika tidak ada pembagi yang ditemukan, num adalah bilangan prima
    }
}
