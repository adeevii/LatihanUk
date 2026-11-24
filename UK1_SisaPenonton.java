import java.util.Scanner;

public class UK1_SisaPenonton {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();   
        int b = input.nextInt();   

        int sisaPenonton = a - b;          
        int telantar = sisaPenonton % 5;   

        System.out.println("Ada " + telantar + " penonton garing yang telantar!");
    }
}