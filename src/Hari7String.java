import java.util.Arrays;
import java.util.Scanner;

public class Hari7String {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan satu kata: ");
        String kata = input.next();

        System.out.println("Panjang: " + kata.length());
        System.out.println("Huruf pertama: " + kata.charAt(0));
        System.out.println("Huruf terakhir: " + kata.charAt(kata.length() - 1));
        System.out.println("Huruf besar: " + kata.toUpperCase());

        String[] kataku = new String[kata.length()];
        for (int i = 0; i < kata.length() ; i++) {
            kataku[i] = String.valueOf(kata.charAt(i));
        }

        System.out.println(Arrays.toString(kataku));

        for (int i = kataku.length - 1; i >= 0 ; i--) {
            System.out.print(kataku[i]);
        }
    }
}
