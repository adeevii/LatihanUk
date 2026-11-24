import java.util.Scanner;

public class jaringan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String provider = input.nextLine();
        int kecepatan = Integer.parseInt(input.nextLine());

        if (provider.equals("MbgNet") && kecepatan < 10) {
            System.out.println("MISKIN BANDWITH");
        } else {
            System.out.println("AMAN, LANJUTKAN KODINGANMU");
        }
    }
}