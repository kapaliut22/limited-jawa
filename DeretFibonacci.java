import java.util.Scanner;

public class DeretFibonacci {

    // Metode rekursif untuk menghitung nilai Fibonacci ke-n
    public static int fibonacci(int n) {
        // Kasus dasar: Fibonacci dari 0 adalah 0, dan Fibonacci dari 1 adalah 1
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }
        // Kasus rekursif: Fibonacci(n) = Fibonacci(n-1) + Fibonacci(n-2)
        else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan jumlah deret Fibonacci yang ingin ditampilkan: ");
        int jumlah = scanner.nextInt();

        // Menampilkan deret Fibonacci
        System.out.println("Deret Fibonacci:");
        for (int i = 0; i < jumlah; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}