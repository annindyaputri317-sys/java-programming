package operator_pemrograman;
import java.util.Scanner;

public class operatorArtimatika_1 {
    public static void main(String[] args) { // method utama yang akan dijalankan saat program dieksekusi
        Scanner input = new Scanner(System.in); //INPUT ADALAH untuk membaca data dari keyboard

        System.out.print("Inputkan alas: "); //menampilkan teks ke layar untuk pengguna memasukkan nilai alas
        int alas = input.nextInt(); //INT ADALAH membaca angka yang diketik pengguna lalu menyimpannya ke variabel alas

        System.out.print("Inputkan tinggi: "); //menampilkan teks ke layar untuk meminta pengguna memasukkan nilai tinggi
        int tinggi = input.nextInt(); //INT ADALAH membaca angka yang diketik prngguna lallu menyimpannya ke variabel tinggi

        double luasSegitiga = 0.5 * (alas * tinggi); //DOUBLE LUASSEGITIGA ADALAH menghitung luas segitiga dengan rumus 1/2*alas*tinggi, lalu menyimpannya ke variabel luas segitiga
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga); //menampilkan hasil perhitungan luas segitiga ke layar

    }

    
}
