import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Switch_3 { // Mendefinisikan kelas dengan nama Switch_3
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk mengambil input
        int angka1 = 0, angka2 = 0; // Mendeklarasikan variabel untuk menyimpan dua angka

        // Menampilkan pilihan menu
        System.out.println("Pilihan menu:");
        System.out.println("1. Penentuan Angka Terbesar");
        System.out.println("2. Penentuan Angka Ganjil dan Genap");
        System.out.print("Masukkan pilihan Anda: ");
        int pilihanmenu = input.nextInt(); // Mengambil pilihan menu dari pengguna

        // Menggunakan switch untuk menentukan tindakan berdasarkan pilihan menu
        switch (pilihanmenu) {
            case 1: // Jika pilihan adalah 1
                System.out.print("Inputkan angka pertama: ");
                angka1 = input.nextInt(); // Mengambil angka pertama dari pengguna

                System.out.print("Inputkan angka kedua: ");
                angka2 = input.nextInt(); // Mengambil angka kedua dari pengguna

                // Menentukan angka terbesar
                if (angka1 > angka2) {
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
                } else {
                    System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
                }
                break; // Keluar dari switch

            case 2: // Jika pilihan adalah 2
                System.out.print("Inputkan angka pertama: ");
                angka1 = input.nextInt(); // Mengambil angka pertama dari pengguna

                System.out.print("Inputkan angka kedua: ");
                angka2 = input.nextInt(); // Mengambil angka kedua dari pengguna

                // Mengecek angka pertama
                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                // Mengecek angka kedua
                if (angka2 % 2 == 0) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
                }
                break; // Keluar dari switch

            default: // Jika pilihan tidak sesuai
                System.out.println("Pilihan anda tidak tersedia"); // Menampilkan pesan error
        }
    }
}
