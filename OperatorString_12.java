public class OperatorString_12 {
    public static void main(String[] args) {
        // Kalimat yang akan dihitung
        String kalimat = "  RPL(Rekayasa Perangkat Lunak)\r\n" + //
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

        // Menghitung jumlah kata
        String[] kataArray = kalimat.split(" "); // Memisahkan kalimat berdasarkan spasi
        int jumlahKata = kataArray.length; // Menghitung jumlah kata

        // Menampilkan hasil
        System.out.println("Kalimat: " + kalimat);
        System.out.println("Jumlah Kata: " + jumlahKata);
    }
}
