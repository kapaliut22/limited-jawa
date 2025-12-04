import javax.swing.JOptionPane;

public class TugasArray2 {
    public static void main(String[] args) {
        String NamaTeman [] = new String[5];

        for(int i = 0; i < NamaTeman.length;i++){
        NamaTeman[i] = JOptionPane.showInputDialog("Masukan Nama Teman: ");
    }

    for (int i = 0; i < NamaTeman.length;i++){
        System.out.println((i + 1) + ". " + NamaTeman[i]);
    }

    }
}
