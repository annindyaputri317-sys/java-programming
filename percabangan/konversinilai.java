package percabangan;

import java.util.Scanner; // Mengimpor Scanner supaya bisa membaca input dari keyboard.

public class konversinilai { // Class utama konversinilai.

    public static void main(String[] args) { // main() adalah titik awal program.
        Scanner input = new Scanner(System.in); // Scanner input dipakai untuk menerima nilai (score) dari user.

        System.out.print("Masukkan score angka: "); // Program meminta user memasukkan angka score (misalnya 85).
        int score = input.nextInt(); // Nilai tersebut disimpan dalam variabel score.
        String nilailhuruf; // Variabel ini dipakai untuk menyimpan hasil konversi score ke nilai huruf (A–E).

        if (score >= 80 && score <= 100) { // 80–100 → "A"
            nilailhuruf = "A";
        } else if (score >= 71 && score <= 80) { // 71–80 → "B"
            nilailhuruf = "B";
        } else if (score >= 51 && score <= 70) { // 51–70 → "C"
            nilailhuruf = "C"; 
        } else if (score >= 21 && score <= 50) { // 21–50 → "D"
            nilailhuruf = "D";
        } else {
            nilailhuruf = "E"; // ≤20 atau >100 → "E"
        }

        System.out.println("Nilainya adalah " + nilailhuruf); // Menampilkan hasil konversi nilai angka ke nilai huruf.
    }
}