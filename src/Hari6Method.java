public class Hari6Method {
    static void cetakGaris(int panjang, String simbol) {
        for (int i = 1; i <= panjang; i++) {
            System.out.print(simbol);
        }
        System.out.println();
    }

    static boolean apakahGenap(int angka) {
        return angka % 2 == 0;
    }

    static int luasPersegiPanjang(int panjang, int lebar) {
        return panjang * lebar;
    }

    static int kelilingPersegiPanjang(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        cetakGaris(10, "-");
        cetakGaris(25, "=");

        System.out.println(apakahGenap(8));
        System.out.println(apakahGenap(7));
        System.out.println(apakahGenap(0));
        System.out.println(apakahGenap(-3));


        System.out.println(luasPersegiPanjang(5, 3));
        System.out.println(luasPersegiPanjang(10, 4));
        System.out.println(kelilingPersegiPanjang(5,3));

        System.out.println("Luas: " + luasPersegiPanjang(5, 3) + ", Keliling: " + kelilingPersegiPanjang(5, 3));
    }
}
