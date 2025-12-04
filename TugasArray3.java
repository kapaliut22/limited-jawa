import java.io.*;

public class TugasArray3 {
    public static void main(String[] args)throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
         String Laptop[] = new String[3];
         String Handphone[] = new String[3];

         for(int i = 0; i < Laptop.length;i++){
            System.out.print("Masukan Merk Laptop: ");
            Laptop[i] = input.readLine();
         }
         for(int i = 0; i < Handphone.length;i++){
            System.out.print("Masukan Merk Handphone: ");
            Handphone[i] = input.readLine();
         }
         System.out.println("\n..........Data Laptop...........");
         for(int i = 0; i < Laptop.length;i++){
            System.out.println((i + 1) + ". " + Laptop[i]);
         }
         System.out.println("\n..........Data HandPhone...........");
         for(int i = 0; i < Handphone.length;i++){
            System.out.println((i + 1) + ". " + Handphone[i]);
         }
    }
}
