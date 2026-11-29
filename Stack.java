import java.util.Locale;

// Stack (tumpukan) dengan prinsip LIFO untuk riwayat transaksi
public class Stack {
    private Node top;   // transaksi paling baru
    private int size;

    public Stack() {
        top = null;
        size = 0;
    }

    public boolean isEmpty() { return top == null; }

    // PUSH: menyimpan transaksi baru di puncak stack
    public void push(String kode, String nama, long total) {
        Node baru = new Node(kode, nama, total);
        baru.next = top;
        top = baru;
        size++;
    }

    // Menampilkan riwayat dari transaksi terbaru ke terlama
    public void tampilkan() {
        if (isEmpty()) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }
        System.out.println("Riwayat Transaksi (terbaru ke lama):");
        Node bantu = top;
        int no = 1;
        while (bantu != null) {
            System.out.println(no + ". " + bantu.kode + " | " + bantu.nama
                    + " | Rp" + String.format(Locale.GERMANY, "%,d", bantu.total));
            bantu = bantu.next;
            no++;
        }
        System.out.println("Total transaksi: " + size);
    }
}