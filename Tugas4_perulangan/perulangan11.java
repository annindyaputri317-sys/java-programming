package Tugas4_perulangan;

import java.util.Scanner;

public class perulangan11 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int deret = 1;
        int deretsebelumnya = 1;
        int penjumlahan = 0;

        System.out.print("Jumlah deret: ");
        int jumlahderet = input.nextInt();

        int i = 1;
        do {
            System.out.print(deret + " ");
            penjumlahan = deretsebelumnya + penjumlahan;
            deretsebelumnya = deret;
            deret = penjumlahan;
            i++;
        } while (i <= jumlahderet);
    }
}