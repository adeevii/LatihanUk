import java.util.Scanner;

public class Spesifikasi  {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka = Integer.parseInt(input.nextLine());
        String spesifikasi = input.nextLine();

        if (spesifikasi.equals("Photoshop") && angka <= 8) {
           System.out.println("PERFORMA MEGAP-MEGAP, SEGERA UPGRADE");
        } else {
            System.out.println("AMAN, LANJUTKAN DESAINMU");
        }
    }

}