package percabangan;

import java.util.Scanner; // mengimpor class Scanner dari library java supaya bisa menerima input dari keyboard

public class percabanganif1 { // mendenifisikan class utama dengan nama percabanganif1
    public static void main(String[] args) { //  method utama yang pertama kali di jalankan saat program dieksekusi
        Scanner input = new Scanner(System.in); // membuat objek Scanner untuk input
        int belanja; // variabel untuk menyimpan total belanja

        System.out.println("Inputkan total belanja anda: "); // menampilkan pesan ke layar agar user menginputkan total belanja
        belanja = input.nextInt(); // membaca input angka dari user
         
        // pengecekan kondisi
        if (belanja >= 500000) { //struktur percabangan kondisi
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci"); // output yng muncul jika kondisi if bernilai true
        }
    }
}
