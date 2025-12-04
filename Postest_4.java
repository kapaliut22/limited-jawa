public class Postest_4 {
    public static void main(String[] args) {
        // Contoh bilangan desimal yang akan dikonversi
        int decimalNumber = 222;
        
        // Memanggil metode rekursif untuk mengonversi desimal ke biner
        String binaryRepresentation = decimalToBinary(decimalNumber);
        
        // Mencetak hasil konversi
        System.out.println("Bilangan desimal " + decimalNumber + " sama dengan " + binaryRepresentation + " dalam biner.");
    }

    // Fungsi rekursif untuk mengonversi bilangan desimal ke biner
    public static String decimalToBinary(int n) {
        // Basis: jika n adalah 0, kembalikan string "0"
        if (n == 0) {
            return "0";
        }
        
        // Basis: jika n adalah 1, kembalikan string "1"
        if (n == 1) {
            return "1";
        }

        // Rekursif: membagi n dengan 2 dan mengonversi hasilnya, kemudian menambahkan sisa pembagian
        return decimalToBinary(n / 2) + (n % 2);
    }
}

