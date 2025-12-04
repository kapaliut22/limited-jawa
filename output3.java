public class output3 { // Mendefinisikan kelas dengan nama output3
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
        // Mendeklarasikan variabel untuk menyimpan informasi pengguna
        String nama = "Muhammmad Zackly"; // Variabel untuk menyimpan nama
        int kelas = 10; // Variabel untuk menyimpan kelas
        String konsetrasiKeahlian = "Rekayasa Perangkat Lunak"; // Variabel untuk menyimpan konsentrasi keahlian
        String AsalSekolah = "SMPN 35 SURABAYA"; // Variabel untuk menyimpan asal sekolah
        int TahunLulus = 2024; // Variabel untuk menyimpan tahun lulus
        int usia = 15; // Variabel untuk menyimpan usia
        String AlamatRumah = "JL.Hj syukur 7"; // Variabel untuk menyimpan alamat rumah

        // Mencetak garis pemisah untuk mempercantik tampilan
        System.out.println("\n=====================================================");
        
        // Menampilkan informasi pengguna menggunakan format
        System.out.format("nama\t\t\t: %s%n", nama); // Mencetak nama
        System.out.format("kelas\t\t\t: %d%n", kelas); // Mencetak kelas
        System.out.format("konsentrasiKeahlian\t: %s%n", konsetrasiKeahlian); // Mencetak konsentrasi keahlian
        System.out.format("AsalSekolah\t\t: %s%n", AsalSekolah); // Mencetak asal sekolah
        System.out.format("TahunLulus\t\t: %d%n", TahunLulus); // Mencetak tahun lulus
        System.out.format("usia\t\t\t: %d%n", usia); // Mencetak usia
        System.out.format("AlamatRumah\t\t: %s%n", AlamatRumah); // Mencetak alamat rumah
        
        // Mencetak garis pemisah untuk mempercantik tampilan
        System.out.println("=====================================================");
    }
}
