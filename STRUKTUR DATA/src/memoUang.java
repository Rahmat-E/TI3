import java.text.DecimalFormat;
import java.util.*;
// import java.LinkedList;
public class memoUang {
    private Queue<Transaksi> transaksiTerbaru;
    private Map<String, Double> pengeluaranPerKategori;
    private LinkedList<Transaksi> semuaTransaksi;

    private double saldo;

    public memoUang() {
        transaksiTerbaru = new LinkedList<>();
        pengeluaranPerKategori = new HashMap<>();
        semuaTransaksi = new LinkedList<>();
        saldo = 0.0;
    }
    
    public void tambahTransaksi(String deskripsi, double jumlah, String kategori) {
        Transaksi transaksiBaru = new Transaksi(deskripsi, jumlah, kategori);
        if (transaksiTerbaru.size() >= 50) { 
            transaksiTerbaru.poll();
        }        
        transaksiTerbaru.offer(transaksiBaru);
        semuaTransaksi.add(transaksiBaru);

        pengeluaranPerKategori.put(kategori, pengeluaranPerKategori.getOrDefault(kategori, 0.0) + jumlah);
        if (kategori.equalsIgnoreCase("Pemasukan")) {
            saldo += jumlah;
        } else if (kategori.equalsIgnoreCase("Pengeluaran")) {
            saldo -= jumlah;
        }
    }

    public void tampilkanTransaksiTerbaru() {
        DecimalFormat formatJumlah = new DecimalFormat("#,###.##"); // Format angka dengan pemisah ribuan
        System.out.println("Transaksi Terbaru:");
        for (Transaksi t : transaksiTerbaru) {
            System.out.println("Deskripsi: " + t.deskripsi + ", Jumlah: " + formatJumlah.format(t.jumlah) + ", Kategori: " + t.kategori);
        }
    }

    public void tampilkanPengeluaranPerKategori() {
        DecimalFormat formatPengeluaran = new DecimalFormat("#,###.##");
        System.out.println("Pengeluaran per Kategori:");
        for (Map.Entry<String, Double> entry : pengeluaranPerKategori.entrySet()) {
            System.out.println(entry.getKey() + ": " + formatPengeluaran.format(entry.getValue()));
        }
    }

    public void tampilkanSemuaTransaksi() {
        System.out.println("Semua Transaksi:");
        for (Transaksi t : semuaTransaksi) {
            System.out.println(t);
        }
    }

    public double hitungTotalPengeluaran() {
        double totalPengeluaran = 0;
        for (Transaksi t : semuaTransaksi) {
            if (t.kategori.equalsIgnoreCase("Pengeluaran")) {
                totalPengeluaran += t.jumlah;
            }
        }
        return totalPengeluaran;
    }

    public void tampilkanSaldo() {  
        DecimalFormat formatSaldo = new DecimalFormat("#,###.##");  
        System.out.println("Saldo Saat Ini: " + formatSaldo.format(saldo));
    }

    public void hapusTransaksi(String deskripsi) {
        Iterator<Transaksi> iterator = semuaTransaksi.iterator();
        while (iterator.hasNext()) {
            Transaksi t = iterator.next();
            if (t.deskripsi.equalsIgnoreCase(deskripsi)) {
                iterator.remove();
                pengeluaranPerKategori.put(t.kategori, pengeluaranPerKategori.get(t.kategori) - t.jumlah);
                if (t.kategori.equalsIgnoreCase("Pemasukan")) {
                    saldo -= t.jumlah;
                } else if (t.kategori.equalsIgnoreCase("Pengeluaran")) {
                    saldo += t.jumlah;
                }
                break;
            }
        }
    }

    public void jalankanAplikasi() {
        Scanner scanner = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\n---- Aplikasi Keuangan Pribadi ----");
            System.out.println("1. Tambah Pemasukan");
            System.out.println("2. Tambah Pengeluaran");
            System.out.println("3. Tampilkan Transaksi Terbaru");
            System.out.println("4. Tampilkan Pengeluaran per Kategori");
            System.out.println("5. Tampilkan Semua Transaksi");
            System.out.println("6. Tampilkan Total Pengeluaran");
            System.out.println("7. Tampilkan Saldo Saat Ini");
            System.out.println("8. Hapus Transaksi");
            System.out.println("9. Keluar");
            System.out.print("Masukkan pilihan Anda: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); 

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
                    tampilkanSemuaTransaksi();
                    break;

                case 6: 
                    System.out.println("Total Pengeluaran: " + hitungTotalPengeluaran());
                    break;

                case 7: 
                    tampilkanSaldo();
                    break;

                case 8:
                    System.out.print("Masukkan deskripsi transaksi yang ingin dihapus: ");
                    String deskripsiHapus = scanner.nextLine();
                    hapusTransaksi(deskripsiHapus);
                    System.out.println("Transaksi telah dihapus jika ada.");
                    break;

                case 9:
                    System.out.println("Keluar dari aplikasi...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 9);
        scanner.close();
    }

    public static void main(String[] args) {
        memoUang app = new memoUang();
        app.jalankanAplikasi();
    }
}
