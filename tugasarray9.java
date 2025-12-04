public class tugasarray9 {
        public static void main(String[] args) {
            // Mendefinisikan array dua dimensi
            int[][] angka = {
                { 1, 2, 3, 4, 5 },
                { 6, 7, 8, 9, 10 },
                { 11, 12, 13, 14, 15 }
            };
    
            // Loop untuk menghitung total setiap baris
            for (int i = 0; i < angka.length; i++) { // Mengulangi setiap baris
                int total = 0; // Inisialisasi total untuk baris ini
                for (int j = 0; j < angka[i].length; j++) { // Mengulangi setiap elemen dalam baris
                    total += angka[i][j]; // Menambahkan elemen ke total
                }
                // Mencetak total untuk baris ke-i
                System.out.println("Total penjumlahan untuk baris ke-" + (i + 1) + " adalah: " + total);
            }
        }
    }
