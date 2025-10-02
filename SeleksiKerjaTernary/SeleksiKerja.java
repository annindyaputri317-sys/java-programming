package SeleksiKerjaTernary;

    import java.util.Scanner;

public class SeleksiKerja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data
        System.out.print("Masukkan nama Anda: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur Anda: ");
        int umur = input.nextInt();

        System.out.print("Masukkan nilai tes Anda: ");
        int nilai = input.nextInt();

        // Logika percabangan if-else
        if (umur >= 18 && nilai >= 75) {
            System.out.println("Selamat " + nama + ", Anda LULUS seleksi kerja!");
        } else {
            System.out.println("Maaf " + nama + ", Anda TIDAK LULUS seleksi kerja.");
        }

        input.close();
    }
}
