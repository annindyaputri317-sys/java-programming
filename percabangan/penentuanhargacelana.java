package percabangan;

import java.io.*; // Mengimpor library untuk input/output.

public class penentuanhargacelana { 
    public static void main(String[] args) throws IOException { // diperlukan karena readLine() bisa menimbulkan error (exception)
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); // digunakan untuk membaca input berupa teks/string dari keyboard.

        System.out.print("Merknya apa: "); // User diminta memasukkan merk celana (misalnya "ABC" atau "DEF").
        String merk = input.readLine(); // User diminta memasukkan merk celana (misalnya "ABC" atau "DEF").

        int ukuran = 0; // ukuran untuk menyimpan ukuran celana, harga untuk harga yang ditentukan.
        int harga = 0; //  ukuran untuk menyimpan ukuran celana, harga untuk harga yang ditentukan.

        if (merk.equals("ABC")) { // Program minta input ukuran.
            System.out.print("Ukurannya apa: "); // Jika ukuran 26–30 → harga = Rp 160.000
            ukuran = Integer.parseInt(input.readLine()); // Integer.parseInt mengubah input string jadi angka (integer).

            if (ukuran >= 26 && ukuran <= 30) { // Output: tampilkan merk, ukuran, harga.
                harga = 160000;
            } else if (ukuran >= 31 && ukuran <= 34) { // Output: tampilkan merk, ukuran, harga.
                harga = 180000;
            }

            System.out.println("Merk: " + merk); // menampilkan merk yang dimasukkan user.
            System.out.println("Ukuran: " + ukuran); // menampilkan ukuran celana yang dipilih user.
            System.out.println("Harga: Rp. " + harga); // menampilkan harga celana yang sudah ditentukan dari logika if-else.
        } else if (merk.equals("DEF")) { // Input dibaca dalam bentuk string lalu diubah menjadi angka dengan Integer.parseInt.
            System.out.print("Ukurannya apa: "); // 
            ukuran = Integer.parseInt(input.readLine());

            if (ukuran >= 26 && ukuran <= 30) { // Ukuran 26–30 → harga Rp 210.000
                harga = 210000;
            } else if (ukuran >= 31 && ukuran <= 34) { // Ukuran 31–34 → harga Rp 220.000
                harga = 220000;
            }

            System.out.println("Merk: " + merk); // Merk yang dipilih
            System.out.println("Ukuran: " + ukuran); // Ukuran yang diinput
            System.out.println("Harga: Rp. " + harga); // Harga sesuai aturan
        }
    }
}