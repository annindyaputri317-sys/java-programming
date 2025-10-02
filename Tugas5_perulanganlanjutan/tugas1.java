package Tugas5_perulanganlanjutan;
import java.util.Scanner;

public class tugas1{
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i =1 ; i <= n; i++) {
           
            for (int j = 5; j >= i; j--) {
          System.out.print("*  ");
              
            }
            System.out.println();
        }
    }
}