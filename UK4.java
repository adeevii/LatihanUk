import java.util.Scanner;

public class UK4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int lulus = 0;
        int tidakLulus = 0;

        for (int i = 1; i <= n; i++) {
            int nilai = input.nextInt();

            if (nilai >= 70) {
                lulus++;
            } else {
                tidakLulus++;
            }
        }
        System.out.println("Lulus: " + lulus);
        System.out.println("Tidak Lulus: " + tidakLulus);
    }
}