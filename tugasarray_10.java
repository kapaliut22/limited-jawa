public class tugasarray_10 {
        public static void main(String[] args) {
            // Mendefinisikan array dua dimensi untuk menyimpan data siswa
            String[][] dataSiswa = {
                {"Kenzo Ismail", "81", "90", "62"},
                {"Desmon Daffa", "60", "82", "87"},
                {"Kayla Isabela", "89", "59", "65"},
                {"Khansa Zakira", "77", "75", "60"}
            };
    
            // Mencetak header tabel
            System.out.printf("%-20s %-6s %-6s %-6s %-6s\n", "Nama", "Nilai1", "Nilai2", "Nilai3", "Rata-rata");
    
            // Loop untuk menghitung rata-rata nilai setiap siswa
            for (int i = 0; i < dataSiswa.length; i++) {
                String nama = dataSiswa[i][0]; // Mengambil nama siswa
                int nilai1 = Integer.parseInt(dataSiswa[i][1]); // Mengambil dan mengonversi nilai1
                int nilai2 = Integer.parseInt(dataSiswa[i][2]); // Mengambil dan mengonversi nilai2
                int nilai3 = Integer.parseInt(dataSiswa[i][3]); // Mengambil dan mengonversi nilai3
                
                // Menghitung rata-rata
                double rataRata = (nilai1 + nilai2 + nilai3) / 3.0;
    
                // Mencetak data siswa dan rata-ratanya
                System.out.printf("%-20s %-6d %-6d %-6d %-6.2f\n", nama, nilai1, nilai2, nilai3, rataRata);
            }
        }
    }

