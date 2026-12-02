import java.util.ArrayList;

public class Perpustkaan {
    ArrayList<Buku> daftar = new ArrayList<>();

    void tambahBuku(Buku b) {
        daftar.add(b);
        System.out.println("Ditambahkan: " + b.judul);
    }

    void tampilkanSemua() {
        for (int i = 0; i < daftar.size(); i++) {
            daftar.get(i).info();
        }
    }

    Buku cariBuku(String judul) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).judul.toLowerCase().contains(judul.toLowerCase())) {
                return daftar.get(i);
            }
        }
        return null;
    }

    void pinjamBuku(String judul) {
        Buku b = cariBuku(judul);
        if (b == null) {
            System.out.println("Buku tidak ditemukan");
        } else {
            b.pinjam();
        }
    }

    void kembalikanBuku(String judul) {
        // cari bukunya, cek null, lalu panggil method di Buku
        Buku b = cariBuku(judul);
        if (b == null) {
            System.out.println("Buku tidak ditemukan");
        } else {
            b.kembalikan();
        }
    }

    void cariSemua(String kata){
        boolean ketemu = false;
        for (int i = 0; i < daftar.size(); i++) {
            if(daftar.get(i).judul.toLowerCase().contains(kata.toLowerCase())){
                daftar.get(i).info();
                ketemu = true;
            }
        }
        if(!ketemu){
            System.out.println("Tidak ada buku yg cocok");
        }
    }

    int jumlahBuku(){
        return daftar.size();
    }


}
