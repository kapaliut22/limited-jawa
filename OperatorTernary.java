public class OperatorTernary {
    // Metode utama yang menjadi titik awal eksekusi program
    public static void main(String[] args) {
        
        // Mendeklarasikan dan menginisialisasi variabel string
        String a = "HummaClass"; // Variabel a berisi string "HummaClass"
        String hasil; // Variabel untuk menyimpan hasil dari operator ternary

        // Menggunakan operator ternary untuk membandingkan nilai a
        // Jika a sama dengan "HummaClass", maka hasil akan berisi string tertentu
        hasil = a == "HummaClass" ? "Mari belajar java bersama Hummasoft" : "Ops...";
        System.out.println(hasil); // Menampilkan hasil ke konsol

        // Menggunakan operator ternary untuk membandingkan nilai a dengan string lain
        // Jika a sama dengan "Sekolah", maka hasil akan berisi string tertentu
        hasil = a == "Sekolah" ? "Mari belajar java di sekolah" : "Kelas Industri";
        System.out.println(hasil); // Menampilkan hasil ke konsol
    }
    
}
