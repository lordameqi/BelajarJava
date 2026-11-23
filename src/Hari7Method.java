public class Hari7Method {
    public static void main(String[] args) {
        int[] nilai = {80, 90, 70, 85, 60};
        System.out.println("Rata-rata: " + rataRata(nilai) + " tertinggi " + tertinggi(nilai) + " terendah " + terendah(nilai));
    }


    static double rataRata(int[] data) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return (double) total / data.length;
    }

    static int tertinggi(int[] data) {
        int tertinggi = data[0];
        for (int i = 0; i < data.length; i++) {
            if (data[i] > tertinggi) {
                tertinggi = data[i];
            }
        }
        return tertinggi;
    }

    static int terendah(int[] data) {
        int terendah = data[0];
        for (int i = 0; i < data.length; i++) {
            if (data[i] < terendah) {
                terendah = data[i];
            }
        }
        return terendah;
    }
}
