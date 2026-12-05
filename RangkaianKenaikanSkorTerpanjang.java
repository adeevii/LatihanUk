import java.util.Scanner;

public class RangkaianKenaikanSkorTerpanjang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] skor = new long[n];
        for (int i = 0; i < n; i++) {
            skor[i] = sc.nextLong();
        }

        int awalSekarang = 0;   // indeks awal rangkaian yang sedang berjalan
        int terbaikPanjang = 1; // panjang rekor
        int terbaikAwal = 0;    // indeks awal rekor
        int terbaikAkhir = 0;   // indeks akhir rekor

        for (int i = 1; i < n; i++) {
            if (skor[i] > skor[i - 1]) {
                // rangkaian berlanjut
            } else {
                awalSekarang = i;   // rangkaian putus, mulai yang baru
            }

            int panjangSekarang = i - awalSekarang + 1;
            if (panjangSekarang > terbaikPanjang) {
                terbaikPanjang = panjangSekarang;
                terbaikAwal = awalSekarang;
                terbaikAkhir = i;
            }
        }

        System.out.println(terbaikPanjang + " " + (terbaikAwal + 1) + " " + (terbaikAkhir + 1));
        sc.close();
    }
}