import java.util.Scanner;

public class tugas_no_7 {

    public static int reverse(int x) {
        int reversed = 0;
        while (x != 0) {
            // Mendapatkan digit terakhir dari angka x
            int digit = x % 10;
            // Memindahkan digit ke tempat yang sesuai pada reversed
            reversed = reversed * 10 + digit;
            
            // Pengecekan overflow (apakah hasilnya melebihi batas integer)
            if (reversed > Integer.MAX_VALUE || reversed < Integer.MIN_VALUE) {
                return 0; // Jika overflow, kembalikan 0
            }
            
            // Menghapus digit terakhir dari x
            x /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Menerima input integer
        System.out.print("Masukkan angka: ");
        int num = scanner.nextInt();

        // Memanggil fungsi reverse dan menampilkan hasilnya
        int result = reverse(num);
        System.out.println("Hasil pembalikan angka: " + result);
    }
}