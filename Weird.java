import java.util.Scanner;

public class Weird {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input N
        System.out.print("Masukkan N (1-100): ");
        int N = scanner.nextInt();

        // Validasi input
        if (N < 1 || N > 100) {
            System.out.println("N harus antara 1 dan 100.");
        } else {
            // Memeriksa kondisi N
            if (N % 2 != 0) {
                System.out.println("weird");
            } else {
                if (N >= 2 && N <= 5) {
                    System.out.println("not weird");
                } else if (N >= 6 && N <= 20) {
                    System.out.println("weird");
                } else if ( N > 20 ) {
                    System.out.println("not weird");
                }
            }
        }
    }
}
