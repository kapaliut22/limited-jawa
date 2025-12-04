import java.util.ArrayList;

public class TugasArray_16 {
    public static void main(String[] args) {
        // Membuat ArrayList dan menambahkan elemen secara langsung
        ArrayList<Integer> angka = new ArrayList<>();
        
        // Menambahkan elemen ke dalam ArrayList
        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);
        
        // Menampilkan elemen-elemen dalam ArrayList
        System.out.println("Daftar Angka dalam ArrayList:");
        for (Integer num : angka) {
            System.out.println(num);
        }
    }
}

