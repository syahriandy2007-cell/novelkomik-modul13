// Nama: syahriandy | NPM: 2517053008
import java.io.*;
import java.util.*;

/** Koleksi buku dan penyimpanannya ke file. */
public class TokoBuku {
    private final File file;
    private final List<Buku> daftar = new ArrayList<>();

    public TokoBuku(String namaFile) { file = new File(namaFile); }

    /**
     * @param buku buku baru
     * @throws IllegalArgumentException jika judul sudah ada
     */
    public void tambah(Buku buku) {
        for (Buku b : daftar) {
            if (b.getJudul().equalsIgnoreCase(buku.getJudul())) {
                throw new IllegalArgumentException("Judul sudah ada: " + buku.getJudul());
            }
        }
        daftar.add(buku);
    }
    public void hapus(Buku buku) { daftar.remove(buku); }

    /** @return daftar buku yang hanya bisa dibaca */
    public List<Buku> getDaftar() { return Collections.unmodifiableList(daftar); }

    /** @throws IOException jika file gagal ditulis */
    public void simpan() throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(new ArrayList<>(daftar));
        }
    }
    /**
     * @throws IOException            jika file gagal dibaca
     * @throws ClassNotFoundException jika isi file tidak dikenali
     */
    @SuppressWarnings("unchecked")
    public void muat() throws IOException, ClassNotFoundException {
        if (!file.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            List<Buku> hasil = (List<Buku>) in.readObject();
            daftar.clear();
            daftar.addAll(hasil);
        }
    }
    /** Mengisi 5 data contoh jika koleksi masih kosong. */
    public void isiContoh() {
        if (!daftar.isEmpty()) return;
        tambah(new Novel("Laskar Pelangi", "Andrea Hirata", 89000, 529));
        tambah(new Novel("Bumi", "Tere Liye", 95000, 440));
        tambah(new Novel("Cantik Itu Luka", "Eka Kurniawan", 110000, 505));
        tambah(new Komik("Naruto", "Masashi Kishimoto", 40000, 1));
        tambah(new Komik("One Piece", "Eiichiro Oda", 40000, 1));
    }
}
