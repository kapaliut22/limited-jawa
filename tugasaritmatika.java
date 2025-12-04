import java.util.Scanner;

public class tugasaritmatika {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Meminta pengguna memasukkan nilai alas
        System.out.print("Masukkan nilai alas: ");
        double alas = input.nextDouble();
        
        // Meminta pengguna memasukkan nilai tinggi
        System.out.print("Masukkan nilai tinggi: ");
        double tinggi = input.nextDouble();
        
        // Menghitung luas segitiga
        double luas = (alas * tinggi) / 2;
        
        // Menampilkan hasil perhitungan luas
        System.out.println("Luas segitiga adalah: " + luas);
       
    }
}