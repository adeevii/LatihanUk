import java.util.Scanner;

public class euro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int saldo = Integer.parseInt(input.nextLine());
        int n = Integer.parseInt(input.nextLine());

        for (int i = 1; i <= n; i++) {
            String AI = input.nextLine();

            if (AI.equals("ChatGPT")) {
                saldo -= 20;
            }  else if (AI.equals("Claude")) {
                saldo -= 25;
            } else {
                saldo -= 15;
            }
        }
        System.out.println(saldo * 16000);
    }
}