// Nama: syahriandy | NPM: 2517053008
/** Buku berjenis komik. */
public class Komik extends Buku {
    private static final long serialVersionUID = 1L;
    private final int volume;

    public Komik(String judul, String penulis, double harga, int volume) {
        super(judul, penulis, harga);
        if (volume <= 0) throw new IllegalArgumentException("Volume harus lebih dari 0.");
        this.volume = volume;
    }
    @Override
    public String toString() {
        return "[Komik] " + super.toString() + " | Vol. " + volume;
    }
}
