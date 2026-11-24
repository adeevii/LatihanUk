import java.util.Scanner;

public class totald{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = Integer.parseInt(input.nextLine());
        int totalDollar = 0;

        for (int i = 1; i <= n; i++) {
            String alasan = input.nextLine();

            if (alasan.equals("Koding")) {
                totalDollar += 2;
            } else if (alasan.equals("Pacaran")) {
                totalDollar += 10;
            } else {
                totalDollar += 5;
            }
        }
        System.out.println(totalDollar * 18000);
    }

}