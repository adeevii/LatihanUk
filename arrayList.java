import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();

        list.add("Bubble Sort");
        list.add("Binary Search");
        list.add("KMP");
        list.add("Algoritma Kriptografi (AES)");
        list.add("Algoritma Graf (Dijkstra)");
        list.add("Algoritma Pemrograman Dinamis (Fibonacci)");
        list.add("Algoritma Greedy, Algoritma String Matching (Rabin-Karp)");
        list.add("Algoritma Mesin Pencari (PageRank)");  
        list.add("Algoritma Jaringan Syaraf Tiruan (Backpropagation)");  

        System.out.println("Daftar Algoritma: " + list);
        System.out.println();

        System.out.println("index ke 3: " + list.get(3));
        System.out.println("index ke 4: " + list.get(4));
        System.out.println("index terakhir: " + list.get(list.size() - 1));
        System.out.println();

        System.out.println("list sebelum terhapus: " + list);
        list.remove(4);
        list.remove(3);

        System.out.println("list setelah terhapus: " + list);
        System.out.println();

        System.out.println("Jumlah algoritma yang tercatat setelah penghapusan: " + list.size() + " Algoritma");

    }
}