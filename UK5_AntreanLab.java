import java.util.ArrayList;
import java.util.Scanner;

public class UK5_AntreanLab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Tiga input: nama (String), indeks (int), nama (String).
        // Semua dibaca dengan nextLine() agar aman dari bug "enter" sisa.
        String namaBaru = input.nextLine();
        int indeksUsir = Integer.parseInt(input.nextLine());
        String penyusup = input.nextLine();

        // ArrayList = daftar yang ukurannya bisa bertambah/berkurang
        ArrayList<String> antrean = new ArrayList<>();
        antrean.add("Alif");
        antrean.add("Nazla");

        antrean.add(namaBaru);       // 1. tambah di akhir antrean
        antrean.remove(indeksUsir);  // 2. usir berdasarkan nomor indeks
        antrean.remove(0);           // 3. yang paling depan selesai diperiksa
        antrean.add(0, penyusup);    // 4. penyusup masuk di paling awal

        // Gabungkan isi daftar dengan pemisah ", "
        System.out.println(String.join(", ", antrean));
    }
}