import java.util.Scanner;

public class Kelipatan5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            
            if (i % 5 == 0 && i % 2 == 0) {
                System.out.print(" BOOM TOTAL TIMEOUT  ");
            } else {
                System.out.print("PING ");
            }
        }
    }
}