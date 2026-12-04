import java.util.Scanner;

public class KelipatanTiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

       if (n < 3) {
        System.out.println("Kosong");
       } else {
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                if (i > 3) {
                    System.out.print(", ");
                }
                System.out.print(i);
            }
        }
        System.out.println();
       }
    }
}