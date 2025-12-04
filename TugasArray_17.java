import java.util.ArrayList;


public class TugasArray_17 {
    public static void main(String[] args) {
        // Membuat ArrayList untuk menyimpan data siswa (nama dan usia)
        ArrayList<Object> dataSiswa = new ArrayList<>();

        // Menambahkan data siswa (nama dan usia)
        dataSiswa.add("Alice");
        dataSiswa.add(20);
        dataSiswa.add("Bob");
        dataSiswa.add(22);
        dataSiswa.add("Charlie");
        dataSiswa.add(19);
        dataSiswa.add("Diana");
        dataSiswa.add(21);

        // Menampilkan data siswa
        System.out.println("Daftar Siswa dan Usia:");
        for (int i = 0; i < dataSiswa.size(); i += 2) {
            String nama = (String) dataSiswa.get(i); // Mengambil nama siswa
            int usia = (int) dataSiswa.get(i + 1);   // Mengambil usia siswa
            System.out.println("Nama: " + nama + ", Usia: " + usia);
        }
    }
}

