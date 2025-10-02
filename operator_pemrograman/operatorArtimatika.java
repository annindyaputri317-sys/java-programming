package operator_pemrograman;
public class operatorArtimatika {
    //mendefinisikan package dan class java bernama operatorArtimatika
    public static void main(String[] args) {
        //funsi utama yang dijalankan pertama saat program dimulai
        int angka1 = 10;
        int angka2 = 5;
        int hasil;
        //angka1 dan angka2 adalah dua bilangan yang akan dihitung
        //hasil digunakan untuk menyimpan hasil operasi yang akan ditampilkan 

        // Penjumlahan
        hasil = angka1 + angka2;
        System.out.println("Hasil penjumlahan = " + hasil);
        //menjumlahkan 10 + 5 = hasil =5

        // Pengurangan
        hasil = angka1 - angka2;
        System.out.println("Hasil pengurangan = " + hasil);
        //mengurangkan 10 - 5 = hasil = 5

        // Perkalian 
        hasil = angka1 * angka2;
        System.out.println("Hasil perkalian = " + hasil);
        //mengalikan 10 * 5 = hasil = 50

        // Pembagian
        hasil = angka1 / angka2;
        System.out.println("Hasil pembagian = " + hasil);
        // membagi 10 / 5 =  hasil = 2 (karena menggunakan int, hasil pembagian dibulatkan ke bawah jika tidak genap)

        // Modulus
        hasil = angka1 % angka2;
        System.out.println("Hasilmodulud = " + hasil);
        //menghitung sisa bagi 10 % 5 = hasil = 0 (karena 10nhabis dibagi 5)
    }

}
