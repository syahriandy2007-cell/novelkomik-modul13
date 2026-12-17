// Nama: syahriandy | NPM: 2517053008
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {
    private final TokoBuku toko = new TokoBuku("data_buku13.dat");
    private final ListView<Buku> list = new ListView<>();
    private final TextField cari = new TextField();
    private final Label status = new Label();
    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        try { toko.muat(); } catch (Exception e) { status.setText("Gagal memuat: " + e.getMessage()); }
        toko.isiContoh();
        stage.setTitle("NovelKomik");
        stage.setMinWidth(760);
        stage.setMinHeight(480);
        stage.setScene(sceneLogin());
        stage.centerOnScreen();
        stage.show();
    }

    private Scene sceneLogin() {
        TextField user = new TextField();
        user.setPromptText("Username");
        PasswordField pass = new PasswordField();
        pass.setPromptText("Password (admin123)");
        Button masuk = new Button("Masuk");
        Label pesan = new Label();
        masuk.setOnAction(e -> {
            if (user.getText().equals("admin") && pass.getText().equals("admin123")) {
                stage.setScene(new Scene(dashboard(), 760, 480));
            } else {
                pesan.setText("Username atau password salah.");
            }
        });
        pass.setOnAction(e -> masuk.fire());
        VBox root = new VBox(10, new Label("Login NovelKomik (username: admin)"), user, pass, masuk, pesan);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40, 220, 40, 220));
        return new Scene(root, 760, 480);
    }

    private BorderPane dashboard() {
        if (list.getParent() instanceof BorderPane lama) lama.setCenter(null);
        if (cari.getParent() instanceof HBox lamaAtas) lamaAtas.getChildren().remove(cari);
        if (status.getParent() instanceof BorderPane bawah) bawah.setBottom(null);
        cari.clear();
        ComboBox<String> jenis = new ComboBox<>(FXCollections.observableArrayList("Novel", "Komik"));
        jenis.setValue("Novel");
        TextField judul = new TextField(), penulis = new TextField(),
                harga = new TextField(), angka = new TextField();
        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.addRow(0, new Label("Jenis"), jenis);
        form.addRow(1, new Label("Judul"), judul);
        form.addRow(2, new Label("Penulis"), penulis);
        form.addRow(3, new Label("Harga"), harga);
        form.addRow(4, new Label("Halaman/Volume"), angka);
        Button tambah = new Button("Tambah");
        tambah.setOnAction(e -> {
            try {
                double h = Double.parseDouble(harga.getText().trim());
                int a = Integer.parseInt(angka.getText().trim());
                toko.tambah(jenis.getValue().equals("Novel")
                        ? new Novel(judul.getText(), penulis.getText(), h, a)
                        : new Komik(judul.getText(), penulis.getText(), h, a));
                toko.simpan();
                tampilkan();
                status.setText("Buku ditambahkan.");
            } catch (NumberFormatException ex) {
                status.setText("Harga dan halaman/volume harus angka.");
            } catch (Exception ex) {
                status.setText(ex.getMessage());
            }
        });
        // MouseEvent: efek hover dan klik ganda
        tambah.setOnMouseEntered(e -> tambah.setStyle("-fx-background-color: #90caf9;"));
        tambah.setOnMouseExited(e -> tambah.setStyle(""));
        list.setOnMouseClicked(e -> {
            Buku b = list.getSelectionModel().getSelectedItem();
            if (e.getClickCount() == 2 && b != null) status.setText("Detail: " + b);
        });
        // KeyEvent: pencarian langsung dan tombol ESC
        cari.setPromptText("Cari judul (ESC untuk hapus)");
        cari.setOnKeyReleased(e -> tampilkan());
        cari.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) { cari.clear(); tampilkan(); }
        });
        Button keluar = new Button("Logout");
        keluar.setOnAction(e -> stage.setScene(sceneLogin()));
        HBox atas = new HBox(10, new Label("Dashboard NovelKomik"), cari, keluar);
        atas.setAlignment(Pos.CENTER_LEFT);
        BorderPane root = new BorderPane(list);
        root.setTop(atas);
        root.setLeft(new VBox(10, form, tambah));
        root.setBottom(status);
        root.setPadding(new Insets(12));
        BorderPane.setMargin(list, new Insets(8));
        tampilkan();
        return root;
    }

    private void tampilkan() {
        String kunci = cari.getText().toLowerCase();
        list.getItems().setAll(toko.getDaftar().stream()
                .filter(b -> b.getJudul().toLowerCase().contains(kunci)).toList());
    }

    public static void main(String[] args) { launch(args); }
}
