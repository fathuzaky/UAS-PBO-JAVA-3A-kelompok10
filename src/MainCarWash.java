
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import dao.PelangganDAO;
import dao.PembayaranDAO;
import dao.WasherDAO;

import model.PaketCuci;
import model.WasherItem;

import ui.AntreanPanel;
import ui.DashboardPanel;
import ui.PembayaranDialog;
import ui.RiwayatPanel;
import ui.StrukDialog;
import ui.UiComponents;

public class MainCarWash extends JFrame {

    // =========================
    // DATABASE ACCESS OBJECT
    // =========================

    private final PelangganDAO pelangganDAO = new PelangganDAO();
    private final WasherDAO washerDAO = new WasherDAO();
    private final PembayaranDAO pembayaranDAO = new PembayaranDAO();


    // =========================
    // MAIN COMPONENTS
    // =========================

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);

    private final DashboardPanel dashboard;
    private final AntreanPanel antrean = new AntreanPanel();
    private final RiwayatPanel riwayat = new RiwayatPanel();


    // =========================
    // APPLICATION DATA
    // =========================

    private java.util.List<PaketCuci> activeQueue = new ArrayList<>();

    private int selectedId = -1;
    private String selectedStatus = "MENUNGGU";


    // =========================
    // CONSTRUCTOR
    // =========================

    public MainCarWash() {

        setTitle("AquaShine | Car Wash & Auto Detailing");

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setMinimumSize(new Dimension(1150, 760));
        setSize(1280, 830);

        setLocationRelativeTo(null);

        getContentPane().setBackground(UiComponents.BG);
        setLayout(new BorderLayout());

        dashboard = new DashboardPanel(
            () -> showPage("queue")
        );

        add(buildSidebar(), BorderLayout.WEST);
        add(buildMainArea(), BorderLayout.CENTER);

        bindEvents();
        loadInitial();
    }


    // =========================
    // dashboard kiri
    // =========================

    private JPanel buildSidebar() {

        JPanel side = new JPanel();

        side.setPreferredSize(new Dimension(225, 0));
        side.setBackground(UiComponents.NAVY);

        side.setLayout(
            new BoxLayout(side, BoxLayout.Y_AXIS)
        );

        side.setBorder(
            new EmptyBorder(28, 18, 22, 18)
        );


        // nama brand
        JLabel brand = new JLabel("AQUASHINE");

        brand.setForeground(Color.WHITE);

        brand.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );


        // bawah brand
        JLabel sub = new JLabel("CAR WASH MANAGEMENT");

        sub.setForeground(new Color(160, 181, 210));

        sub.setFont(
            new Font("SansSerif", Font.PLAIN, 9)
        );


        // Fitur fitur yang ada di bawah brand

        
        side.add(brand);
        side.add(Box.createVerticalStrut(5));
        side.add(sub);

        side.add(Box.createVerticalStrut(45));

        side.add(
            nav("▦   Dashboard", "dashboard", true)
        );

        side.add(Box.createVerticalStrut(10));

        side.add(
            nav("＋   Registrasi & Antrean", "queue", false)
        );

        side.add(Box.createVerticalStrut(10));

        side.add(
            nav("◷   Riwayat Layanan", "history", false)
        );


        // FOOTER
        side.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
            "<html><font color='#A0B5D2'>" +
            "Sistem Manajemen<br>" +
            "Car Wash & Auto Detailing" +
            "</font></html>"
        );

        footer.setFont(
            new Font("SansSerif", Font.PLAIN, 11)
        );

        side.add(footer);

        return side;
    }


    // =========================
    // NAVIGATION BUTTON
    // =========================

    private JButton nav(
        String title,
        String page,
        boolean selected
    ) {

        JButton b = new JButton(title);

        b.setHorizontalAlignment(SwingConstants.LEFT);

        b.setMaximumSize(new Dimension(200, 44));
        b.setPreferredSize(new Dimension(190, 44));

        b.setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );

        b.setForeground(Color.WHITE);

        b.setBackground(
            selected
                ? UiComponents.BLUE
                : UiComponents.NAVY
        );

        b.setFocusPainted(false);

        b.setBorder(
            new EmptyBorder(0, 14, 0, 8)
        );

        b.setOpaque(true);

        b.addActionListener(
            e -> showPage(page)
        );

        return b;
    }


    // =========================
    // MAIN CONTENT AREA FITUR REGISTRASI, ANTREAN, RIWAYAT
    // =========================

    private JPanel buildMainArea() {

        JPanel root = new JPanel(
            new BorderLayout()
        );

        root.setBackground(UiComponents.BG);

        root.setBorder(
            new EmptyBorder(22, 26, 22, 26)
        );


        // HEADER
        JPanel top = new JPanel(
            new BorderLayout()
        );

        top.setOpaque(false);

        JLabel h = new JLabel(
            "Dashboard Operasional"
        );

        h.setFont(
            new Font("SansSerif", Font.BOLD, 25)
        );

        h.setForeground(UiComponents.TEXT);


        JLabel sub = new JLabel(
            "PENGELOLAAN LAYANAN KENDARAAN"
        );

        sub.setFont(
            new Font("SansSerif", Font.BOLD, 10)
        );

        sub.setForeground(UiComponents.MUTED);

        top.add(h, BorderLayout.NORTH);
        top.add(sub, BorderLayout.SOUTH);

        root.add(top, BorderLayout.NORTH);


        // PAGE CONTENT
        content.setOpaque(false);

        content.add(dashboard, "dashboard");
        content.add(antrean, "queue");
        content.add(riwayat, "history");

        root.add(content, BorderLayout.CENTER);

        return root;
    }


    // =========================
    // PAGE NAVIGATION
    // =========================

    private void showPage(String page) {

        cards.show(content, page);
    }


    // =========================
    // EVENT LISTENERS
    // =========================

    private void bindEvents() {

        // UPDATE ESTIMATE
        antrean.layanan.addActionListener(
            e -> updateEstimate()
        );

        antrean.material.addActionListener(
            e -> updateEstimate()
        );


        // TABLE SELECTION
        antrean.table.addMouseListener(
            new MouseAdapter() {

                @Override
                public void mouseClicked(MouseEvent e) {

                    selectedId = antrean.selectedId();
                    selectedStatus = antrean.selectedStatus();

                    antrean.fillFromSelection();

                    updateEstimate();
                }
            }
        );


        // QUEUE BUTTONS
        antrean.add.addActionListener(
            e -> addBooking()
        );

        antrean.update.addActionListener(
            e -> updateBooking()
        );

        antrean.delete.addActionListener(
            e -> deleteBooking()
        );

        antrean.reset.addActionListener(
            e -> {

                selectedId = -1;
                selectedStatus = "MENUNGGU";

                antrean.resetForm();

                updateEstimate();
            }
        );


        // WASHING PROCESS
        antrean.start.addActionListener(
            e -> startWashingNext()
        );

        antrean.finish.addActionListener(
            e -> finishWashingWithPayment()
        );


        // HISTORY SEARCH
        riwayat.search.addKeyListener(
            new KeyAdapter() {

                @Override
                public void keyReleased(KeyEvent e) {

                    loadHistory(
                        riwayat.search.getText().trim()
                    );
                }
            }
        );


        // REFRESH HISTORY
        riwayat.refresh.addActionListener(
            e -> {

                riwayat.search.setText("");

                loadHistory("");
            }
        );


        // VIEW RECEIPT
        riwayat.receipt.addActionListener(
            e -> openReceiptFromHistory()
        );
    }


    // =========================
    // INITIAL DATA LOADING
    // =========================

    private void loadInitial() {

        try {

            antrean.setWashers(
                washerDAO.findActive()
            );

        } catch (SQLException ex) {

            showError(
                "Gagal memuat data washer/teknisi.",
                ex
            );
        }

        updateEstimate();
        refreshAll();
    }


    // =========================
    // SERVICE ESTIMATION
    // =========================

    private void updateEstimate() {

        String s = (String) antrean.layanan.getSelectedItem();
        String m = (String) antrean.material.getSelectedItem();

        if (s != null && m != null) {

            antrean.setEstimate(
                PelangganDAO.create(
                    s,
                    "",
                    "",
                    m,
                    0,
                    "MENUNGGU"
                )
            );
        }
    }


    // =========================
    // CREATE SERVICE PACKAGE,
    // =========================

    private PaketCuci formPackage(String status) {

        WasherItem w = (WasherItem) antrean.washer.getSelectedItem();

        if (w == null) {
            return null;
        }

        return PelangganDAO.create(
            (String) antrean.layanan.getSelectedItem(),
            antrean.nama.getText().trim(),
            antrean.plat.getText().trim().toUpperCase(),
            (String) antrean.material.getSelectedItem(),
            w.getId(),
            status
        );
    }


    // =========================
    // ADD BOOKING, atau regristrasi pelanggan baru
    // =========================

    private void addBooking() {

        if (
            antrean.nama.getText().trim().isEmpty() ||
            antrean.plat.getText().trim().isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                this,
                "Nama pelanggan dan nomor polisi wajib diisi."
            );

            return;
        }


        PaketCuci p = formPackage("MENUNGGU");

        if (p == null) {

            JOptionPane.showMessageDialog(
                this,
                "Data washer/teknisi belum tersedia di database."
            );

            return;
        }


        try {

            pelangganDAO.insert(p);

            JOptionPane.showMessageDialog(
                this,
                "Data pelanggan berhasil ditambahkan ke antrean (Status: MENUNGGU)."
            );

            resetForm();
            refreshAll();

        } catch (SQLException ex) {

            showError(
                "Gagal menyimpan data pelanggan.",
                ex
            );
        }
    }


    // =========================
    // UPDATE BOOKING
    // =========================

    private void updateBooking() {

        if (selectedId < 0) {

            JOptionPane.showMessageDialog(
                this,
                "Pilih salah satu baris pada tabel antrean terlebih dahulu untuk di-update."
            );

            return;
        }


        PaketCuci p = formPackage(selectedStatus);

        if (
            p == null ||
            p.getNamaPelanggan().isEmpty() ||
            p.getNomorPolisi().isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                this,
                "Pastikan semua kolom terisi dengan benar."
            );

            return;
        }


        try {

            pelangganDAO.update(selectedId, p);

            JOptionPane.showMessageDialog(
                this,
                "Data antrean berhasil diperbarui."
            );

            resetForm();
            refreshAll();

        } catch (SQLException ex) {

            showError(
                "Gagal memperbarui data pelanggan.",
                ex
            );
        }
    }


    // =========================
    // DELETE BOOKING
    // =========================

    private void deleteBooking() {

        if (selectedId < 0) {

            JOptionPane.showMessageDialog(
                this,
                "Pilih salah satu baris pada tabel antrean terlebih dahulu untuk dihapus."
            );

            return;
        }


        int ok = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus data antrean pelanggan \"" +
            antrean.nama.getText() + "\"?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );


        if (ok == JOptionPane.YES_OPTION) {

            try {

                pelangganDAO.delete(selectedId);

                JOptionPane.showMessageDialog(
                    this,
                    "Data antrean berhasil dihapus."
                );

                resetForm();
                refreshAll();

            } catch (SQLException ex) {

                showError(
                    "Gagal menghapus data pelanggan.",
                    ex
                );
            }
        }
    }


    // =========================
    // START WASHING PROCESS (FIFO)
    // =========================

    private void startWashingNext() {

        PaketCuci next = null;

        for (PaketCuci p : activeQueue) {

            if ("MENUNGGU".equals(p.getStatus())) {

                next = p;
                break;
            }
        }


        if (next == null) {

            JOptionPane.showMessageDialog(
                this,
                "Tidak ada kendaraan dengan status MENUNGGU."
            );

            return;
        }


        try {

            pelangganDAO.updateStatus(
                next.getId(),
                "DIPROSES"
            );

            JOptionPane.showMessageDialog(
                this,
                "Kendaraan " + next.getNomorPolisi() +
                " (" + next.getNamaPelanggan() +
                ") sekarang SEDANG DICUCI (DIPROSES)."
            );

            refreshAll();

        } catch (SQLException ex) {

            showError(
                "Gagal memulai proses pencucian.",
                ex
            );
        }
    }


    // =========================
    // FINISH WASHING & PAYMENT
    // =========================

    private void finishWashingWithPayment() {

        PaketCuci current = null;

        for (PaketCuci p : activeQueue) {

            if ("DIPROSES".equals(p.getStatus())) {

                current = p;
                break;
            }
        }


        if (current == null) {

            JOptionPane.showMessageDialog(
                this,
                "Tidak ada kendaraan yang sedang dicuci (DIPROSES). " +
                "Klik '1. Proses Cuci' terlebih dahulu."
            );

            return;
        }


        PembayaranDialog dlg = new PembayaranDialog(
            this,
            current
        );

        PembayaranDialog.Result result = dlg.showDialog();

        if (result == null) {
            return;
        }


        try {

            pembayaranDAO.simpan(
                current,
                result.metode,
                result.jumlah
            );

            refreshAll();

            new StrukDialog(this, current).setVisible(true);

        } catch (SQLException ex) {

            showError(
                "Gagal menyimpan transaksi pembayaran.",
                ex
            );
        }
    }


    // =========================
    // OPEN RECEIPT FROM HISTORY
    // =========================

    private void openReceiptFromHistory() {

        int id = riwayat.selectedId();

        if (id < 0) {

            JOptionPane.showMessageDialog(
                this,
                "Pilih salah satu baris riwayat terlebih dahulu untuk melihat struk."
            );

            return;
        }


        try {

            PaketCuci p = pelangganDAO.findById(id);

            if (
                p == null ||
                !"SELESAI".equals(p.getStatus())
            ) {

                JOptionPane.showMessageDialog(
                    this,
                    "Struk hanya tersedia untuk transaksi berstatus SELESAI."
                );

                return;
            }

            new StrukDialog(this, p).setVisible(true);

        } catch (SQLException ex) {

            showError(
                "Gagal memuat data struk.",
                ex
            );
        }
    }


    // =========================
    // RESET FORM
    // =========================

    private void resetForm() {

        selectedId = -1;
        selectedStatus = "MENUNGGU";

        antrean.resetForm();

        updateEstimate();
    }


    // =========================
    // REFRESH ALL DATA
    // =========================

    private void refreshAll() {

        loadQueue();
        loadStats();

        loadHistory(
            riwayat.search.getText().trim()
        );
    }


    // =========================
    // LOAD ACTIVE QUEUE
    // =========================

    private void loadQueue() {

        try {

            activeQueue = pelangganDAO.findActive();

            antrean.setRows(activeQueue);

        } catch (SQLException ex) {

            showError(
                "Gagal memuat antrean.",
                ex
            );
        }
    }


    // =========================
    // LOAD SERVICE HISTORY
    // =========================

    private void loadHistory(String keyword) {

        try {

            riwayat.setRows(
                pelangganDAO.findHistory(keyword)
            );

        } catch (SQLException ex) {

            showError(
                "Gagal memuat riwayat layanan.",
                ex
            );
        }
    }


    // =========================
    // LOAD DASHBOARD STATISTICS
    // =========================

    private void loadStats() {

        try {

            Map<String, Integer> m = pelangganDAO.getStats();

            dashboard.setStats(
                m.getOrDefault("menunggu", 0),
                m.getOrDefault("diproses", 0),
                m.getOrDefault("selesai", 0)
            );

        } catch (SQLException ex) {

            showError(
                "Gagal memuat ringkasan dashboard.",
                ex
            );
        }
    }


    // =========================
    // DATABASE ERROR HANDLER
    // =========================

    private void showError(
        String message,
        SQLException ex
    ) {

        JOptionPane.showMessageDialog(
            this,
            message + "\n" + ex.getMessage(),
            "Kesalahan Database",
            JOptionPane.ERROR_MESSAGE
        );
    }


    // =========================
    // MAIN METHOD
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new MainCarWash().setVisible(true)
        );
    }
}
