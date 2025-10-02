package SeleksiSiswa;
import javax.swing.JOptionPane;

public class SeleksiSiswa {
    public static void main(String[] args) {
        // Input nilai rapor
        String inputNilai = JOptionPane.showInputDialog("Masukkan nilai rapor:");
        int nilai = Integer.parseInt(inputNilai);

        // Input umur
        String inputUmur = JOptionPane.showInputDialog("Masukkan umur:");
        int umur = Integer.parseInt(inputUmur);

        // Seleksi
        boolean lulus = (nilai >= 78) && (umur >= 15);

        // Output hasil seleksi
        JOptionPane.showMessageDialog(null, "Hasil seleksi: " + lulus);
    }
}