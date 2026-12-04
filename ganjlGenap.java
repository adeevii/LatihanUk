import java.util.Scanner;

public class ganjlGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();

        int n = a + b;

        if (n % 2 == 0) {
            n += 1;
        } else {
            n += 2;
        }
        System.out.println("Jumlah: " + n);
    }
}