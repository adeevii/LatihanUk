import java.util.ArrayList;
import java.util.Scanner;

public class UK2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String tambahBaru = input.nextLine();
        int hapus = Integer.parseInt(input.nextLine());
        String penyusup = input.nextLine();

        ArrayList<String> daftar = new ArrayList<>();
        daftar.add("Nasi goreng");
        daftar.add("Es teh");

        daftar.add(tambahBaru);
        daftar.remove(hapus);
        daftar.remove(0);
        daftar.add(0, penyusup);
        
        System.out.println(String.join(", ", daftar));
    }
}