import java.util.Scanner;

public class Hari10Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Perpustkaan p = new Perpustkaan();
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("=== PERPUSTAKAAN ===");
            System.out.println("1. Tambah buku");
            System.out.println("2. Tampilkan semua");
            System.out.println("3. Cari buku");
            System.out.println("4. Pinjam buku");
            System.out.println("5. Kembalikan buku");
            System.out.println("6. Jumlah buku");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.print("Judul: ");
                String judul = input.nextLine();
                System.out.print("Penulis: ");
                String penulis = input.nextLine();
                p.tambahBuku(new Buku(judul, penulis));
            } else if (pilihan == 2) {
                p.tampilkanSemua();
            } else if (pilihan == 3) {

                System.out.print("Masukkan kata kunci: ");
                String a = input.nextLine();
                p.cariSemua(a);
            } else if (pilihan == 4) {

                System.out.print("Judul buku: ");
                String a = input.nextLine();
                p.pinjamBuku(a);
            } else if (pilihan == 5) {

                System.out.print("Judul buku: ");
                String a = input.nextLine();
                p.kembalikanBuku(a);
            } else if (pilihan == 6) {

                System.out.print("Jumlah buku: " + p.jumlahBuku());

            } else if (pilihan == 0) {
                System.out.println("Sampai jumpa!");
            } else {
                System.out.println("Pilihan tidak valid");
            }
        }
    }
}
