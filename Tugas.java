import java.io.*; // Mengimpor semua kelas dari paket java.io untuk input/output

/**
 * input_1
 */
public class Tugas { // Mendefinisikan kelas Tugas_1

    public static void main(String[] args) throws IOException { // Metode utama yang dijalankan saat program dieksekusi, melempar IOException
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); // Membuat objek BufferedReader untuk membaca input dari pengguna

        System.out.print("Inputkan nama sekolah:"); // Meminta pengguna memasukkan nama sekolah
        String namasekolah = input.readLine(); // Membaca nama sekolah dari input

        System.out.print("Jarak rumah ke sekolah:"); // Meminta pengguna memasukkan jarak rumah ke sekolah
        double jarakrumahkesekolah = Double.parseDouble(input.readLine()); // Membaca jarak dan mengonversinya menjadi tipe double

        System.out.print("Inputkan Kode plat Nomor kendaraan:"); // Meminta pengguna memasukkan kode plat nomor kendaraan
        String kodeplatnomorkendaraan = input.readLine(); // Membaca kode plat nomor kendaraan dari input

        System.out.print("Inputkan Anak ke berapa:"); // Meminta pengguna memasukkan urutan anak
        int anakkeberapa = Integer.parseInt(input.readLine()); // Membaca urutan anak dan mengonversinya menjadi tipe integer

        // Menampilkan output
        System.out.println("\n=======Output======="); // Mencetak header untuk output
        System.out.println("Nama sekolah\t\t : " + namasekolah ); // Mencetak nama sekolah
        System.out.println("Jarak Rumah Ke Sekolah\t : " + jarakrumahkesekolah ); // Mencetak jarak rumah ke sekolah
        System.out.println("Kode Plat Nomor Kendaraan: " + kodeplatnomorkendaraan); // Mencetak kode plat nomor kendaraan
        System.err.println("Anak Ke Berapa\t\t : " + anakkeberapa); // Mencetak urutan anak, menggunakan System.err untuk menandai sebagai output error
    }
}

