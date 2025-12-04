//perintah khusus untuk mengakses fitur / fungsional tertentu
import java.util.Scanner;
//merupakan nama class yang mana harus sama dengan nama filenya
public class hello_2 {
    public static void main(String[] args) {
        //perintah input untuk mengakses file
        Scanner input = new Scanner(System.in);
        //int/integer merupakan tipe data dalam bentuk bilangan bulat.
        int umur;
        //Perintah untuk menampilkan sebuah tulisan Inputkan umur anda.
        System.out.print("Inputkan umur anda: ");
        //perintah untuk mengasilkan inputan umur dilayar
        umur = input.nextInt();

        //if merupakan pengecekan dari sebuah variable apakah semua kondisi terpenuhi
        //jika bernilai true maka akan menjalankan perintah yang ada didalam if
        //jika bernilai false maka akan menjalankan statement atau perintah yang ada didalam else
        if (umur <= 17 & umur >= 25) {
            //mengecek apakah umur kurang dari sama dengan 17 & mengecek apakah nilai umur lebih dari sama dengan 25
            System.out.println("Anda memenuhi syarat untuk menikah");//menampilkan sebuah tulisan ("Anda memenuhi syarat untuk menikah")
        }else if (umur <=25 & umur >= 35) {
            //
            System.out.println("Anda harus segera menikah");
        }else if (umur >= 35) {
            System.out.println("Anda sudah terlalu tua");
        }

    }
    
}
