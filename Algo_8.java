import java.util.ArrayList; // Mengimpor kelas ArrayList untuk menyimpan data
import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Algo_8 { // Mendefinisikan kelas Algo_8
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        ArrayList<Integer> data = new ArrayList<>(); // Membuat ArrayList untuk menyimpan data

        // Input jumlah data dari pengguna
        System.out.print("Masukkan jumlah data: "); // Meminta pengguna memasukkan jumlah data
        int jumlah = scanner.nextInt(); // Membaca jumlah data yang dimasukkan pengguna

        // Input data dari pengguna
        System.out.println("Masukkan " + jumlah + " data:"); // Menampilkan pesan untuk memasukkan data
        for (int i = 0; i < jumlah; i++) { // Loop untuk membaca setiap data
            System.out.print("Data ke-" + (i + 1) + ": "); // Meminta pengguna memasukkan data ke-i
            data.add(scanner.nextInt()); // Menyimpan data ke dalam ArrayList
        }

        // Mengurutkan ArrayList secara descending
        selectionSortDescending(data); // Memanggil metode untuk mengurutkan ArrayList

        // Menampilkan deret data setelah diurutkan
        System.out.println("Deret data setelah diurutkan (descending):"); // Menampilkan pesan
        for (int num : data) { // Menggunakan enhanced for loop untuk mencetak setiap elemen ArrayList
            System.out.print(num + " "); // Mencetak elemen diikuti dengan spasi
        }
    }

    // Metode untuk mengurutkan ArrayList menggunakan Selection Sort secara descending
    public static void selectionSortDescending(ArrayList<Integer> list) { // Mendefinisikan metode untuk Selection Sort
        int n = list.size(); // Mendapatkan ukuran ArrayList

        // Melakukan iterasi untuk setiap elemen dalam ArrayList
        for (int i = 0; i < n - 1; i++) { // Loop untuk setiap elemen, kecuali elemen terakhir
            // Menganggap elemen pertama dari bagian yang belum terurut sebagai yang terbesar
            int maxIndex = i; // Inisialisasi indeks maksimum

            // Mencari elemen terbesar di bagian yang belum terurut
            for (int j = i + 1; j < n; j++) { // Loop untuk mencari elemen terbesar
                if (list.get(j) > list.get(maxIndex)) { // Jika elemen saat ini lebih besar dari elemen maksimum
                    maxIndex = j; // Update indeks maksimum
                }
            }

            // Menukar elemen terbesar dengan elemen pertama dari bagian yang belum terurut
            if (maxIndex != i) { // Jika elemen maksimum bukan elemen pertama
                int temp = list.get(i); // Simpan elemen pertama ke dalam variabel sementara
                list.set(i, list.get(maxIndex)); // Tukar elemen terbesar dengan elemen pertama
                list.set(maxIndex, temp); // Simpan elemen sementara ke dalam posisi maksimum
            }
        }
    }
}