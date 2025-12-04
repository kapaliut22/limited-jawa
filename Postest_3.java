public class Postest_3 {
    public static void main(String[] args) {
        // Contoh kata atau kalimat yang akan diuji
        String kata = "Kasur rusak";
        
        // Memanggil metode untuk memeriksa apakah kata adalah palindrom
        if (isPalindrom(kata)) {
            // Jika hasilnya true, mencetak bahwa kata adalah palindrom
            System.out.println(kata + " adalah palindrom.");
        } else {
            // Jika hasilnya false, mencetak bahwa kata bukan palindrom
            System.out.println(kata + " bukan palindrom.");
        }
    }

    // Fungsi untuk memeriksa apakah sebuah kata atau kalimat adalah palindrom
    public static boolean isPalindrom(String kata) {
        // Mendapatkan panjang string
        int length = kata.length();

        // Memeriksa apakah karakter dari depan dan belakang sama
        for (int i = 0; i < length / 2; i++) {
            // Jika karakter pada posisi i tidak sama dengan karakter pada posisi (length - 1 - i)
            if (kata.charAt(i) != kata.charAt(length - 1 - i)) {
                return false; // Jika tidak sama, maka bukan palindrom
            }
        }
        
        // Jika semua karakter dari depan dan belakang sama, maka adalah palindrom
        return true; 
    }
}