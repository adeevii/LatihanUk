import java.io.*;
import java.util.*;

public class StokArena {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        long[] stok = new long[N + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            stok[i] = Long.parseLong(st.nextToken());
        }

        int gagal = 0;
        for (int q = 0; q < Q; q++) {
            st = new StringTokenizer(br.readLine());
            int t = Integer.parseInt(st.nextToken());
            int i = Integer.parseInt(st.nextToken());
            long x = Long.parseLong(st.nextToken());

            if (t == 1) {
                stok[i] += x;
            } else if (stok[i] >= x) {
                stok[i] -= x;
            } else {
                gagal++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            if (i > 1) sb.append(' ');
            sb.append(stok[i]);
        }
        System.out.println(sb);
        System.out.println(gagal);
    }
}