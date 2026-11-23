public class Hari7Array {
    public static void main(String[] args) {
        int[] nilai ={80, 90, 70, 85, 60};
        int total = 386;
        int tertinggi = nilai[0];
        int terendah = nilai[0];
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai ke-"+i+" : "+ nilai[i]);
//            total+= nilai[i];
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }
        double rata = (double) total / nilai.length;

        System.out.println("Total: " + total);
        System.out.println("Rata-rata: " + rata);
        System.out.println("Tertinggi: " + tertinggi);
        System.out.println("Terendah: " + terendah);
    }
}
