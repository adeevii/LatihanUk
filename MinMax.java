import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int tim = 0, terbaik = -1;

        for (int i = 1; i <= a; i++) {
            int total = 0, max = 0, min = 1000;

            for (int j = 0; j < b; j++) {
                int s = input.nextInt();
                total += s;
                max = Math.max(max, s);
                min = Math.min(min, s);
            }
            int nilai = total - max - min;
            if (nilai > terbaik) {
                terbaik = nilai;
                tim = i;
            }
        }
        System.out.println(tim + " " + terbaik);

    }
}