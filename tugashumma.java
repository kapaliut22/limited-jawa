import java.util.Scanner;

public class tugashumma {
    public static void main(String[] args) {
        String nama;
        int umur;
        String email;
        boolean pembayaran = false;

        // Scanner untuk input
        Scanner scanner = new Scanner(System.in);

        // Input Data
        System.out.print("Masukkan Nama Anda: ");
        nama = scanner.nextLine();

        System.out.print("Masukkan Umur Anda: ");
        umur = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Masukkan Email Anda: ");
        email = scanner.nextLine();

        System.out.print("Apakah Anda sudah melakukan pembayaran? (ya/tidak): ");
        String pembayaranInput = scanner.nextLine();

        // Memeriksa status pembayaran
        if (pembayaranInput.equalsIgnoreCase("ya")) {
            pembayaran = true;
        }

        // Validasi input
        if (umur < 18) {
            System.out.println("Pendaftaran gagal: Anda harus berusia minimal 18 tahun.");
        } else if (!validasiEmail(email)) {
            System.out.println("Pendaftaran gagal: Format email tidak valid.");
        } else if (!pembayaran) {
            System.out.println("Pendaftaran gagal: Pembayaran belum dilakukan.");
        } else {
            System.out.println("Terima kasih " + nama + ", Anda telah berhasil mendaftar untuk seminar! " +
                               "Konfirmasi telah dikirim ke " + email + ".");
        }

        scanner.close();
    }

    // Fungsi untuk memvalidasi email
    private static boolean validasiEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
}
