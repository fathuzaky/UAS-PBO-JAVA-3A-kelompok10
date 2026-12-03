package ui;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

import model.PaketCuci;

public class RiwayatPanel extends JPanel {

    // =========================
    // COMPONENTS
    // =========================

    public final JTextField search = new JTextField(16);

    public final DefaultTableModel model = UiComponents.model(
        "ID",
        "Pelanggan",
        "No. Polisi",
        "Layanan",
        "Material",
        "Washer/Teknisi",
        "Biaya",
        "Pembayaran",
        "Status",
        "Tanggal"
    );

    public final JTable table = UiComponents.table(model);

    public final JButton receipt = UiComponents.primary("Lihat Struk");

    public final JButton refresh = UiComponents.secondary("Muat Ulang");


    // =========================
    // CONSTRUCTOR
    // =========================

    public RiwayatPanel() {

        setLayout(new BorderLayout(0, 14));
        setOpaque(false);

        setBorder(
            new EmptyBorder(22, 0, 0, 0)
        );


        // =========================
        // MAIN PANEL
        // =========================

        JPanel p = UiComponents.whitePanel();

        p.setLayout(
            new BorderLayout(0, 12)
        );

        p.setBorder(
            new EmptyBorder(18, 18, 18, 18)
        );


        // =========================
        // HEADER TITLE
        // =========================

        JLabel title = new JLabel(
            "Riwayat Layanan Pelanggan"
        );

        title.setFont(
            new Font("SansSerif", Font.BOLD, 17)
        );

        title.setForeground(UiComponents.TEXT);


        // =========================
        // HEADER ACTIONS
        // =========================

        JPanel right = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        right.setOpaque(false);

        right.add(
            UiComponents.label("Cari Nama / Plat:")
        );

        UiComponents.styleInput(search);

        search.setPreferredSize(
            new Dimension(180, 34)
        );

        right.add(search);
        right.add(receipt);
        right.add(refresh);


        // =========================
        // HEADER PANEL
        // =========================

        JPanel head = new JPanel(
            new BorderLayout()
        );

        head.setOpaque(false);

        head.add(title, BorderLayout.WEST);
        head.add(right, BorderLayout.EAST);


        // =========================
        // TABLE PANEL
        // =========================

        p.add(head, BorderLayout.NORTH);

        p.add(
            new JScrollPane(table),
            BorderLayout.CENTER
        );

        add(p, BorderLayout.CENTER);


        // =========================
        // TABLE COLUMN SETTINGS
        // =========================

        int[] widths = {
            45, 125, 90, 105, 75,
            115, 90, 110, 80, 165
        };

        for (int i = 0; i < widths.length; i++) {

            TableColumn c = table
                .getColumnModel()
                .getColumn(i);

            c.setPreferredWidth(widths[i]);

            if (
                i == 0 ||
                i == 2 ||
                i == 4 ||
                i == 8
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
            .setMaxWidth(55);
    }


    // =========================
    // SET TABLE DATA
    // =========================

    public void setRows(
        java.util.List<PaketCuci> list
    ) {

        model.setRowCount(0);

        for (PaketCuci p : list) {

            model.addRow(
                new Object[] {

                    p.getId(),

                    p.getNamaPelanggan(),

                    p.getNomorPolisi(),

                    p.getNamaLayanan(),

                    p.getTipeMaterial(),

                    p.getNamaWasher(),

                    String.format(
                        "Rp %,.0f",
                        p.hitungEstimasiBiaya()
                    ),

                    p.getMetodePembayaran() == null ||
                    p.getMetodePembayaran().isEmpty()
                        ? "-"
                        : p.getMetodePembayaran(),

                    p.getStatus(),

                    p.getTanggalDaftar()
                }
            );
        }
    }


    // =========================
    // GET SELECTED ID
    // =========================

    public int selectedId() {

        int r = table.getSelectedRow();

        return r < 0
            ? -1
            : Integer.parseInt(
                model.getValueAt(r, 0).toString()
            );
    }
}
