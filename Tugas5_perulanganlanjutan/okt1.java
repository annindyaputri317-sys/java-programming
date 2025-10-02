package Tugas5_perulanganlanjutan;

    import java.util.Scanner;

public class okt1 {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tinggi = input.nextInt();

        System.out.println("Output:");
        for (int i = tinggi; i >= 1; i--) {
        
          
            for (int j = i; j <= tinggi; j++) {
                // j = i bearti
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
