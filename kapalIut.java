import java.util.Scanner;

public class kapalIut {
    public static void main(String[] args) {
        String nama ; //type data | variable => string
        int umur; // type data | variable => integer
        float koma; // type data | variable => float (angka koma)
        boolean bool; // type data | variable => boolean (True,False)

        nama = "KapalIut"; // variable = value

        // class | variable = value
        Scanner input  = new Scanner(System.in);          
        
        // ada tulisan out berarti dia adlah outpput data
        //print menampilkan output dalam satu baris
        //println menampilkan output dalam garis baru
        System.out.print("Kapal karam"); // output data
        System.out.println("Kapal karam"); // output data

        // ada tulisan next berarti dia berupa inputan
        // inputan itu harus sesuai dengan type data yang kalian buat
        nama = input.nextLine(); // inputan data
        // input.nextLine(); => inputan huruf string

        // input.nextInt(); => inputan angka (integer)
        //input.nextBigInteger(); => inputan angka

        // input.nextDouble(); => inputan angka koma (double)
        // input.nextFloat(); => inputan angka koma (float)

        // input.nextBoolean(); => inputan true/false

        // percabangan logika

        //if else itu membuat percabangan  dengan mennggunakan operator perbandingan
        // jika ada kata if maka dia harus memiliki nilai validasi
        // jika hanya else maka dia sebagai perbandingan terakhir
        if (nama == "") { // percabangan satu kondisi

        }else if (nama == " ") { // percabangan 2 kondisi

        }else{ // percabangan lebih dari satu kondisi
            // dia hanyan sebagai handle sisa ketika tidak masuk kedalam validasi apapun
        }

        // switch case membuat  percabangan dengan nilai konstant
        // yang dibuat sebagai perbandingan dia harus ditaruh didalam switch
        // case itu berisikan value data yang akan digunakan sebagai validasi
        // ketika sudah menemukan perbandingan yang akan sesuai harus diakhiri menggunakan break

        switch (nama){
            case "zackly":
            break;
        default:
        break;
        }

    }
}
    
 

