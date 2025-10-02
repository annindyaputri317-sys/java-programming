package percabangan;

import java.util.Scanner; // Mengimpor class Scanner supaya bisa membaca input dari keyboard.

public class angkaganjilgenap { // Class utama = angkaganjilgenap.

    public static void main(String[] args) { // main() = titik masuk program.
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk input dari user.

        System.out.print("Inputkan Angka Pertama: "); // User diminta memasukkan dua angka.
        int angka1 = input.nextInt();

        System.out.print("Inputkan Angka Kedua: "); // Hasil input disimpan di variabel angka1 dan angka2.
        int angka2 = input.nextInt();

        if (angka1 % 2 == 0) { // Operator modulus % digunakan untuk mencari sisa bagi
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP"); // Jika angka1 % 2 == 0 → sisa bagi = 0 → bilangan genap.
        } else {
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL"); // Jika tidak → bilangan ganjil.
        }

        if (angka2 % 2 == 0) { 
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
        } else {
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
            // Logika sama dengan angka pertama, tapi untuk angka kedua.
        }
    }
}