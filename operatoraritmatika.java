// Mendefinisikan kelas dengan nama operatoraritmatika
public class operatoraritmatika {
    
    // Metode utama yang merupakan titik masuk program
    public static void main(String[] args) {
        // Mendeklarasikan dua variabel bertipe integer
        int angka1 = 10; // angka pertama
        int angka2 = 5;  // angka kedua
        int hasil;       // variabel untuk menyimpan hasil operasi

        // Penjumlahan
        hasil = angka1 + angka2; // Menjumlahkan angka1 dan angka2
        System.out.println("Hasil penjumlahan\t = " + hasil); // Menampilkan hasil penjumlahan

        // Pengurangan
        hasil = angka1 - angka2; // Mengurangkan angka2 dari angka1
        System.out.println("Hasil pengurangan\t = " + hasil); // Menampilkan hasil pengurangan

        // Perkalian
        hasil = angka1 * angka2; // Mengalikan angka1 dan angka2
        System.out.println("Hasil perkalian\t\t = " + hasil); // Menampilkan hasil perkalian

        // Pembagian
        hasil = angka1 / angka2; // Membagi angka1 dengan angka2
        System.out.println("Hasil pembagian\t\t = " + hasil); // Menampilkan hasil pembagian

        // Modulus
        hasil = angka1 % angka2; // Menghitung sisa bagi angka1 dibagi angka2
        System.out.println("Hasil modulus\t\t = " + hasil); // Menampilkan hasil modulus
    }
}

