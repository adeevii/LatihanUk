import java.util.Scanner;

public class RotasiKursi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] a = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int[][] hasil = new int[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                hasil[j][n - 1 - i] = a[i][j];
            }
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (j > 0) out.append(' ');
                out.append(hasil[i][j]);
            }
            out.append('\n');
        }

        System.out.print(out);
        sc.close();
    }
}