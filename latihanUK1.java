import java.util.Scanner;

public class latihanUK1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int k = input.nextInt();
        int p = input.nextInt();

        int SisaGelas = k - p;
        int t = input.nextInt();
        int jatahKopi = SisaGelas % t;
        System.out.println("Jatah kopi saya: " + jatahKopi + " gelas!");
    }
}