import java.util.Scanner;

public class Hitung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 4 == 0) {
                System.out.print(" BUG GANDA");
            } else {
                System.out.print(" BUG BARU");
            }
        }
        System.out.println(" ");
    }
}
