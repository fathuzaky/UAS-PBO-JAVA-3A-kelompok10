package ui;

import java.awt.*;
import java.awt.print.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import model.PaketCuci;

public class StrukDialog extends JDialog {

    // =========================
    // CONSTRUCTOR
    // =========================

    public StrukDialog(JFrame owner, PaketCuci p) {

        super(
            owner,
            "Struk Pembayaran - TRX-" + p.getId(),
            true
        );


        // =========================
        // PAYMENT INFORMATION
        // =========================

        double total = p.hitungEstimasiBiaya();

        double bayar = p.getJumlahBayar() > 0
            ? p.getJumlahBayar()
            : total;

        double kembali = Math.max(
            0,
            bayar - total
        );


        // =========================
        // TRANSACTION DATE
        // =========================

        String waktu = new SimpleDateFormat(
            "dd/MM/yyyy HH:mm:ss"
        ).format(
            p.getTanggalDaftar() != null
                ? p.getTanggalDaftar()
                : new Date()
        );


        // =========================
        // RECEIPT CONTENT
        // =========================

        StringBuilder s = new StringBuilder();

        s.append(
            "==========================================\n" +
            "        AQUASHINE CAR WASH & DETAILING    \n" +
            "     Jl. Raya Otomotif No. 88, Indonesia  \n" +
            "==========================================\n"
        );


        // TRANSACTION DETAILS

        s.append(
            String.format(
                "No. Transaksi : TRX-%04d\n",
                p.getId()
            )
        );

        s.append(
            String.format(
                "Tanggal       : %s\n",
                waktu
            )
        );

        s.append(
            String.format(
                "Pelanggan     : %s\n",
                p.getNamaPelanggan()
            )
        );

        s.append(
            String.format(
                "No. Polisi    : %s\n",
                p.getNomorPolisi()
            )
        );

        s.append(
            String.format(
                "Washer/Teknisi: %s\n",
                p.getNamaWasher()
            )
        );


        // SERVICE DETAILS

        s.append(
            "------------------------------------------\n" +
            "DETAIL LAYANAN:\n"
        );

        s.append(
            String.format(
                "%-15s : %24s\n",
                p.getNamaLayanan(),
                String.format("Rp %,.0f", total)
            )
        );

        s.append(
            String.format(
                "%-15s : %24s\n",
                "Paket Material",
                p.getTipeMaterial()
            )
        );

        s.append(
            String.format(
                "%-15s : %24s\n",
                "Estimasi Durasi",
                "± " + p.hitungEstimasiMenit() + " menit"
            )
        );


        // PAYMENT DETAILS

        s.append(
            "------------------------------------------\n"
        );

        s.append(
            String.format(
                "Total Tagihan     : %22s\n",
                String.format("Rp %,.0f", total)
            )
        );

        s.append(
            String.format(
                "Metode Pembayaran : %22s\n",
                p.getMetodePembayaran()
            )
        );

        s.append(
            String.format(
                "Jumlah Dibayar    : %22s\n",
                String.format("Rp %,.0f", bayar)
            )
        );

        s.append(
            String.format(
                "Kembalian         : %22s\n",
                String.format("Rp %,.0f", kembali)
            )
        );


        // RECEIPT FOOTER

        s.append(
            "==========================================\n" +
            "   Terima Kasih Atas Kunjungan Anda!      \n" +
            "    Kendaraan Bersih, Perjalanan Nyaman   \n" +
            "==========================================\n"
        );


        // =========================
        // RECEIPT TEXT AREA
        // =========================

        JTextArea area = new JTextArea(
            s.toString()
        );

        area.setFont(
            new Font("Monospaced", Font.PLAIN, 12)
        );

        area.setEditable(false);
        area.setBackground(Color.WHITE);

        area.setBorder(
            new EmptyBorder(15, 18, 15, 18)
        );


        // =========================
        // BUTTON PANEL
        // =========================

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 10)
        );

        buttons.setBackground(UiComponents.BG);


        // PRINT BUTTON

        JButton print = UiComponents.primary(
            "Cetak Struk (80mm)"
        );


        // CLOSE BUTTON

        JButton close = UiComponents.secondary(
            "Tutup"
        );


        // =========================
        // PRINT RECEIPT
        // =========================

        print.addActionListener(
            e -> {

                Font old = area.getFont();

                try {

                    PrinterJob job = PrinterJob.getPrinterJob();

                    PageFormat pf = job.defaultPage();

                    Paper paper = new Paper();

                    // Ukuran kertas thermal 80 mm
                    double w = 226;
                    double h = 420;
                    double m = 10;

                    paper.setSize(w, h);

                    paper.setImageableArea(
                        m,
                        m,
                        w - 2 * m,
                        h - 2 * m
                    );

                    pf.setPaper(paper);


                    // Mengatur ukuran font untuk printer
                    area.setFont(
                        new Font("Monospaced", Font.PLAIN, 8)
                    );

                    job.setPrintable(
                        area.getPrintable(null, null),
                        pf
                    );


                    // Menampilkan dialog printer
                    if (job.printDialog()) {
                        job.print();
                    }

                } catch (PrinterException ex) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Gagal mencetak struk: " + ex.getMessage()
                    );

                } finally {

                    // Mengembalikan ukuran font semula
                    area.setFont(old);
                }
            }
        );


        // =========================
        // CLOSE DIALOG
        // =========================

        close.addActionListener(
            e -> dispose()
        );


        // =========================
        // ADD COMPONENTS
        // =========================

        buttons.add(print);
        buttons.add(close);

        add(
            new JScrollPane(area),
            BorderLayout.CENTER
        );

        add(
            buttons,
            BorderLayout.SOUTH
        );


        // =========================
        // DIALOG SETTINGS
        // =========================

        setSize(410, 520);
        setLocationRelativeTo(owner);
    }
}
