import java.util.Scanner;

public class AlidasiPasanganTandaKurung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        char[] stack = new char[s.length()];
        int top = 0;   // banyak isi stack
        boolean valid = true;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                stack[top++] = c;
            } else {
                if (top == 0) {
                    valid = false;
                    break;
                }
                char buka = stack[--top];
                if ((c == ')' && buka != '(')
                 || (c == ']' && buka != '[')
                 || (c == '}' && buka != '{')) {
                    valid = false;
                    break;
                }
            }
        }

        if (top != 0) valid = false;

        System.out.println(valid ? "VALID" : "TIDAK VALID");
    }
}