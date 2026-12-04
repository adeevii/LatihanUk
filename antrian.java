import java.util.ArrayList;
import java.util.Scanner;

public class antrian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String tambah = input.nextLine();
        String tambah1 = input.nextLine();
        int hapus = Integer.parseInt(input.nextLine());

        ArrayList<String> nama = new ArrayList<>();
        nama.add("Alif");
        nama.add("Nazla");

        nama.add(0, tambah);
        nama.add(tambah1);
        nama.remove(0);
        nama.remove(hapus); 

        System.out.println(String.join(", ", nama));

    }
}