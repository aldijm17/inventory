package view;
import controller.InventoryController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmInventory extends JFrame {

    private InventoryController controller;

    // TextField
    private JTextField txtKodeBarang;
    private JTextField txtNamaBarang;
    private JTextField txtMerk;
    private JTextField txtJumlah;
    private JTextField txtTanggalMasuk;
    private JTextField txtLokasi;
    private JTextField txtHargaBarang;
    private JTextField txtPenanggungJawab;

    // ComboBox
    private JComboBox<String> cmbKategori;
    private JComboBox<String> cmbKondisi;
    private JComboBox<String> cmbSatuan;

    // TextArea
    private JTextArea txtKeterangan;

    // Table
    private JTable tblInventory;

    // Button
    private JButton btnInsert;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnReset;
    private JButton btnExit;

    public FrmInventory() {

        initComponents();

        controller = new InventoryController(this);

        controller.tampilData();
        controller.bersihkanForm();

    }

    private void initComponents() {

        setTitle("Inventory Barang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,650);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblKode = new JLabel("Kode Barang");
        lblKode.setBounds(20,20,120,25);
        panel.add(lblKode);

        txtKodeBarang = new JTextField();
        txtKodeBarang.setBounds(150,20,180,25);
        panel.add(txtKodeBarang);

        JLabel lblNama = new JLabel("Nama Barang");
        lblNama.setBounds(20,60,120,25);
        panel.add(lblNama);

        txtNamaBarang = new JTextField();
        txtNamaBarang.setBounds(150,60,180,25);
        panel.add(txtNamaBarang);

        JLabel lblKategori = new JLabel("Kategori");
        lblKategori.setBounds(20,100,120,25);
        panel.add(lblKategori);

        cmbKategori = new JComboBox<>();

        cmbKategori.addItem("Elektronik");
        cmbKategori.addItem("Furniture");
        cmbKategori.addItem("ATK");
        cmbKategori.addItem("Peralatan");
        cmbKategori.addItem("Lainnya");

        cmbKategori.setBounds(150,100,180,25);

        panel.add(cmbKategori);

        JLabel lblMerk = new JLabel("Merk");
        lblMerk.setBounds(20,140,120,25);
        panel.add(lblMerk);

        txtMerk = new JTextField();
        txtMerk.setBounds(150,140,180,25);
        panel.add(txtMerk);

        JLabel lblJumlah = new JLabel("Jumlah");
        lblJumlah.setBounds(20,180,120,25);
        panel.add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(150,180,180,25);
        panel.add(txtJumlah);

        JLabel lblTanggal = new JLabel("Tanggal Masuk");
        lblTanggal.setBounds(20,220,120,25);
        panel.add(lblTanggal);

        txtTanggalMasuk = new JTextField();
        txtTanggalMasuk.setBounds(150,220,180,25);
        panel.add(txtTanggalMasuk);

        JLabel lblLokasi = new JLabel("Lokasi");
        lblLokasi.setBounds(20,260,120,25);
        panel.add(lblLokasi);

        txtLokasi = new JTextField();
        txtLokasi.setBounds(150,260,180,25);
        panel.add(txtLokasi);

        JLabel lblHarga = new JLabel("Harga");
        lblHarga.setBounds(400,20,120,25);
        panel.add(lblHarga);

        txtHargaBarang = new JTextField();
        txtHargaBarang.setBounds(520,20,180,25);
        panel.add(txtHargaBarang);

        JLabel lblKondisi = new JLabel("Kondisi");
        lblKondisi.setBounds(400,60,120,25);
        panel.add(lblKondisi);

        cmbKondisi = new JComboBox<>();

        cmbKondisi.addItem("Baik");
        cmbKondisi.addItem("Rusak Ringan");
        cmbKondisi.addItem("Rusak Berat");

        cmbKondisi.setBounds(520,60,180,25);

        panel.add(cmbKondisi);

        JLabel lblSatuan = new JLabel("Satuan");
        lblSatuan.setBounds(400,100,120,25);
        panel.add(lblSatuan);

        cmbSatuan = new JComboBox<>();

        cmbSatuan.addItem("Unit");
        cmbSatuan.addItem("Buah");
        cmbSatuan.addItem("Pack");
        cmbSatuan.addItem("Box");

        cmbSatuan.setBounds(520,100,180,25);

        panel.add(cmbSatuan);

        JLabel lblPJ = new JLabel("Penanggung Jawab");
        lblPJ.setBounds(400,140,120,25);
        panel.add(lblPJ);

        txtPenanggungJawab = new JTextField();
        txtPenanggungJawab.setBounds(520,140,180,25);
        panel.add(txtPenanggungJawab);

        JLabel lblKet = new JLabel("Keterangan");
        lblKet.setBounds(400,180,120,25);
        panel.add(lblKet);

        txtKeterangan = new JTextArea();

        JScrollPane spArea = new JScrollPane(txtKeterangan);

        spArea.setBounds(520,180,250,80);

        panel.add(spArea);

        btnInsert = new JButton("Insert");
        btnInsert.setBounds(20,320,100,30);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(130,320,100,30);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(240,320,100,30);

        btnReset = new JButton("Reset");
        btnReset.setBounds(350,320,100,30);

        btnExit = new JButton("Exit");
        btnExit.setBounds(460,320,100,30);

        panel.add(btnInsert);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnReset);
        panel.add(btnExit);

        tblInventory = new JTable();

        tblInventory.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "Kode",
                    "Tanggal",
                    "Nama",
                    "Merk",
                    "Jumlah",
                    "Lokasi",
                    "Kondisi",
                    "Kategori"
                }
        ));

        JScrollPane spTable = new JScrollPane(tblInventory);

        spTable.setBounds(20,380,820,200);

        panel.add(spTable);

        add(panel);

        // Event Button

        btnInsert.addActionListener(e -> controller.simpanData());

        btnUpdate.addActionListener(e -> controller.updateData());

        btnDelete.addActionListener(e -> controller.hapusData());

        btnReset.addActionListener(e -> controller.bersihkanForm());

        btnExit.addActionListener(e -> dispose());

        tblInventory.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tblInventory.getSelectedRow() != -1) {

                controller.isiForm(tblInventory.getSelectedRow());

            }

        });

    }

    //=========================
    // GETTER
    //=========================

    public JTextField getTxtKodeBarang() { return txtKodeBarang; }

    public JTextField getTxtNamaBarang() { return txtNamaBarang; }

    public JTextField getTxtMerk() { return txtMerk; }

    public JTextField getTxtJumlah() { return txtJumlah; }

    public JTextField getTxtTanggalMasuk() { return txtTanggalMasuk; }

    public JTextField getTxtLokasi() { return txtLokasi; }

    public JTextField getTxtHargaBarang() { return txtHargaBarang; }

    public JTextField getTxtPenanggungJawab() { return txtPenanggungJawab; }

    public JTextArea getTxtKeterangan() { return txtKeterangan; }

    public JComboBox<String> getCmbKategori() { return cmbKategori; }

    public JComboBox<String> getCmbKondisi() { return cmbKondisi; }

    public JComboBox<String> getCmbSatuan() { return cmbSatuan; }

    public JTable getTblInventory() { return tblInventory; }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new FrmInventory().setVisible(true);

        });

    }

}