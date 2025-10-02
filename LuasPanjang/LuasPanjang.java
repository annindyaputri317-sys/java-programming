package LuasPanjang;
import javax.swing.JOptionPane;

public class LuasPanjang {
    public static void main(String[] args) {
        // Input panjang
        int panjang = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Panjang: "));

        // Input lebar
        int lebar = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Lebar: "));

        // Hitung luas
        int hasil = panjang * lebar;

        // Tampilkan hasil dengan JOptionPane
        JOptionPane.showMessageDialog(null,
            "Panjang = " + panjang + "\n" +
            "Lebar   = " + lebar + "\n" +
            "Luas Persegi Panjang = " + hasil);
    }
}