public class output2 { // Mendefinisikan kelas dengan nama output2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        // Mendeklarasikan variabel untuk menyimpan informasi pengguna
        String nama = "Muhammad Zackly"; // Variabel untuk menyimpan nama
        int umur = 15; // Variabel untuk menyimpan umur
        char jeniskelamin = 'L'; // Variabel untuk menyimpan jenis kelamin (L untuk Laki-laki)

        // Menampilkan informasi menggunakan format
        System.out.format("Nama\t\t; %s%n", nama); // Mencetak nama dengan format yang sesuai
        System.out.format("Umur\t\t; %d%n", umur); // Mencetak umur dengan format yang sesuai
        System.out.format("Jenis Kelamin\t; %c%n", jeniskelamin); // Mencetak jenis kelamin dengan format yang sesuai
    }
}

