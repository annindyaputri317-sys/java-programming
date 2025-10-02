package OperatorAssignment;

import java.util.Scanner;

public class OperatorLogika_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Berikut ini manakah yang termasuk jenis operator di dalam pemrograman Java");
        System.out.println("A. Operator Indosat");
        System.out.println("B. Operator Artimatika");
        System.out.println("C. Operator Telkomsel");
        System.out.println("D. Operator Assignment");
        System.out.print("Jawaban anda");

        char jawaban = (input.next()).charAt(0); //charAt() untuk mengkonversi dari string ke char 
        
        boolean cekjawaban = (jawaban == 'B') || (jawaban == 'D');
        System.out.println("Hasil jawaban: " + cekjawaban);

    }
}
