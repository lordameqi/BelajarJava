public class Buku {
    String judul;
    String penulis;
    boolean dipinjam;

    Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.dipinjam = false;
    }

    void pinjam() {
        if (dipinjam) {
            System.out.println("Buku sedang dipinjam");
        } else {
            dipinjam = true;
            System.out.println("Berhasil meminjam " + judul);
        }
    }

    void kembalikan() {
        if (dipinjam) {
            dipinjam = false;
            System.out.println("Buku " + judul + " Berhasil dikembalikan");
        } else {
            System.out.println("Buku ini tidak sedang dipinjam");
        }
    }

    void info() {
        System.out.println(judul + " oleh " + penulis + " - " + (dipinjam ? "Dipinjam" : "Tersedia"));
    }
}
