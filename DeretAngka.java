import java.util.Scanner;

public class DeretAngka {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan jumlah deret yang ingin ditampilkan: ");
        int jumlah = scanner.nextInt();

        // Memastikan jumlah deret yang diminta valid
        if (jumlah <= 0) {
            System.out.println("Jumlah deret harus lebih besar dari 0.");
            return;
        }

        // Array untuk menyimpan deret
        int[] deret = new int[jumlah];

        // Inisialisasi nilai pertama
        if (jumlah >= 1) {
            deret[0] = 3; // Nilai pertama
        }
        if (jumlah >= 2) {
            deret[1] = 5; // Nilai kedua
        }

        // Menghitung nilai deret selanjutnya
        for (int i = 2; i < jumlah; i++) {
            deret[i] = deret[i - 1] + deret[i - 2] + (i - 1);
        }

        // Menampilkan deret
        System.out.println("Deret angka:");
        for (int i = 0; i < jumlah; i++) {
            System.out.print(deret[i] + " ");
        }
    }
}

