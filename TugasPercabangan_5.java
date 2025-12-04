import java.util.Scanner;

public class TugasPercabangan_5 {
    public static void main(String[] args) {
        // Biaya administrasi
        final int BIAYA_ADMINISTRASI = 10000;
        // Biaya per kWh
        int biayaPerKwh;
        
        // Membuat Scanner untuk input
        Scanner scanner = new Scanner(System.in);
        
        // Meminta input penggunaan kWh
        System.out.print("Masukkan penggunaan listrik (kWh): ");
        int penggunaan = scanner.nextInt();
        
        // Menentukan biaya per kWh berdasarkan penggunaan
        if (penggunaan <= 100) {
            biayaPerKwh = 1500;
        } else if (penggunaan <= 500) {
            biayaPerKwh = 2000;
        } else {
            biayaPerKwh = 2500;
        }
        // Menghitung total biaya
        int totalBiaya = (biayaPerKwh * penggunaan) + BIAYA_ADMINISTRASI;
        // Menampilkan total biaya yang harus dibayarkan
        System.out.println("Total biaya yang harus dibayarkan: Rp " + totalBiaya);
    }
}
