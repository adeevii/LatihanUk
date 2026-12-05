import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class MenentukanPeringkatKompetisi {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int[] s = a.clone();
        Arrays.sort(s);
        
        for(int b : s){
            System.out.println(b);
        }

        HashMap<Integer, Integer> rank = new HashMap<>();
        for (int i = 0; i < n; i++) rank.put(s[i], n - i);

        StringBuilder out = new StringBuilder();
        for (int x : a) out.append(rank.get(x)).append(' ');
        System.out.println(out);
    }
    
}