import java.util.Scanner;

public class Main {

    // Menampilkan menu utama
    static void tampilMenu() {
        System.out.println("=== SISTEM KASIR TOKO ===");
        System.out.println("1. Tambah Antrian");
        System.out.println("2. Layani Pelanggan");
        System.out.println("3. Tampilkan Antrian");
        System.out.println("4. Lihat Riwayat Transaksi");
        System.out.println("5. Keluar");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue antrian = new Queue();      // antrian pelanggan (FIFO)
        Stack riwayat = new Stack();      // riwayat transaksi (LIFO)
        int pilih = 0;

        tampilMenu();   // menu ditampilkan sekali di awal

        while (pilih != 5) {
            System.out.println();
            System.out.print("Pilih menu: ");
            try {
                pilih = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                pilih = 0;
            }

            switch (pilih) {
                case 1:
                    // ---- ENQUEUE: tambah pelanggan ke antrian ----
                    if (antrian.isFull()) {
                        System.out.println("Antrian penuh! Maksimal " + Queue.MAKS
                                + " pelanggan. Layani pelanggan terlebih dahulu.");
                        break;
                    }
                    System.out.print("Masukkan Nomor Antrian: ");
                    String nomor = input.nextLine().trim();
                    System.out.print("Masukkan Nama Pelanggan: ");
                    String nama = input.nextLine().trim();
                    System.out.print("Masukkan Total Belanja: ");
                    String teksTotal = input.nextLine().trim();

                    // Validasi input
                    long total;
                    try {
                        total = Long.parseLong(teksTotal);
                    } catch (NumberFormatException e) {
                        System.out.println("Gagal! Total belanja harus berupa angka.");
                        break;
                    }

                    if (nomor.isEmpty() || nama.isEmpty()) {
                        System.out.println("Gagal! Nomor antrian & nama wajib diisi.");
                    } else if (total <= 0) {
                        System.out.println("Gagal! Total belanja harus lebih dari 0.");
                    } else if (antrian.ada(nomor)) {
                        System.out.println("Gagal! Nomor antrian sudah ada.");
                    } else {
                        antrian.enqueue(nomor, nama, total);
                        System.out.println("Data pelanggan ditambahkan ke antrian!");
                    }
                    break;

                case 2:
                    // ---- DEQUEUE + PUSH ke stack ----
                    Node dilayani = antrian.dequeue();
                    if (dilayani == null) {
                        System.out.println("Antrian kosong, tidak ada pelanggan.");
                    } else {
                        System.out.println("Melayani pelanggan " + dilayani.kode
                                + " (" + dilayani.nama + ")");
                        riwayat.push(dilayani.kode, dilayani.nama, dilayani.total);
                        System.out.println("Transaksi disimpan ke riwayat.");
                    }
                    break;

                case 3:
                    // ---- Tampilkan antrian saat ini ----
                    antrian.tampilkan();
                    break;

                case 4:
                    // ---- Tampilkan riwayat (LIFO) ----
                    riwayat.tampilkan();
                    break;

                case 5:
                    System.out.println("Terima kasih, program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, silakan pilih 1-5.");
                    tampilMenu();
            }
        }
        input.close();
    }
}