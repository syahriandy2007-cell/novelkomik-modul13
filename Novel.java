// Nama: syahriandy | NPM: 2517053008
/** Buku berjenis novel. */
public class Novel extends Buku {
    private static final long serialVersionUID = 1L;
    private final int halaman;

    public Novel(String judul, String penulis, double harga, int halaman) {
        super(judul, penulis, harga);
        if (halaman <= 0) throw new IllegalArgumentException("Halaman harus lebih dari 0.");
        this.halaman = halaman;
    }
    @Override
    public String toString() {
        return "[Novel] " + super.toString() + " | " + halaman + " halaman";
    }
}
