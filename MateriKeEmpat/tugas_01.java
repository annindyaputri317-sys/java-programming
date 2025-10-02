package MateriKeEmpat;

import java.util.Scanner;

public class tugas_01 {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       System.out.print("Inputkan Nama Lengkap: ");
       String nama = input.nextLine();

       System.out.print("Inputkan Usia: ");
       int usia = input.nextInt();

       System.out.print("Inputkan Kota Asal: ");
       String asal = input.next();

       System.out.print("Inputkan Tinggi: ");
       double tinggi = input.nextDouble();

       System.out.println("=======OutPut=======");  
       System.out.println("Nama Lengkap: " + nama);
       System.out.println("Umur: " + usia);
       System.out.println("Address: " + asal);
       System.out.println("Tinggi Badan: " + tinggi); 
    }

}