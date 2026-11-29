public class Hari9Main {
    public static void main(String[] args) {
        Perpustkaan p = new Perpustkaan();

        p.tambahBuku(new Buku("bumi", "tere liye"));
        p.tambahBuku(new Buku("laskar pelangi", "andre hirata"));
        p.tambahBuku(new Buku("gundik", "rahmad"));
        p.tambahBuku(new Buku("bumi manusia", "pramoedya"));
        p.tambahBuku(new Buku("bulan", "tere liye"));

        p.tampilkanSemua();
        Buku hasil = p.cariBuku("bumi");
        hasil.info();

        p.pinjamBuku("bumi");
        p.pinjamBuku("bumi");
        p.pinjamBuku("Buku Hantu");
        p.tampilkanSemua();

        p.kembalikanBuku("Buku Hantu");
        p.kembalikanBuku("bu");

        p.tampilkanSemua();

        System.out.println("--");
        p.cariSemua("manusia");
    }
}
