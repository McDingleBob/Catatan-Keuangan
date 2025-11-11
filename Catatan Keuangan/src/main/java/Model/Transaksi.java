/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;
import javafx.beans.property.*;

public class Transaksi {
    private final ObjectProperty<LocalDate> tanggal = new SimpleObjectProperty<>();
    private final StringProperty deskripsi = new SimpleStringProperty();
    private final DoubleProperty nominal = new SimpleDoubleProperty();
    private final StringProperty kategori = new SimpleStringProperty(); // Pemasukan/Pengeluaran

    public Transaksi(LocalDate t, String d, double n, String k) {
        tanggal.set(t); deskripsi.set(d); nominal.set(n); kategori.set(k);
    }
    public ObjectProperty<LocalDate> tanggalProperty() { return tanggal; }
    public StringProperty deskripsiProperty() { return deskripsi; }
    public DoubleProperty nominalProperty() { return nominal; }
    public StringProperty kategoriProperty() { return kategori; }

    public LocalDate getTanggal() { return tanggal.get(); }
    public String getDeskripsi() { return deskripsi.get(); }
    public double getNominal() { return nominal.get(); }
    public String getKategori() { return kategori.get(); }

    public void setTanggal(LocalDate v){ tanggal.set(v); }
    public void setDeskripsi(String v){ deskripsi.set(v); }
    public void setNominal(double v){ nominal.set(v); }
    public void setKategori(String v){ kategori.set(v); }
}
