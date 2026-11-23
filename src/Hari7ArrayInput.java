import java.util.Arrays;
import java.util.Scanner;

public class Hari7ArrayInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah siswa: ");
        int n = input.nextInt();

        int[] nilai = new int[n];
        int total = 0;


        for (int i = 0; i < n; i++) {
            System.out.print("Nilai siswa ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();

        }

        System.out.println(Arrays.toString(nilai));
        int tertinggi = nilai[0];
        int terendah = nilai[0];

        for (int i = 0; i <= nilai.length; i++) {
            total += nilai[i];
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }


        double rata = (double) total / nilai.length;

        // bagian bawah ini salin dari Hari7Array:
        // total, tertinggi, terendah, rata-rata, lalu cetak
        System.out.println("total " + total);
        System.out.println("tertinggi " + tertinggi);
        System.out.println("terendah " + terendah);
        System.out.println("rata rata " + rata);
    }
}