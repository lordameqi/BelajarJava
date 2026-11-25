public class Siswa {
    String namaku;
    int nilai;

    Siswa(String nama, int nilai) {
        namaku = nama;
        this.nilai = nilai;
    }

    void perkenalan() {
        System.out.println("Halo, aku " + namaku + ", nilaiku " + nilai);
    }

    boolean lulus() {
        return nilai >= 75;
    }

    void naikNilai(int x) {
        nilai += x;
    }

}
