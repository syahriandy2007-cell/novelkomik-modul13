// Nama: syahriandy | NPM: 2517053008
import java.io.Serializable;

/** Data dasar sebuah buku beserta aturan validasinya. */
public class Buku implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final double HARGA_MINIMAL = 1000;
    private final String judul;
    private final String penulis;
    private double harga;
    private String keterangan = "-";

    /**
     * @param judul   judul buku
     * @param penulis nama penulis
     * @param harga   harga dalam rupiah
     * @throws IllegalArgumentException jika data tidak valid
     */
    public Buku(String judul, String penulis, double harga) {
        this.judul = wajib(judul, "Judul");
        this.penulis = wajib(penulis, "Penulis");
        setHarga(harga);
    }
    private static String wajib(String nilai, String nama) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(nama + " tidak boleh kosong.");
        }
        return nilai.trim();
    }
    /**
     * @param harga harga baru
     * @throws IllegalArgumentException jika harga di bawah batas minimal
     */
    public final void setHarga(double harga) {
        if (!Double.isFinite(harga) || harga < HARGA_MINIMAL) {
            throw new IllegalArgumentException("Harga minimal Rp1000.");
        }
        this.harga = harga;
    }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    public String getKeterangan() { return keterangan; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public double getHarga() { return harga; }
    @Override
    public String toString() {
        return String.format("%s | %s | Rp%.0f", judul, penulis, harga);
    }
}
