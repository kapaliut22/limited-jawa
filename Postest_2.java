public class Postest_2 {
    public static void main(String[] args) {
        // Mendeklarasikan string yang akan dianalisis
        String kata = "  RPL(Rekayasa Perangkat Lunak)\r\n" + //
                        "\r\n" + //
                        "Apasih yang dimaksud Rekayasa Perangkat Lunak atau yang biasa di sebut RPL?\r\n" + //
                        "\r\n" + //
                        "Nahh disini Saya Akan menjelaskan apa itu Rekayasa Perangkat Lunak atau yang biasa disebut dengan RPL\r\n" + //
                        "\r\n" + //
                        "nahh jadi Rekayasa Perangkat Lunak itu sebuah jurusan yang mempelajari dan mendalami semua cara-cara pengembangan perangkat lunak termasuk pembuatan, pemeliharaan, manajemen organisasi pengembangan perangkat lunak dan manajemen kualitas.bukan hanya itu,RPL juga berkaitan dengan software Komputer mulai dari pembuatan website, aplikasi, game dan semua yang berkaitan dengan pemrograman dengan menguasai bahasa pemrograman tersebut. Intinya RPL tidak akan jauh-jauh dari tiga hal yaitu Coding, Desain dan Algoritma yang akan menjadi kunci keberhasilan rekayasa perangkat lunak tersebut.\r\n" + //
                        "\r\n" + //
                        "yang pertama kita bahas coding dulu\r\n" + //
                        "\r\n" + //
                        "Apasih Yang dimaksud dengan coding itu?\r\n" + //
                        "\r\n" + //
                        "Jadii coding adalah Salah satu tindakan dari langkah langkah pemograman dengan menuliskan kode atau skrip dalam bahasa pemograman,Secara umum, pengertian coding adalah menulis sekumpulan code sesuai dengan aturan penulisan (syntax) tertentu dari bahasa pemrograman yang digunakan. Bahasa pemrograman ini sendiri ada bermacam-macam.\r\n" + //
                        "\r\n" + //
                        "Untuk saat ini ada bebrapa bahasa pemograman yang populer dan paling banyak digunakan,bahasa pemograman tersebut antara lain Java, HTML & CSS, Python, dan PHP.\r\n" + //
                        "\r\n" + //
                        "Yang ke dua Yaitu Desain\r\n" + //
                        "\r\n" + //
                        "Desain Adalah proses perencanaan atau perancangan suatu objek dengan tujuan agar objek yang dibuat memiliki fungsi, memiliki nilai estetika, dan bermanfaat bagi manusia.Tujuan Desain biasanya untuk Menyampaikan Ide atau gagasan yang dibuat kepada masyarakat umum.\r\n" + //
                        "\r\n" + //
                        "Yang Ketiga adalah Algoritma\r\n" + //
                        "\r\n" + //
                        "Algoritma Adalah Serangkai langkah langkah untuk menyelesaikan masalah.";
        
        // Memanggil metode cariHurufPalingSering untuk mencari huruf yang paling sering muncul
        char hurufPalingSering = cariHurufPalingSering(kata);
        
        // Mencetak huruf yang paling sering muncul
        System.out.println("Huruf yang paling sering muncul: " + hurufPalingSering);
    }
    
    // Metode untuk mencari huruf yang paling sering muncul dalam string
    public static char cariHurufPalingSering(String kata) {
        // Array untuk menyimpan frekuensi setiap karakter ASCII
        int[] frekuensi = new int[256]; // Menggunakan 256 untuk mencakup semua karakter ASCII
        
        // Menghitung frekuensi setiap huruf dalam string
        for (char huruf : kata.toCharArray()) {
            // Meningkatkan frekuensi untuk karakter yang ditemukan
            frekuensi[huruf]++;
        }
        
        // Variabel untuk menyimpan huruf yang paling sering muncul
        char hurufPalingSering = kata.charAt(0); // Menginisialisasi dengan huruf pertama dalam string
        int maxFrekuensi = 0; // Variabel untuk menyimpan frekuensi maksimum yang ditemukan
        
        // Mencari huruf dengan frekuensi tertinggi
        for (int i = 0; i < frekuensi.length; i++) {
            // Jika frekuensi saat ini lebih besar dari frekuensi maksimum yang ditemukan
            if (frekuensi[i] > maxFrekuensi) {
                maxFrekuensi = frekuensi[i]; // Memperbarui frekuensi maksimum
                hurufPalingSering = (char) i; // Memperbarui huruf yang paling sering muncul
            }
        }
        
        // Mengembalikan huruf yang paling sering muncul
        return hurufPalingSering;
    }
}