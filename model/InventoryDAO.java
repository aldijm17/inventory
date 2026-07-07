package model;

import koneksi.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InventoryDAO {

    Connection conn = Koneksi.getConnection();

    // INSERT DATA
    public void simpan(Inventory inv) {

        try {

            String sql = "INSERT INTO inventory VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, inv.getKodeBarang());
            pst.setString(2, inv.getNamaBarang());
            pst.setString(3, inv.getKategori());
            pst.setString(4, inv.getMerk());
            pst.setInt(5, inv.getJumlah());
            pst.setString(6, inv.getTanggalMasuk());
            pst.setString(7, inv.getLokasi());
            pst.setDouble(8, inv.getHargaBarang());
            pst.setString(9, inv.getKondisi());
            pst.setString(10, inv.getSatuan());
            pst.setString(11, inv.getPenanggungJawab());
            pst.setString(12, inv.getKeterangan());

            pst.executeUpdate();

            System.out.println("Data berhasil disimpan");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // MENAMPILKAN DATA
    public ResultSet tampilData() {

        ResultSet rs = null;

        try {

            String sql = "SELECT * FROM inventory";

            PreparedStatement pst = conn.prepareStatement(sql);

            rs = pst.executeQuery();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return rs;

    }

    // UPDATE DATA
    public void update(Inventory inv) {

        try {

            String sql = "UPDATE inventory SET "
                    + "nama_barang=?,"
                    + "kategori=?,"
                    + "merk=?,"
                    + "jumlah=?,"
                    + "tanggal_masuk=?,"
                    + "lokasi=?,"
                    + "harga_barang=?,"
                    + "kondisi=?,"
                    + "satuan=?,"
                    + "penanggung_jawab=?,"
                    + "keterangan=? "
                    + "WHERE kode_barang=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, inv.getNamaBarang());
            pst.setString(2, inv.getKategori());
            pst.setString(3, inv.getMerk());
            pst.setInt(4, inv.getJumlah());
            pst.setString(5, inv.getTanggalMasuk());
            pst.setString(6, inv.getLokasi());
            pst.setDouble(7, inv.getHargaBarang());
            pst.setString(8, inv.getKondisi());
            pst.setString(9, inv.getSatuan());
            pst.setString(10, inv.getPenanggungJawab());
            pst.setString(11, inv.getKeterangan());
            pst.setString(12, inv.getKodeBarang());

            pst.executeUpdate();

            System.out.println("Data berhasil diupdate");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // HAPUS DATA
    public void hapus(String kodeBarang) {

        try {

            String sql = "DELETE FROM inventory WHERE kode_barang=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, kodeBarang);

            pst.executeUpdate();

            System.out.println("Data berhasil dihapus");

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    // CARI BERDASARKAN KODE BARANG
    public ResultSet cariData(String kodeBarang) {

        ResultSet rs = null;

        try {

            String sql = "SELECT * FROM inventory WHERE kode_barang=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, kodeBarang);

            rs = pst.executeQuery();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        return rs;

    }

}