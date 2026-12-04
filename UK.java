import java.util.Scanner;

public class UK {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int total = 0;

        for (int i = 0; i <= a; i++) {
           String status = input.nextLine();

           if (status.equals("Benar")) {
            total += 10;
           } else if (status.equals("Salah")) {
            total -= 3;
           } else {
            total += 0;
           }
        }
        System.out.println(total + " Poin");

        if (total >= 50) {
            System.out.println("LULUS");
        } else {
            System.out.println("TIDAK LULUS");
        }
    }
}