public class BiodataLengkap {
    public static void main(String[] args) {
        // Data biodata lengkap
        String namaLengkap = "Annindya putri arisanti";
        String namaPanggilan = "Anin";
        String tempatLahir = "Sidoarjo";
        String tanggalLahir = "24 Maret 2010";
        char jenisKelamin = 'P';
        int umur = 15;
        String alamat = "Jl. pahlawan I no 45 lemahasin gedangan";
        float tinggiBadan = 149; // dalam cm
        double beratBadan = 49.5;   // dalam kg
        String makananKesukaan = "Gacoan geprek Bakso";
        String minumanKesukaan = "Matcha";

        // Menampilkan biodata
        System.out.println("=== BIODATA LENGKAP ===");
        System.out.println("Nama Lengkap       : " + namaLengkap);
        System.out.println("Nama Panggilan     : " + namaPanggilan);
        System.out.println("Tempat, Tanggal Lahir : " + tempatLahir + ", " + tanggalLahir);
        System.out.println("Jenis Kelamin      : " + jenisKelamin);
        System.out.println("Umur               : " + umur + " tahun");
        System.out.println("Alamat             : " + alamat);
        System.out.println("Tinggi Badan       : " + tinggiBadan + " cm");
        System.out.println("Berat Badan        : " + beratBadan + " kg");
        System.out.println("Makanan Kesukaan   : " + makananKesukaan);
        System.out.println("Minuman Kesukaan   : " + minumanKesukaan);
    }
}