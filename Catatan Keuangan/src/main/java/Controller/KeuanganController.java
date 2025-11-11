package Controller;

import Model.Transaksi;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/** Controller untuk KeuanganView.fxml */
public class KeuanganController implements Initializable {

    @FXML private DatePicker dpTanggal;
    @FXML private TextField tfDeskripsi;
    @FXML private TextField tfNominal;
    @FXML private ComboBox<String> cbKategori;

    @FXML private TableView<Transaksi> tableTransaksi;
    @FXML private TableColumn<Transaksi, LocalDate> colTanggal;
    @FXML private TableColumn<Transaksi, String>    colDeskripsi;
    @FXML private TableColumn<Transaksi, Number>    colNominal;
    @FXML private TableColumn<Transaksi, String>    colKategori;

    private final ObservableList<Transaksi> data = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbKategori.setItems(FXCollections.observableArrayList("Pemasukan", "Pengeluaran"));
        cbKategori.getSelectionModel().selectFirst();

        colTanggal.setCellValueFactory(c -> c.getValue().tanggalProperty());
        colDeskripsi.setCellValueFactory(c -> c.getValue().deskripsiProperty());
        colNominal.setCellValueFactory(c -> c.getValue().nominalProperty());
        colKategori.setCellValueFactory(c -> c.getValue().kategoriProperty());

        tableTransaksi.setItems(data);
    }

    @FXML private void onTambah() {
        try {
            Transaksi t = readForm();
            data.add(t);
            tableTransaksi.refresh();
            clearForm();
        } catch (IllegalArgumentException ex) {
            alert("Input tidak valid", ex.getMessage());
        }
    }

    @FXML private void onUpdate() {
        Transaksi sel = tableTransaksi.getSelectionModel().getSelectedItem();
        if (sel == null) { alert("Pilih data dulu", "Tidak ada baris yang dipilih."); return; }
        Transaksi t = readForm();
        sel.setTanggal(t.getTanggal());
        sel.setDeskripsi(t.getDeskripsi());
        sel.setNominal(t.getNominal());
        sel.setKategori(t.getKategori());
        tableTransaksi.refresh();
        clearForm();
    }

    @FXML private void onHapus() {
        Transaksi sel = tableTransaksi.getSelectionModel().getSelectedItem();
        if (sel == null) { alert("Pilih data dulu", "Tidak ada baris yang dipilih."); return; }
        data.remove(sel);
        tableTransaksi.refresh();
        clearForm();
    }

    @FXML private void onClear() { clearForm(); }

    // util
    private Transaksi readForm() {
        LocalDate tgl = dpTanggal.getValue();
        if (tgl == null) throw new IllegalArgumentException("Tanggal wajib diisi");
        String desk = tfDeskripsi.getText() == null ? "" : tfDeskripsi.getText().trim();
        if (desk.isEmpty()) throw new IllegalArgumentException("Deskripsi wajib diisi");
        double nom;
        try { nom = Double.parseDouble(tfNominal.getText().trim()); }
        catch (Exception e) { throw new IllegalArgumentException("Nominal harus angka"); }
        String kat = cbKategori.getValue();
        return new Transaksi(tgl, desk, nom, kat);
    }

    private void clearForm() {
        dpTanggal.setValue(LocalDate.now());
        tfDeskripsi.clear();
        tfNominal.clear();
        cbKategori.getSelectionModel().selectFirst();
        tableTransaksi.getSelectionModel().clearSelection();
    }

    private void alert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
