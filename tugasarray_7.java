public class tugasarray_7 { // Mendefinisikan kelas publik bernama tugasarray_7
    public static void main(String[] args) { // Metode utama yang merupakan titik masuk program
        // Mendefinisikan array 2D yang berisi data handphone (merk, tipe, harga)
        String handphone[][] = {
            {"Xiaomi", "poco M3", "1850000"}, // Data handphone pertama
            {"Oppo", "Reno 6", "429900"}, // Data handphone kedua
            {"vivo", "Y2", "1635000"}, // Data handphone ketiga
            {"Oppo", "A 15", "1618500"}, // Data handphone keempat
            {"Samsung", "Galaxy A12", "1990000"}, // Data handphone kelima
        };

        // Mencetak pesan untuk menunjukkan bahwa data merk handphone akan ditampilkan
        System.out.println("Berikut data merk handphone di ZACKCELL: "); 
        
        // Loop untuk menampilkan data setiap handphone
        for (int i = 0; i < handphone.length; i++) { // Mengulangi sebanyak jumlah elemen dalam array handphone
            System.out.println("\n data handphone ke-" + (i + 1)); // Mencetak nomor urut handphone
            System.out.println("Merk: " + handphone[i][0]); // Mencetak merk handphone
            System.out.println("Type: " + handphone[i][1]); // Mencetak tipe handphone (perbaikan dari kode asli)
            System.out.println("Harga: " + handphone[i][2]); // Mencetak harga handphone (perbaikan dari kode asli)
        }
    }
}