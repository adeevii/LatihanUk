import java.util.Scanner;

public class ukurTampan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i % 3 == 0) {
                System.out.print(" Mas Bahlil Ganteng");
            } else {
                System.out.print(" MBG");
            }
        }
        System.out.println();
    }
}