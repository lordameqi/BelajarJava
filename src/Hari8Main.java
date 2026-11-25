public class Hari8Main {
    public static void main(String[] args) {
        Siswa s1 = new Siswa("Rachmad", 80);
        Siswa s2 = new Siswa("Budi", 60);

        s1.perkenalan();
        s2.perkenalan();
        System.out.println("nilai s2 awal " + s2.lulus());

        s2.naikNilai(20);
        s2.perkenalan();
        System.out.println("nilai s2 akhir " + s2.lulus());
    }
}
