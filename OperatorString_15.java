public class OperatorString_15 {
    public static void main(String[] args) {
        String kalimat = "HUMMASOFT TECHNOLOGY";

        // Mengubah format string
        String hasil = ubahFormat(kalimat);

        // Menampilkan hasil
        System.out.println("Kalimat Asli: " + kalimat);
        System.out.println("Kalimat Setelah Diubah: " + hasil);
    }

    // Fungsi untuk mengubah format string
    public static String ubahFormat(String kalimat) {
        // Mengubah semua huruf menjadi huruf kecil
        String lowerCaseKalimat = kalimat.toLowerCase();
        
        // Mengubah huruf pertama dari setiap kata menjadi huruf besar
        String[] kataArray = lowerCaseKalimat.split(" ");
        StringBuilder sb = new StringBuilder();

        for (String kata : kataArray) {
            if (kata.length() > 0) {
                // Mengubah huruf pertama menjadi huruf besar dan menggabungkan dengan sisa kata
                sb.append(Character.toUpperCase(kata.charAt(0))); // Huruf pertama besar
                sb.append(kata.substring(1)); // Sisa kata
                sb.append(" "); // Menambahkan spasi
            }
        }

        // Menghapus spasi di akhir string
        return sb.toString().trim();
    }
}
