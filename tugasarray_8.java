public class tugasarray_8 {
    public static void main(String[] args) {
        String nama[][] = {
            {"Zackly", "Ibrohim"}, // Data nama pertama
            {"Syamsu", "Rizal"}, // Data nama kedua
            {"Nayaka", "Putra"}, // Dat nama ketiga
        };
        for (int i = 0; i < nama.length; i++) {
            System.out.print(i+1+"=");
            for (int j = 0; j < nama.length; j++);
            System.out.print(nama[i][j]+" ");
        }
        System.out.println();
    }
}
