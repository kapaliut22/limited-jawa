import java.util.Scanner;

public class angkarandom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Inputkan angka: ");
        
        // Menampilkan 5 angka random kelipatan 5 dari 1 hingga 100
        for (int i = 0; i < 5; i++) {
            // Menghasilkan angka random kelipatan 5 antara 1 dan 100
            int angka = (input.nextInt(20) + 1) * 5; // input.nextInt(20) + 1) menghasilkan angka antara 1 hingga 20, lalu dikali 5
            
            // Menentukan status berdasarkan angka yang dihasilkan
            String status = "";
            if (angka <= 60) {
                status = "Kurang";
            } else if (angka >= 60 && angka <= 70) {
                status = "Cukup";
            } else if (angka > 70 && angka <= 80) {
                status = "Baik";
            } else if (angka > 80) {
                status = "Luar Biasa";
            }

            // Menampilkan angka dan statusnya
            System.out.println(angka + " " + status);
        }
    }
}
