import java.io.*;

public class p_2 {

        public static void main(String[] args) throws IOException {
            //perintah input untuk mengakses file
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            //perintah untuk menampilkan sebuah tulisan di layar
            System.out.print("Inputkan nama: ");
            //String: tipe data untuk menyimpan teks atau kalimat yang mana nilainya dituliskan di antara sepasang double quotes("Zackly")
            //input.readLine(): membaca baris teks dari input standar dan mengembalikan string.
            String nama = input.readLine();
            //perintah untuk menampilkan sebuah tulisan di layar.
            System.out.print("Inputkan Absen: ");
            int Absen = Integer.parseInt(input.readLine());
    
            // menampilkan output
            System.out.println("\n=======Output=======");
            System.out.println("Nama: " + nama );
            System.out.println("Absen: " + Absen );
        }
}
