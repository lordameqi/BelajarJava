import java.util.Scanner;

public class Hari6Menu {
    static Scanner input = new Scanner(System.in);

    static void cekKabisat() {
        System.out.print("Masukkan tahun ");
        int tahun = input.nextInt();

        boolean kabisat = (tahun % 4 == 0 && tahun % 100 != 0) || tahun % 400 == 0;

        System.out.println(kabisat);
    }

    static void kalkulator() {
        System.out.print("Angka pertama: ");
        double a = input.nextDouble();

        System.out.print("Operator (+ - * /): ");
        String op = input.next();


        System.out.print("Angka kedua: ");
        double b = input.nextDouble();

        if (op.equals("+")) {
            System.out.println("Hasil: " + (a + b));
        } else if (op.equals("-")) {
            // isi sendiri
            System.out.println("Hasil: " + (a - b));
        } else if (op.equals("*")) {
            // isi sendiri
            System.out.println("Hasil: " + (a * b));
        } else if (op.equals("/")) {
            if (b == 0) {
                System.out.println("Tidak bisa dibagi 0");
            } else {
                System.out.println("Hasil: " + (a / b));
            }
            // cek dulu: kalau b == 0, cetak pesan. Kalau tidak, cetak a / b
        } else {
            // operator tidak dikenal
            System.out.println("Operator tidak dikenal");
        }
    }

    static void tebakAngka() {
        int rahasia = (int) (Math.random() * 100) + 1;

        int tebakan = -1;
        int jumlahTebakan = 0;
        System.out.println("rahasia " + rahasia);

        while (tebakan != rahasia) {
            System.out.print("Tebak angka ");
            tebakan = input.nextInt();

            jumlahTebakan++;

            if (tebakan > rahasia) {
                System.out.println("terlalu besar");
            } else if (tebakan < rahasia) {
                System.out.println("terlalu kecil");
            } else {
                System.out.println("bener kmu menebak " + jumlahTebakan + " kali");
            }
        }
    }

    public static void main(String[] args) {
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("=== MENU ===");
            System.out.println("1. Cek Kabisat");
            System.out.println("2. Kalkulator");
            System.out.println("3. Tebak angka");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                cekKabisat();
            } else if (pilihan == 2) {
                kalkulator();
            } else if (pilihan == 3) {
                tebakAngka();
            } else if (pilihan == 0) {
                System.out.println("Sampe jumpa lagi");
            } else {
                System.out.println("Tidak valid");
            }
        }
    }
}
