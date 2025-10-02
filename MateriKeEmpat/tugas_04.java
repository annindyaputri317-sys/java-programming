package MateriKeEmpat;
import javax.swing.JOptionPane;

public class tugas_04 {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("inputkan nama lengkap");
        String nis = JOptionPane.showInputDialog("inputkan NIS");
        int umur = Integer.parseInt(JOptionPane.showInputDialog("Inputkan umur"));

        // menampilkan output
        System.out.println("\n======= Output =======");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("NIS:" + nis);
        System.out.println("Umur:" + umur);
    }
}