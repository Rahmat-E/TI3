package ALL;
import java.text.DecimalFormat;

public class Transaksi {
    private String deskripsi;
    private double jumlah;
    private String kategori;

    // Constructor
    public Transaksi(String deskripsi, double jumlah, String kategori) {
        this.deskripsi = deskripsi;
        this.jumlah = jumlah;
        this.kategori = kategori;
    }

    // Getter untuk deskripsi
    public String getDeskripsi() {
        return deskripsi;
    }

    // Getter untuk jumlah
    public double getJumlah() {
        return jumlah;
    }

    // Getter untuk kategori
    public String getKategori() {
        return kategori;
    }
}
