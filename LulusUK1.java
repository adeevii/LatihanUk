import java.util.Scanner;

public class LulusUK1 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        if (a >= 20 && b >= 20 && c >= 20 && a + b + c > 70) {
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }

        
    }
}   