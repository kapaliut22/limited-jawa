public class algo_6 { // Mendefinisikan kelas algo_6
    public static void main(String[] args) { // Metode utama sebagai titik masuk program
        // Data array yang akan diurutkan
        int[] data = {27, 80, 8, 46, 16, 12, 50}; // Mendefinisikan array dengan beberapa nilai

        // Mengurutkan array secara ascending menggunakan Selection Sort dari kanan ke kiri
        selectionSortRightToLeft(data); // Memanggil metode untuk mengurutkan array

        // Menampilkan deret data setelah diurutkan
        System.out.println("Deret data setelah diurutkan:"); // Menampilkan pesan
        for (int num : data) { // Menggunakan enhanced for loop untuk menampilkan elemen array
            System.out.print(num + " "); // Mencetak setiap elemen diikuti spasi
        }
    }

    // Metode untuk mengurutkan array menggunakan Selection Sort dari kanan ke kiri
    public static void selectionSortRightToLeft(int[] arr) { // Mendefinisikan metode untuk Selection Sort
        int n = arr.length; // Mendapatkan panjang array

        // Melakukan iterasi dari belakang ke depan
        for (int i = n - 1; i > 0; i--) { // Mengulangi dari elemen terakhir ke elemen pertama
            // Menganggap elemen terakhir dari bagian yang belum terurut adalah yang terkecil
            int maxIndex = 0; // Inisialisasi indeks maksimum

            // Mencari elemen maksimum di bagian yang belum terurut
            for (int j = 1; j <= i; j++) { // Mengulangi dari elemen pertama hingga elemen ke-i
                if (arr[j] > arr[maxIndex]) { // Jika elemen saat ini lebih besar dari elemen maksimum
                    maxIndex = j; // Update indeks maksimum
                }
            }

            // Menukar elemen maksimum dengan elemen terakhir dari bagian yang belum terurut
            if (maxIndex != i) { // Jika elemen maksimum bukan elemen terakhir
                int temp = arr[i]; // Simpan elemen terakhir ke dalam variabel sementara
                arr[i] = arr[maxIndex]; // Tukar elemen maksimum dengan elemen terakhir
                arr[maxIndex] = temp; // Simpan elemen sementara ke dalam posisi maksimum
            }
        }
    }
}