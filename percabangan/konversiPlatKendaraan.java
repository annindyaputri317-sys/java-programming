package percabangan;

import javax.swing.JOptionPane;  // Mengimpor library JOptionPane supaya bisa membuat kotak dialog input/output GUI (bukan dari console/terminal).

public class konversiPlatKendaraan {  // Class utama bernama konversiPlatKendaraan.
    public static void main(String[] args) { // main() adalah titik awal program.
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kendaraan"); // Menampilkan kotak dialog input (pop-up) untuk meminta user mengetik kode plat nomor kendaraan (misalnya "P", "N", atau "L").

        switch (platnomor) { 
            case "P":
                System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo"); // Jika user mengetik "P", maka program menampilkan daerah yang pakai plat P:Jember, Banyuwangi, Bondowoso, Situbondo.
                break;
            case "N":
                System.out.println("Lumajang, Probolinggo, Pasuruan, Malang"); // Jika input "N", maka output:Lumajang, Probolinggo, Pasuruan, Malang.
                break;
            case "L":
                System.out.println("Surabaya"); // Jika input "L", maka output: Surabaya.
                break;
            default:
                System.out.println("Yang Anda inputkan tidak tersedia dalam data kami"); // ika input selain P, N, atau L, maka output: "Yang Anda inputkan tidak tersedia dalam data kami".
        }
    }
}