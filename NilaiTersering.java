import java.util.Scanner;

public class NilaiTersering {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] m = new int[101];

        for (int i = 0; i < n; i++) {
            int x = input.nextInt();
            m[x]++;
        
        }
        int nilai  = 0;
        for (int i = 1; i < 100; i++) {
            if (m[i] > m[nilai]) {
                nilai = i;
            }
        }
        System.out.println(nilai + " " + m[nilai]);
    }
}