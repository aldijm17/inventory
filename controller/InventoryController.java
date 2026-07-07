package controller;

import model.Inventory;
import model.InventoryDAO;
import view.FrmInventory;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class InventoryController {

    private FrmInventory form;
    private InventoryDAO dao;

    public InventoryController(FrmInventory form) {
        this.form = form;
        this.dao = new InventoryDAO();
    }

    // Mengosongkan Form
    public void bersihkanForm() {

        form.getTxtKodeBarang().setText("");
        form.getTxtNamaBarang().setText("");
        form.getCmbKategori().setSelectedIndex(0);
        form.getTxtMerk().setText("");
        form.getTxtJumlah().setText("");
        form.getTxtTanggalMasuk().setText("");
        form.getTxtLokasi().setText("");
        form.getTxtHargaBarang().setText("");
        form.getCmbKondisi().setSelectedIndex(0);
        form.getCmbSatuan().setSelectedIndex(0);
        form.getTxtPenanggungJawab().setText("");
        form.getTxtKeterangan().setText("");

        form.getTxtKodeBarang().requestFocus();

    }

    // INSERT
    public void simpanData() {

        if (form.getTxtKodeBarang().getText().trim().isEmpty()
                || form.getTxtNamaBarang().getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(form, "Data belum lengkap!");

            return;

        }

        Inventory inv = new Inventory();

        inv.setKodeBarang(form.getTxtKodeBarang().getText().trim());
        inv.setNamaBarang(form.getTxtNamaBarang().getText().trim());
        inv.setKategori(form.getCmbKategori().getSelectedItem().toString());
        inv.setMerk(form.getTxtMerk().getText().trim());
        inv.setJumlah(Integer.parseInt(form.getTxtJumlah().getText()));
        inv.setTanggalMasuk(form.getTxtTanggalMasuk().getText().trim());
        inv.setLokasi(form.getTxtLokasi().getText().trim());
        inv.setHargaBarang(Double.parseDouble(form.getTxtHargaBarang().getText()));
        inv.setKondisi(form.getCmbKondisi().getSelectedItem().toString());
        inv.setSatuan(form.getCmbSatuan().getSelectedItem().toString());
        inv.setPenanggungJawab(form.getTxtPenanggungJawab().getText().trim());
        inv.setKeterangan(form.getTxtKeterangan().getText().trim());

        dao.simpan(inv);

        JOptionPane.showMessageDialog(form, "Data berhasil disimpan");

        tampilData();
        bersihkanForm();

    }

    // TAMPIL DATA KE TABEL
    public void tampilData() {

        DefaultTableModel model =
                (DefaultTableModel) form.getTblInventory().getModel();

        model.setRowCount(0);

        try {

            ResultSet rs = dao.tampilData();

            while (rs.next()) {

                Object[] data = {

                    rs.getString("kode_barang"),
                    rs.getString("tanggal_masuk"),
                    rs.getString("nama_barang"),
                    rs.getString("merk"),
                    rs.getInt("jumlah"),
                    rs.getString("lokasi"),
                    rs.getString("kondisi"),
                    rs.getString("kategori")

                };

                model.addRow(data);

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // UPDATE
    public void updateData() {

        Inventory inv = new Inventory();

        inv.setKodeBarang(form.getTxtKodeBarang().getText());
        inv.setNamaBarang(form.getTxtNamaBarang().getText());
        inv.setKategori(form.getCmbKategori().getSelectedItem().toString());
        inv.setMerk(form.getTxtMerk().getText());
        inv.setJumlah(Integer.parseInt(form.getTxtJumlah().getText()));
        inv.setTanggalMasuk(form.getTxtTanggalMasuk().getText());
        inv.setLokasi(form.getTxtLokasi().getText());
        inv.setHargaBarang(Double.parseDouble(form.getTxtHargaBarang().getText()));
        inv.setKondisi(form.getCmbKondisi().getSelectedItem().toString());
        inv.setSatuan(form.getCmbSatuan().getSelectedItem().toString());
        inv.setPenanggungJawab(form.getTxtPenanggungJawab().getText());
        inv.setKeterangan(form.getTxtKeterangan().getText());

        dao.update(inv);

        JOptionPane.showMessageDialog(form, "Data berhasil diupdate");

        tampilData();
        bersihkanForm();

    }

    // DELETE
    public void hapusData() {

        String kode = form.getTxtKodeBarang().getText();

        int jawab = JOptionPane.showConfirmDialog(
                form,
                "Hapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (jawab == JOptionPane.YES_OPTION) {

            dao.hapus(kode);

            JOptionPane.showMessageDialog(form, "Data berhasil dihapus");

            tampilData();
            bersihkanForm();

        }

    }

    // MENAMPILKAN DATA KE FORM SAAT BARIS TABEL DIKLIK
    public void isiForm(int row) {

        DefaultTableModel model =
                (DefaultTableModel) form.getTblInventory().getModel();

        String kode = model.getValueAt(row, 0).toString();

        try {

            ResultSet rs = dao.cariData(kode);

            if (rs.next()) {

                form.getTxtKodeBarang().setText(rs.getString("kode_barang"));
                form.getTxtNamaBarang().setText(rs.getString("nama_barang"));
                form.getCmbKategori().setSelectedItem(rs.getString("kategori"));
                form.getTxtMerk().setText(rs.getString("merk"));
                form.getTxtJumlah().setText(rs.getString("jumlah"));
                form.getTxtTanggalMasuk().setText(rs.getString("tanggal_masuk"));
                form.getTxtLokasi().setText(rs.getString("lokasi"));
                form.getTxtHargaBarang().setText(rs.getString("harga_barang"));
                form.getCmbKondisi().setSelectedItem(rs.getString("kondisi"));
                form.getCmbSatuan().setSelectedItem(rs.getString("satuan"));
                form.getTxtPenanggungJawab().setText(rs.getString("penanggung_jawab"));
                form.getTxtKeterangan().setText(rs.getString("keterangan"));

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}