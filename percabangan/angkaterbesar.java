package percabangan;

import java.util.Scanner; // Mengimpor Scanner agar bisa menerima input dari keyboard.

public class angkaterbesar { // Class utama = angkaterbesar.

    public static void main(String[] args) { // main() = titik awal program dijalankan.
        Scanner input = new Scanner(System.in); // Scanner input = untuk membaca angka yang dimasukkan user.

        System.out.print("Masukkan Angka Pertama: "); // Program meminta user memasukkan dua angka.
        int angka1 = input.nextInt(); 

        System.out.print("Masukkan Angka Kedua: "); // Disimpan dalam variabel angka1 dan angka2.
        int angka2 = input.nextInt();

        if (angka1 > angka2) {
            System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2); // Jika angka1 > angka2 → cetak bahwa angka pertama lebih besar.
        } else {
            System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1); // Jika tidak (berarti angka2 >= angka1) → cetak bahwa angka kedua lebih besar.
        }
    }
}