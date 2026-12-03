package ui;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

import dao.PelangganDAO;
import model.PaketCuci;
import model.WasherItem;

public class AntreanPanel extends JPanel {

    // =========================
    // COMPONENTS regristration, queue, history
    // =========================

  public final JTextField nama = new JTextField();
  public final JTextField plat = new JTextField();

    public final JComboBox<String> layanan = new JComboBox<>(
    new String[] {
            "Cuci Reguler",
            "Cuci Hydraulic",
            "Nano Coating"
        }
    );

    public final JComboBox<String> material = new JComboBox<>(
        new String[] {
            "Standar",
            "Premium"
        }
    );

    public final JComboBox<WasherItem> washer = new JComboBox<>();


    public final JLabel estimasi = new JLabel("± 30 menit");
    public final JLabel biaya = new JLabel("Rp 50.000");
    public final JLabel detail = new JLabel(
        "Sampo Cuci Standar, Semir Ban Reguler"
    );

    public final DefaultTableModel model = UiComponents.model(
        "No.",
        "ID",
        "Pelanggan",
        "No. Polisi",
        "Layanan",
        "Material",
        "Washer/Teknisi",
        "Estimasi",
        "Biaya",
        "Status"
    );

    public final JTable table = UiComponents.table(model);

    public final JButton add = UiComponents.primary("Tambah ke Antrean");
    public final JButton update = UiComponents.warning("Update Data");
    public final JButton delete = UiComponents.danger("Hapus Data");
    public final JButton reset = UiComponents.secondary("Bersihkan Form");

    
    public final JButton start = UiComponents.warning(
        "1. Proses Cuci Antrean Terdepan (FIFO)"
    );

    public final JButton finish = UiComponents.success(
        "2. Bayar & Selesaikan Cucian"
    );


    // =========================
    // CONSTRUCTOR
    // =========================

