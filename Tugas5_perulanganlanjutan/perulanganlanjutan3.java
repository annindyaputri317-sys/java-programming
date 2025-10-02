package Tugas5_perulanganlanjutan;

public class perulanganlanjutan3 {
    public static void main(String[] args) {
        int deret = 1;
        int deretsebelumnya = 1;
        int penjumlahan = 0;

        while (true) {
            System.out.print(deret + " ");
            deret = deretsebelumnya + penjumlahan;
            penjumlahan = deretsebelumnya;
            deretsebelumnya = deret;

            if (deret >= 200) {
                break;
            }
        }
    }
}

