package operator_pemrograman;
import java.io.*;

public class operatorArtimatika_2 {
    public static void main(String[] args) throws IOException { //method utama yang vdijalankan saat program dieksekusi. tambahan throws IOException diperlukan karena BufferedReader bisa menyebabkan error input/output
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); //membuat objek BufferedReader untuk membaca input dari keyboard

        System.out.print("Inputkan nilai a: "); //menampilkan pesan ke layar supaya user memasukkan nilai a
        int a = Integer.parseInt(input.readLine()); //membaca input berupa string, lalu mengubahnya menjadi integer dengan Integer.parseInt()

        System.out.print("Inputkan nilai b: "); //menampilkan pesan ke layar supaya user memasukkan nilai b
        int b = Integer.parseInt(input.readLine()); //membaca input berupa string, lalu mengubahnya menjadi integer dengan Integer.parseInt()

        System.out.print("Inputkan nilai c: "); //menampilkan pesan ke layar supaya user memasukkan nilai c 
        int c = Integer.parseInt(input.readLine()); //membaca input berupa string, lalu mengubahnya menjadi integer dengan Integer.parseInt()

        int hasil = a + b * c; //melakukan perhitungan dengan rumus a+b*c
        System.out.println("\nMaka Hasil Perhitungan = " + hasil); //menampilkan hasil perhitungan ke layar
    }
    
}
