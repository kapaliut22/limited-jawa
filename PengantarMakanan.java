import java.util.Scanner;

public class PengantarMakanan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Menampilkan pesan dan mendapatkan input jarak dari pengguna
        System.out.print("Masukkan jarak dari Toko ke Tempat 1: ");
        double jarakTokoKeTempat1 = input.nextDouble();

        System.out.print("Masukkan jarak dari Tempat 1 ke Tempat 2: ");
        double jarakTempat1KeTempat2 = input.nextDouble();

        System.out.print("Masukkan jarak dari Tempat 2 ke Tempat 3: ");
        double jarakTempat2KeTempat3 = input.nextDouble();

        System.out.print("Masukkan jarak dari Tempat 3 ke Tempat 4: ");
        double jarakTempat3KeTempat4 = input.nextDouble();

        // Menghitung total jarak perjalanan
        double totalJarak = jarakTokoKeTempat1 + jarakTempat1KeTempat2 + 
                            jarakTempat2KeTempat3 + jarakTempat3KeTempat4;

        // Konsumsi bahan bakar: 1 liter untuk 2.5 kilometer
        double konsumsiPerLiter = 2.5; // kilometer per liter

        // Menghitung total liter bensin yang dibutuhkan
        double totalBensinDibutuhkan = totalJarak / konsumsiPerLiter;

        // Menampilkan hasil tanpa printf
        System.out.println("Total jarak yang ditempuh: " + totalJarak + " kilometer");
        System.out.println("Total bensin yang dibutuhkan: " + totalBensinDibutuhkan + " liter");

    }
}
