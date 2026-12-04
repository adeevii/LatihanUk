import java.util.Scanner;

public class totalKopi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int x = input.nextInt();
        int y = input.nextInt();

        int sisa = x - y;
        int penuh = sisa / 5;
        int total = penuh * 5;

        System.out.println("Total ada " + total + " bungkus kopi di dalam kardus yang terisi penuh");
    }
}