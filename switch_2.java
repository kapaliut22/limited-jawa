import javax.swing.JOptionPane; // Mengimpor kelas JOptionPane untuk membuat dialog input

public class switch_2 { // Mendefinisikan kelas dengan nama switch_2
    public static void main(String[] args) { // Metode utama yang menjadi titik awal eksekusi program
       
        // Menampilkan dialog input untuk meminta kode plat nomor kendaraan
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kendaraan");

        // Menggunakan switch untuk menentukan kota berdasarkan plat nomor
        switch (platnomor) {
            case "P": // Jika platnomor adalah "P"
                System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo"); // Menampilkan kota-kota terkait
                break; // Keluar dari switch

            case "N": // Jika platnomor adalah "N"
                System.out.println("Lumajang, Probolinggo, Pasuruan, Malang"); // Menampilkan kota-kota terkait
                break; // Keluar dari switch

            case "L": // Jika platnomor adalah "L"
                System.out.println("Surabaya"); // Menampilkan kota terkait
                break; // Keluar dari switch

            default: // Jika platnomor tidak sesuai dengan case di atas
                System.out.println ("Yang Anda inputkan tidak tersedia dalam data kami"); // Menampilkan pesan error
        }
    }
}