    public AntreanPanel() {

        setLayout(new BorderLayout(0, 15));
        setOpaque(false);
        setBorder(new EmptyBorder(16, 0, 0, 0));

        // FORM PANEL
        JPanel form = UiComponents.whitePanel();

        form.setLayout(new BorderLayout(12, 12));
        form.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel title = new JLabel(
            "Registrasi & Kelola Data Kendaraan"
        );

        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(UiComponents.TEXT);

        // FORM FIELDS
        JPanel fields = new JPanel(
            new GridLayout(2, 4, 12, 10)
        );

        fields.setOpaque(false);

        //componen regristrasi
        addField(fields, "Nama pelanggan", nama);
        addField(fields, "Nomor polisi", plat);
        addField(fields, "Jenis layanan", layanan);
        addField(fields, "Pilihan material", material);
        addField(fields, "Washer/Teknisi", washer);

        JPanel e = info(
            "Estimasi pengerjaan",
            estimasi,
            UiComponents.BLUE
        );

        JPanel b = info(
            "Estimasi biaya layanan",
            biaya,
            UiComponents.GREEN
        );

        fields.add(e);
        fields.add(b);
        fields.add(new JLabel(""));

        // MATERIAL INFORMATION
        JPanel materialBar = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 6)
        );

        materialBar.setBackground(new Color(238, 244, 252));

        materialBar.setBorder(
            BorderFactory.createLineBorder(
                new Color(210, 224, 245)
            )
        );

        JLabel mt = new JLabel("Material yang digunakan:");

        mt.setFont(new Font("SansSerif", Font.BOLD, 11));
        mt.setForeground(UiComponents.NAVY);

        detail.setFont(new Font("SansSerif", Font.PLAIN, 12));
        detail.setForeground(UiComponents.TEXT);

        materialBar.add(mt);
        materialBar.add(detail);

        // FORM ACTION BUTTONS
        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        actions.setOpaque(false);

        actions.add(reset);
        actions.add(delete);
        actions.add(update);
        actions.add(add);

        JPanel bottom = new JPanel(
            new BorderLayout(0, 10)
        );

        bottom.setOpaque(false);

        bottom.add(materialBar, BorderLayout.NORTH);
        bottom.add(actions, BorderLayout.SOUTH);

        form.add(title, BorderLayout.NORTH);
        form.add(fields, BorderLayout.CENTER);
        form.add(bottom, BorderLayout.SOUTH);


        // =========================
        // TABLE PANEL
        // =========================

        JPanel tablePanel = UiComponents.whitePanel();

        tablePanel.setLayout(new BorderLayout(0, 10));
        tablePanel.setBorder(
            new EmptyBorder(14, 18, 14, 18)
        );

        JLabel qTitle = new JLabel(
            "Antrean Aktif (Klik baris tabel untuk Edit / Hapus)"
        );

        qTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        qTitle.setForeground(UiComponents.TEXT);

        JPanel qa = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        qa.setOpaque(false);

        qa.add(start);
        qa.add(finish);

        JPanel head = new JPanel(new BorderLayout());

        head.setOpaque(false);

        head.add(qTitle, BorderLayout.WEST);
        head.add(qa, BorderLayout.EAST);

        tablePanel.add(head, BorderLayout.NORTH);
        tablePanel.add(
            new JScrollPane(table),
            BorderLayout.CENTER
        );

        add(form, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);


        // =========================
        // TABLE COLUMN SETTINGS
        // =========================

        int[] widths = {
            40, 45, 145, 95, 115,
            75, 135, 85, 95, 90
        };

        for (int i = 0; i < widths.length; i++) {

            TableColumn c = table.getColumnModel().getColumn(i);

            c.setPreferredWidth(widths[i]);

            if (
                i == 0 ||
                i == 1 ||
                i == 3 ||
                i == 5 ||
                i == 9
            ) {

                DefaultTableCellRenderer r =
                    new DefaultTableCellRenderer();

                r.setHorizontalAlignment(
                    SwingConstants.CENTER
                );

                c.setCellRenderer(r);
            }
        }

        table.getColumnModel()
            .getColumn(0)
            .setMaxWidth(50);

        table.getColumnModel()
            .getColumn(1)
            .setMaxWidth(55);
    }


    // =========================
    // FORM COMPONENT METHODS
    // =========================

    private void addField(
        JPanel p,
        String title,
        JComponent c
    ) {

        JPanel cell = new JPanel(
            new BorderLayout(0, 5)
        );

        cell.setOpaque(false);

        cell.add(
            UiComponents.label(title),
            BorderLayout.NORTH
        );

        UiComponents.styleInput(c);

        cell.add(c, BorderLayout.CENTER);

        p.add(cell);
    }


    private JPanel info(
        String title,
        JLabel value,
        Color color
    ) {

        JPanel p = new JPanel(
            new BorderLayout(0, 4)
        );

        p.setOpaque(false);

        p.add(
            UiComponents.label(title),
            BorderLayout.NORTH
        );

        value.setFont(
            new Font("SansSerif", Font.BOLD, 15)
        );

        value.setForeground(color);

        p.add(value, BorderLayout.CENTER);

        return p;
    }

    // =========================
    // WASHER METHODS
    // =========================

    public void setWashers(
        java.util.List<WasherItem> list
    ) {

        washer.removeAllItems();

        for (WasherItem w : list) {
            washer.addItem(w);
        }
    }

    // =========================
    // ESTIMATION METHODS
    // =========================

    public void setEstimate(PaketCuci p) {

        estimasi.setText(
            "± " + p.hitungEstimasiMenit() + " menit"
        );

        biaya.setText(
            String.format(
                "Rp %,.0f",
                p.hitungEstimasiBiaya()
            )
        );

        detail.setText(p.getDetailMaterial());
    }

    // =========================
    // TABLE DATA METHODS
    // =========================

    public void setRows(
        java.util.List<PaketCuci> list
    ) {

        model.setRowCount(0);

        int n = 1;

        for (PaketCuci p : list) {

            model.addRow(
                new Object[] {
                    n++,
                    p.getId(),
                    p.getNamaPelanggan(),
                    p.getNomorPolisi(),
                    p.getNamaLayanan(),
                    p.getTipeMaterial(),
                    p.getNamaWasher(),
                    p.hitungEstimasiMenit() + " menit",

                    String.format(
                        "Rp %,.0f",
                        p.hitungEstimasiBiaya()
                    ),

                    p.getStatus()
                }
            );
        }
    }

    // =========================
    // RESET FORM
    // =========================

    public void resetForm() {

        nama.setText("");
        plat.setText("");

        layanan.setSelectedIndex(0);
        material.setSelectedIndex(0);

        if (washer.getItemCount() > 0) {
            washer.setSelectedIndex(0);
        }

        table.clearSelection();

        nama.requestFocus();
    }


    // =========================
    // TABLE SELECTION METHODS
    // =========================

    public PaketCuci selectedAsPackage() {

        int r = table.getSelectedRow();

        if (r < 0) {
            return null;
        }

        String service = model.getValueAt(r, 4).toString();
        String mat = model.getValueAt(r, 5).toString();
        String st = model.getValueAt(r, 9).toString();

        String washerName = model.getValueAt(r, 6).toString();

        int wid = 0;

        for (int i = 0; i < washer.getItemCount(); i++) {

            if (
                washer.getItemAt(i)
                    .getNama()
                    .equals(washerName)
            ) {

                wid = washer.getItemAt(i).getId();
            }
        }

        PaketCuci p = PelangganDAO.create(
            service,
            model.getValueAt(r, 2).toString(),
            model.getValueAt(r, 3).toString(),
            mat,
            wid,
            st
        );

        p.setId(
            Integer.parseInt(
                model.getValueAt(r, 1).toString()
            )
        );

        return p;
    }


    public void fillFromSelection() {

        int r = table.getSelectedRow();

        if (r < 0) {
            return;
        }

        nama.setText(model.getValueAt(r, 2).toString());
        plat.setText(model.getValueAt(r, 3).toString());

        layanan.setSelectedItem(
            model.getValueAt(r, 4).toString()
        );

        material.setSelectedItem(
            model.getValueAt(r, 5).toString()
        );

        String wn = model.getValueAt(r, 6).toString();

        for (int i = 0; i < washer.getItemCount(); i++) {

            if (
                washer.getItemAt(i)
                    .getNama()
                    .equals(wn)
            ) {

                washer.setSelectedIndex(i);
                break;
            }
        }
    }

    public int selectedId() {

        int r = table.getSelectedRow();

        return r < 0
            ? -1
            : Integer.parseInt(
                model.getValueAt(r, 1).toString()
            );
    }

    public String selectedStatus() {

        int r = table.getSelectedRow();

        return r < 0
            ? "MENUNGGU"
            : model.getValueAt(r, 9).toString();
    }

    public DefaultTableModel getModel() {
        return model;
    }
}
