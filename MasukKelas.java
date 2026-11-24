import java.util.Scanner;

public class MasukKelas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int m = Integer.parseInt(input.nextLine());
        String status = input.nextLine();

        if (m <= 0 || status.equals("YA")) {
            System.out.println("Silahkan masuk");
        } else  {
            System.out.println("Ditolak dosen");
        }

    }
    
}