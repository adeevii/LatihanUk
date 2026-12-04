import java.util.Scanner;

public class penjumlahan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        int n = input.nextInt();
        int genap = 0;
        int ganjil = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                genap += i;
            } else {
                ganjil += i;
            }
        }
        System.out.println("Jumlah bilangan genap: " + genap);
        System.out.println("Jumlah bilangan ganjil: " + ganjil);
    }
}