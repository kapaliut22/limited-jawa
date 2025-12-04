import java.util.Scanner; // Mengimpor kelas Scanner untuk mengambil input dari pengguna

public class Algo_7 { // Mendefinisikan kelas Algo_7
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk membaca input

        // Input jumlah data dari pengguna
        System.out.print("Masukkan jumlah data: "); // Meminta pengguna memasukkan jumlah data
        int jumlah = scanner.nextInt(); // Membaca jumlah data yang dimasukkan pengguna

        // Membuat array untuk menyimpan data
        int[] data = new int[jumlah]; // Inisialisasi array dengan ukuran sesuai jumlah data

        // Input data dari pengguna
        System.out.println("Masukkan " + jumlah + " data:"); // Menampilkan pesan untuk memasukkan data
        for (int i = 0; i < jumlah; i++) { // Loop untuk membaca setiap data
            System.out.print("Data ke-" + (i + 1) + ": "); // Meminta pengguna memasukkan data ke-i
            data[i] = scanner.nextInt(); // Membaca data dan menyimpannya dalam array
        }

        // Mengurutkan array secara ascending
        selectionSort(data); // Memanggil metode untuk mengurutkan array

        // Menampilkan deret data setelah diurutkan
        System.out.println("Deret data setelah diurutkan:"); // Menampilkan pesan
        for (int num : data) { // Menggunakan enhanced for loop untuk mencetak setiap elemen array
            System.out.print(num + " "); // Mencetak elemen diikuti dengan spasi
        }
    }

    // Metode untuk mengurutkan array menggunakan Selection Sort
    public static void selectionSort(int[] arr) { // Mendefinisikan metode untuk Selection Sort
        int n = arr.length; // Mendapatkan panjang array

        // Melakukan iterasi untuk setiap elemen dalam array
        for (int i = 0; i < n - 1; i++) { // Loop untuk setiap elemen, kecuali elemen terakhir
            // Menganggap elemen pertama dari bagian yang belum terurut sebagai yang terkecil
            int minIndex = i; // Inisialisasi indeks minimum

            // Mencari elemen terkecil di bagian yang belum terurut
            for (int j = i + 1; j < n; j++) { // Loop untuk mencari elemen terkecil
                if (arr[j] < arr[minIndex]) { // Jika elemen saat ini lebih kecil dari elemen minimum
                    minIndex = j; // Update indeks minimum
                }
            }

            // Menukar elemen terkecil dengan elemen pertama dari bagian yang belum terurut
            if (minIndex != i) { // Jika elemen minimum bukan elemen pertama
                int temp = arr[i]; // Simpan elemen pertama ke dalam variabel sementara
                arr[i] = arr[minIndex]; // Tukar elemen terkecil dengan elemen pertama
                arr[minIndex] = temp; // Simpan elemen sementara ke dalam posisi minimum
            }
        }
    }
}