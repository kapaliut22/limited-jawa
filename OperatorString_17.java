import java.util.Scanner;

public class OperatorString_17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Mengambil input nama depan
        System.out.print("Masukkan nama depan: ");
        String namaDepan = scanner.nextLine();

        // Mengambil input nama belakang
        System.out.print("Masukkan nama belakang: ");
        String namaBelakang = scanner.nextLine();

        // Menggabungkan nama depan dan nama belakang
        String namaLengkap = namaDepan + " " + namaBelakang;

        // Mengambil input alamat
        System.out.print("Masukkan alamat: ");
        String alamat = scanner.nextLine();

        // Membuat kalimat alamat lengkap
        String alamatLengkap = "Alamat: " + alamat + " (" + namaLengkap + ") di Karangploso Malang";

        // Mengubah nama lengkap dengan huruf besar dan kecil secara bergantian
        String namaLengkapBergantian = ubahHurufBergantian(namaLengkap);

        // Mengubah kalimat alamat dengan huruf besar dan kecil secara bergantian
        String alamatBergantian = ubahHurufBergantian(alamatLengkap);

        // Menampilkan hasil
        System.out.println("\nNama Lengkap: " + namaLengkapBergantian);
        System.out.println("Alamat Lengkap: " + alamatBergantian);
        
        scanner.close();
    }

    // Fungsi untuk mengubah huruf menjadi bergantian besar dan kecil
    public static String ubahHurufBergantian(String input) {
        StringBuilder sb = new StringBuilder();
        boolean isUpper = true; // Awal huruf pertama adalah besar

        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                if (isUpper) {
                    sb.append(Character.toUpperCase(c)); // Ubah ke huruf besar
                } else {
                    sb.append(Character.toLowerCase(c)); // Ubah ke huruf kecil
                }
                isUpper = !isUpper; // Ganti status untuk huruf berikutnya
            } else {
                sb.append(c); // Jika bukan huruf, tambahkan karakter tanpa perubahan
            }
        }

        return sb.toString();
    }
}
