package percabangan;

import java.util.Scanner; // Mengimpor Scanner untuk membaca input dari keyboard.

public class konversiBulanKe { // Class utama bernama konversiBulanKe.
    public static void main(String[] args) { // main() adalah titik awal program.
        Scanner input = new Scanner(System.in); // Scanner input dipakai untuk menerima angka dari user.

    System.out.print("Inputkan angka hari: "); // Program meminta user memasukkan angka 1–7.
    int angkahari = input.nextInt(); // Nilainya disimpan dalam variabel angkahari.

    switch (angkahari) {
        case 1:
        System.out.println("Hari Minggu"); // Jika angkahari = 1 → tampil Hari Minggu
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        case 2:
        System.out.println("Hari Senin"); // Jika angkahari = 2 → tampil Hari Senin
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        case 3:
        System.out.println("Hari Selasa"); // Jika angkahari = 3 → tampil Hari Selasa
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        case 4:
        System.out.println("Hari Rabu"); // Jika angkahari = 4 → tampil Hari Rabu
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        case 5:
        System.out.println("Hari Kamis"); // Jika angkahari = 5 → tampil Hari Kamis
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        case 6:
        System.out.println("Hari Jum\'at"); // Jika angkahari = 6 → tampil Hari Jum’at
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        case 7:
        System.out.println("Hari Sabtu"); // Jika angkahari = 7 → tampil Hari Sabtu
        break; // digunakan agar program berhenti di case yang cocok dan tidak lanjut ke case lain.
        default:
        System.out.println("Angka yang anda inputkan tidak tersedia"); // Jika angka selain 1–7 → tampil "Angka yang anda inputkan tidak tersedia"
    }
 }

}