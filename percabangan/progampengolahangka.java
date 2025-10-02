package percabangan;

import java.util.Scanner; // Import library Scanner untuk membaca input dari user.
public class progampengolahangka { // Class utama bernama progampengolahangka.
    public static void main(String[] args) { // Membuat objek Scanner untuk membaca input dari keyboard.
        Scanner input = new Scanner(System.in); // Variabel angka1 dan angka2 disiapkan untuk menampung angka yang diinput user
        int angka1 = 0, angka2 = 0;

        System.out.println("Pilihan menu:"); // Program menampilkan 2 pilihan menu.
        System.out.println("1. Penentuan Angka Terbesar"); // User memasukkan angka 1 atau 2 untuk memilih menu.
        System.out.println("2. Penentuan Angka Ganjil dan Genap"); 
        System.out.print("Masukkan pilihan Anda: "); // Input user disimpan di pilihanmenu.
        int pilihanmenu = input.nextInt();

        switch (pilihanmenu) { // switch-case dipakai untuk mengeksekusi menu sesuai pilihan user.
            case 1: // case 1 → Jalankan fitur angka terbesar.
                System.out.print("Inputkan Angka Pertama: "); // User input dua angka.
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: "); // Jika angka1 > angka2, maka angka pertama lebih besar.
                angka2 = input.nextInt();                     // Jika tidak, maka angka kedua lebih besar.

                if (angka1 > angka2) {
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
                } else {
                    System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
                }
                break;

            case 2: case 2 → jalankan fitur ganjil genap 
                System.out.print("Inputkan Angka Pertama: "); // User input dua angka lagi.
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: "); // Dicek pakai modulus %:
                angka2 = input.nextInt();                  // Jika angka % 2 == 0 → Genap.
                                                           // Jika tidak → Ganjil.
                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP"); 
                } else {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                if (angka2 % 2 == 0) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
                }
                break;

            default: default → Jika input bukan 1 atau 2, tampilkan pesan error.
                System.out.println("Pilihan Anda tidak tersedia");
        }
    }
}