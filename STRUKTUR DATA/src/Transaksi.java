public class Transaksi {
    String deskripsi;
    double jumlah;
    String kategori;

    // constructor
    public Transaksi(String deskripsi, double jumlah, String kategori) {
        this.deskripsi = deskripsi;
        this.jumlah = jumlah;
        this.kategori = kategori;
    }

    @Override
    public String toString() {
        return "Deskripsi: " + deskripsi + ", Jumlah: " + jumlah + ", Kategori: " + kategori;
    }
}
