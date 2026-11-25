public class Hari8Perpus {
    public static void main(String[] args) {
        Buku a = new Buku("mencari tuhan", "tere liye");

        a.pinjam();
        a.info();
        a.pinjam();

        a.kembalikan();
        a.info();

    }
}
