import java.util.ArrayList;

public class tugasarray_15 {
    public static void main(String[] args) {
        // Membuat ArrayList untuk menyimpan nama tokoh teknologi
        ArrayList<String> namaTokoh = new ArrayList<>();

        // Menambahkan nama-nama tokoh teknologi ke dalam ArrayList
        namaTokoh.add("Steve Jobs");
        namaTokoh.add("Bill Gates");
        namaTokoh.add("Mark Zuckerberg");
        namaTokoh.add("Elon Musk");

        // Menampilkan daftar nama tokoh sebelum penghapusan
        System.out.println("Daftar Tokoh Teknologi Sebelum Penghapusan:");
        for (String nama : namaTokoh) {
            System.out.println(nama);
        }

        // Menghapus nama "Bill Gates" dari daftar
        namaTokoh.remove("Bill Gates");

        // Menampilkan daftar nama tokoh setelah penghapusan
        System.out.println("\nDaftar Tokoh Teknologi Setelah Penghapusan:");
        for (String nama : namaTokoh) {
            System.out.println(nama);
        }
    }
}

