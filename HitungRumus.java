import java.io.*;

public class HitungRumus {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        // Mengambil input dari pengguna
        System.out.print("Masukkan nilai a: ");
        int a = Integer.parseInt(input.readLine());

        System.out.print("Masukkan nilai b: ");
        int b = Integer.parseInt(input.readLine());

        System.out.print("Masukkan nilai c: ");
        int c = Integer.parseInt(input.readLine());

        // Menghitung rumus a + b * c
        int hasil = a + (b * c);

        // Menampilkan hasil
        System.out.println("Hasil dari a + b * c = " + hasil);
    }
}
