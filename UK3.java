import java.util.Scanner;
public class UK3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int jumlah = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 4 == 0) {
                System.out.print(i + " ");
                jumlah++;
            }
        }
        if (jumlah == 0) {
        System.out.println(" - ");
        }
        System.out.println("\nJumlah: " + jumlah);
    }
}