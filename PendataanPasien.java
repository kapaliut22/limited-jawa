 import java.util.Scanner;

class Pasien {
    private String nama;
    private String ktp;
    private String dokter;

    public Pasien(String nama, String ktp, String dokter) {
        this.nama = nama;
        this.ktp = ktp;
        this.dokter = dokter;
    }

    public String getNama() {
        return nama;
    }

    public String getKtp() {
        return ktp;
    }

    public String getDokter() {
        return dokter;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setDokter(String dokter) {
        this.dokter = dokter;
    }

    @Override
    public String toString() {
        return "Nama: " + nama + ", KTP: " + ktp + ", Dokter: " + dokter;
    }
}

public class PendataanPasien {
    private static Pasien[] pasienArray = new Pasien[100]; // Array untuk menyimpan data pasien
    private static int count = 0; // Jumlah pasien yang terdaftar

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Input Data Pasien");
            System.out.println("2. Update Data Pasien");
            System.out.println("3. View Data Pasien");
            System.out.println("4. Exit");
            System.out.print("Pilih menu (1-4): ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Mengkonsumsi newline

            switch (pilihan) {
                case 1:
                    inputData(scanner);
                    break;
                case 2:
                    inputData(scanner);
                    break;
                case 3:
                    inputData(scanner);
                    break;
                case 4:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih lagi.");
            }
        } while (pilihan != 4);
    }

    private static void inputData(Scanner scanner) {
        if (count < pasienArray.length) {
            System.out.print("Masukkan nama pasien: ");
            String nama = scanner.nextLine();
            System.out.print("Mas Pasien");
        }
    }
    
}
