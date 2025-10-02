package percabangan; // Menyatakan bahwa file ini ada di dalam package percabangan.

import java.util.Scanner; // Agar bisa menerima input dari keyboard.
public class percabanganif2 { // Nama class utama = percabanganif2.
    public static void main(String[] args) { // Titik awal program dijalankan.
        Scanner input = new Scanner(System.in); // objek scanner untuk membaca input user.
        int belanja; // variabel integer untuk menyimpan nilai belanja.

        System.out.print("Inputkan total belanja Anda: "); // Program menampilkan teks ke layar // User mengetik angka (misal 450000)
        belanja = input.nextInt(); // Nilai tersebut disimpan di variabel belanja.

        if (belanja >= 500000) { // Jika belanja >= 500000 → tampil pesan hadiah gantungan kunci.
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci"); // ika belanja < 500000 → program menghitung kekurangannya (500000 - belanja) lalu memberi tahu berapa tambahan belanja agar bisa dapat bonus.
        } else { // Ini dijalankan jika syarat if (belanja >= 500000) tidak terpenuhi. Artinya, kondisi ini berlaku kalau total belanja kurang dari Rp 500.0000
            int selisihbelanja = 500000 - belanja; // Menghitung kekurangan belanja agar mencapai minimal Rp 500.000.Misalnya user belanja Rp 450.000 → 500000 - 450000 = 50000.
            System.out.println("Belanja anda kurang dari Rp. 500.000"); // Memberitahu bahwa belanja masih di bawah Rp 500.000.
            System.out.println("Silahkan tamba lagi belanjanya senilai Rp. " + selisihbelanja); // Memberitahu berapa tambahan belanja yang harus dilakukan Contoh: kalau selisihbelanja = 50000, maka tampil →"Silahkan tamba lagi belanjanya senilai Rp. 50000"
            System.out.println("Agar bisa mendapatkan bonus gantungan kunci"); // Memberi penjelasan tambahan bahwa kalau mau dapat hadiah, belanjanya harus ditambah.
        }

    }
}
