package Tugas4_perulangan;

import java.util.Scanner;
   public class perulangan5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int penambahan = 2;
        int nilai = 3;

        System.out.print("inputkan jumlah deret: ");
        int jumlahderet = input.nextInt();

        for (int i = 1; i <= jumlahderet; i++) {
            System.out.print(nilai + "\t");
            nilai += penambahan;
            penambahan++;
        }
    }
}
    