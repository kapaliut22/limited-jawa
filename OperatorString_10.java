public class OperatorString_10 {
    public static void main(String[] args) {
        // Kalimat awal
        String kalimat = "saya memancing ikan di sungai menggunakan pancingan yang panjang bersama teman saya yang berasal dari malang";

        // Kata yang akan dicocokkan dan penggantinya
        String[] kataDicocokkan = {"memancing", "sungai", "teman", "malang"};
        String[] kataPengganti = {"menjaring", "laut", "saudara", "surabaya"};

        // Memanggil fungsi untuk mengganti kata dalam kalimat
        String kalimatBaru = gantiKata(kalimat, kataDicocokkan, kataPengganti);

        // Menampilkan hasil
        System.out.println("Kalimat Awal: " + kalimat);
        System.out.println("Kalimat Setelah Diganti: " + kalimatBaru);
    }

    // Fungsi untuk mengganti kata dalam kalimat
    public static String gantiKata(String kalimat, String[] kataDicocokkan, String[] kataPengganti) {
        // Memisahkan kalimat menjadi array kata
        String[] kataArray = kalimat.split(" ");

        // Mengganti kata yang cocok
        for (int i = 0; i < kataArray.length; i++) {
            for (int j = 0; j < kataDicocokkan.length; j++) {
                if (kataArray[i].equals(kataDicocokkan[j])) {
                    kataArray[i] = kataPengganti[j]; // Mengganti kata yang cocok
                }
            }
        }

        // Menggabungkan kembali array kata menjadi kalimat
        return String.join(" ", kataArray);
    }
}
