import java.util.ArrayList;
import java.util.Scanner;


public class TugasArray17 {
    public static void main(String[] args) {
        // Membuat ArrayList untuk menyimpan merk laptop
        ArrayList<String> merkLaptop = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            // Menampilkan menu
            System.out.println("\nMenu:");
            System.out.println("1. Menambahkan data nama merk laptop");
            System.out.println("2. Melihat daftar nama merk laptop");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan newline

            switch (pilihan) {
                case 1:
                    // Menambahkan data merk laptop
                    System.out.print("Masukkan merk laptop: ");
                    String merk = scanner.nextLine();
                    merkLaptop.add(merk);
                    System.out.println("Merk laptop '" + merk + "' telah ditambahkan.");
                    break;

                case 2:
                    // Melihat daftar merk laptop
                    System.out.println("Daftar merk laptop:");
                    if (merkLaptop.isEmpty()) {
                        System.out.println("Belum ada merk laptop yang ditambahkan.");
                    } else {
                        for (String m : merkLaptop) {
                            System.out.println("- " + m);
                        }
                    }
                    break;

                case 0:
                    // Keluar dari program
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih lagi.");
                    break;
            }
        } while (pilihan != 0);
    }
}

