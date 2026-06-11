package ALL;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Aplikasi {
    private Queue<Transaksi> transaksiTerbaru;
    private Map<String, Double> pengeluaranPerKategori;  // Gunakan HashMap untuk implementasi Map
    private LinkedList<Transaksi> semuaTransaksi;
    private double saldo;

    public Aplikasi() {
        transaksiTerbaru = new Queue<>();
        pengeluaranPerKategori = new HashMap<>();  // Instansiasi dengan HashMap
        semuaTransaksi = new LinkedList<>();
        saldo = 0.0;
    }

    // Menambahkan transaksi
    public void tambahTransaksi(String deskripsi, double jumlah, String kategori) {
        Transaksi transaksiBaru = new Transaksi(deskripsi, jumlah, kategori);
        if (transaksiTerbaru.size() >= 50) {
            transaksiTerbaru.dequeue(); // Menghapus transaksi paling lama
        }
        transaksiTerbaru.enqueue(transaksiBaru);
        semuaTransaksi.add(transaksiBaru);

        if (kategori.equalsIgnoreCase("Pemasukan")) {
            saldo += jumlah;
        } else if (kategori.equalsIgnoreCase("Pengeluaran")) {
            saldo -= jumlah;
            Double totalPengeluaran = pengeluaranPerKategori.get(kategori);
            if (totalPengeluaran == null) {
                pengeluaranPerKategori.put(kategori, jumlah);
            } else {
                pengeluaranPerKategori.put(kategori, totalPengeluaran + jumlah);
            }
        }
    }

    // Menampilkan pengeluaran per kategori dengan keySet()
    public void tampilkanPengeluaranPerKategori() {
        DecimalFormat formatPengeluaran = new DecimalFormat("#,###");
        System.out.println("\n+----------------------------+---------------------+");
        System.out.println("| Kategori                  | Pengeluaran         |");
        System.out.println("+----------------------------+---------------------+");

        // Mendapatkan semua key dari Map pengeluaranPerKategori
        // Menggunakan keySet() tanpa perlu mengonversi ke LinkedList
        for (String kategori : pengeluaranPerKategori.keySet()) {
            double totalPengeluaran = pengeluaranPerKategori.get(kategori);
            System.out.printf("| %-26s | %-19s |\n", kategori, formatPengeluaran.format(totalPengeluaran));
        }

        System.out.println("+----------------------------+---------------------+");
    }

    // Menampilkan transaksi terbaru
    public void tampilkanTransaksiTerbaru() {
        System.out.println("\n+---------------------------+---------------------+-------------------+");
        System.out.println("| Deskripsi                | Jumlah              | Kategori          |");
        System.out.println("+---------------------------+---------------------+-------------------+");

        // Menggunakan for-each karena Queue sudah mengimplementasikan Iterable
        for (Transaksi transaksi : transaksiTerbaru) {
            System.out.printf("| %-25s | %-19s | %-17s |\n", transaksi.getDeskripsi(),
                              new DecimalFormat("#,###").format(transaksi.getJumlah()), transaksi.getKategori());
        }

        System.out.println("+---------------------------+---------------------+-------------------+");
    }

    // Menampilkan saldo saat ini
    public void tampilkanSaldo() {
        DecimalFormat formatSaldo = new DecimalFormat("#,###");
        System.out.println("\nSaldo saat ini: " + formatSaldo.format(saldo));
    }

    // Menjalankan aplikasi
    public void jalankanAplikasi() {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n---- Aplikasi Keuangan Pribadi ----");
            System.out.println("1. Tambah Pemasukan");
            System.out.println("2. Tambah Pengeluaran");
            System.out.println("3. Tampilkan Semua transaksi");
            System.out.println("4. Tampilkan Transaksi terbaru");
            System.out.println("5. Tampilkan Saldo Saat Ini");
            System.out.println("6. Keluar");
            System.out.print("Masukkan pilihan Anda: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan deskripsi pemasukan: ");
                    String deskripsiPemasukan = scanner.nextLine();
                    System.out.print("Masukkan jumlah pemasukan: ");
                    double jumlahPemasukan = scanner.nextDouble();
                    scanner.nextLine();
                    tambahTransaksi(deskripsiPemasukan, jumlahPemasukan, "Pemasukan");
                    System.out.println("Pemasukan berhasil ditambahkan!");
                    break;

                case 2:
                    System.out.print("Masukkan deskripsi pengeluaran: ");
                    String deskripsiPengeluaran = scanner.nextLine();
                    System.out.print("Masukkan jumlah pengeluaran: ");
                    double jumlahPengeluaran = scanner.nextDouble();
                    scanner.nextLine();
                    tambahTransaksi(deskripsiPengeluaran, jumlahPengeluaran, "Pengeluaran");
                    System.out.println("Pengeluaran berhasil ditambahkan!");
                    break;

                case 3:
                    tampilkanTransaksiTerbaru();
                    break;
                case 4:
                    tampilkanPengeluaranPerKategori();
                    break;
                case 5:
                    tampilkanSaldo();
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 6);
        scanner.close();
    }

    public static void main(String[] args) {
        Aplikasi app = new Aplikasi();
        app.jalankanAplikasi();
    }
}
