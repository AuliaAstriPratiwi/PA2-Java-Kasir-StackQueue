import java.util.Locale;

// Queue (antrian) dengan prinsip FIFO, kapasitas maksimal 5 pelanggan
public class Queue {
    public static final int MAKS = 5;
    private Node front;   // pelanggan paling depan (akan dilayani)
    private Node rear;    // pelanggan paling belakang
    private int size;

    public Queue() {
        front = null;
        rear = null;
        size = 0;
    }

    public boolean isEmpty() { return front == null; }
    public boolean isFull() { return size >= MAKS; }
    public int getSize() { return size; }

    // Cek apakah nomor antrian sudah ada di dalam antrian
    public boolean ada(String kode) {
        Node bantu = front;
        while (bantu != null) {
            if (bantu.kode.equalsIgnoreCase(kode)) return true;
            bantu = bantu.next;
        }
        return false;
    }

    // ENQUEUE: menambah pelanggan di belakang antrian
    public boolean enqueue(String kode, String nama, long total) {
        if (isFull()) {
            return false;               // antrian penuh (maksimal 5)
        }
        Node baru = new Node(kode, nama, total);
        if (isEmpty()) {
            front = baru;
        } else {
            rear.next = baru;
        }
        rear = baru;
        size++;
        return true;
    }

    // DEQUEUE: mengeluarkan pelanggan paling depan (null jika kosong)
    public Node dequeue() {
        if (isEmpty()) {
            return null;
        }
        Node keluar = front;
        front = front.next;
        if (front == null) {
            rear = null;                // antrian menjadi kosong
        }
        keluar.next = null;
        size--;
        return keluar;
    }

    // Menampilkan seluruh antrian dari depan ke belakang
    public void tampilkan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Antrian saat ini:");
        Node bantu = front;
        int no = 1;
        while (bantu != null) {
            System.out.println(no + ". " + bantu.kode + " | " + bantu.nama
                    + " | Rp" + String.format(Locale.GERMANY, "%,d", bantu.total));
            bantu = bantu.next;
            no++;
        }
        System.out.println("Total antrian: " + size);
    }
}