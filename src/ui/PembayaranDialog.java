package ui;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import model.PaketCuci;

public class PembayaranDialog extends JDialog {

    // =========================
    // PAYMENT RESULT
    // =========================

    public static class Result {

        public final String metode;
        public final double jumlah;

        Result(String m, double j) {
            metode = m;
            jumlah = j;
        }
    }


    // =========================
    // VARIABLE
    // =========================

    private Result result;


    // =========================
    // CONSTRUCTOR
    // =========================

    public PembayaranDialog(JFrame owner, PaketCuci p) {

        super(
            owner,
            "Pembayaran Layanan Car Wash",
            true
        );

        double total = p.hitungEstimasiBiaya();

        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());


        // =========================
        // PAYMENT FORM
        // =========================

        JPanel form = new JPanel(
            new GridLayout(6, 2, 10, 12)
        );

        form.setBackground(Color.WHITE);

        form.setBorder(
            new EmptyBorder(20, 22, 12, 22)
        );


        // PAYMENT COMPONENTS
        JComboBox<String> metode = new JComboBox<>(
            new String[] {
                "Tunai (Cash)",
                "QRIS",
                "Transfer Bank"
            }
        );

        JTextField bayar = new JTextField(
            String.format("%.0f", total)
        );

        JLabel kembali = new JLabel("Rp 0");

        JLabel totalLabel = new JLabel(
            String.format("Rp %,.0f", total)
        );

        kembali.setForeground(UiComponents.GREEN);

        totalLabel.setForeground(UiComponents.BLUE);

        totalLabel.setFont(
            new Font("SansSerif", Font.BOLD, 15)
        );


        // FORM CONTENT
        form.add(UiComponents.label("Pelanggan / Plat:"));

        form.add(
            new JLabel(
                p.getNamaPelanggan() +
                " (" + p.getNomorPolisi() + ")"
            )
        );

        form.add(UiComponents.label("Paket Layanan:"));

        form.add(
            new JLabel(
                p.getNamaLayanan() +
                " - " + p.getTipeMaterial()
            )
        );

        form.add(UiComponents.label("Total Tagihan:"));
        form.add(totalLabel);

        form.add(UiComponents.label("Metode Pembayaran:"));
        form.add(metode);

        form.add(UiComponents.label("Nominal Bayar (Rp):"));
        form.add(bayar);

        form.add(UiComponents.label("Kembalian:"));
        form.add(kembali);


        // =========================
        // EXTRA PAYMENT PANEL
        // =========================

        JPanel extra = new JPanel(
            new BorderLayout(0, 8)
        );

        extra.setBackground(
            new Color(248, 250, 253)
        );

        extra.setBorder(
            new EmptyBorder(10, 22, 12, 22)
        );


        // CARD LAYOUT
        JPanel extras = new JPanel(
            new CardLayout()
        );

        extras.setOpaque(false);


        // =========================
        // QRIS PAYMENT PANEL
        // =========================

        JPanel qris = new JPanel(
            new BorderLayout(0, 5)
        );

        qris.setOpaque(false);

        qris.add(
            new JLabel(
                "SCAN QRIS UNTUK MEMBAYAR",
                SwingConstants.CENTER
            ),
            BorderLayout.NORTH
        );

        qris.add(
            new ScannableQrPanel(
                String.format(
                    "AQUASHINE|TRX-%04d|%s|Rp%.0f",
                    p.getId(),
                    p.getNomorPolisi(),
                    total
                )
            ),
            BorderLayout.CENTER
        );

        qris.add(
            new JLabel(
                String.format(
                    "<html><center>" +
                    "Merchant: <b>AQUASHINE CAR WASH</b><br>" +
                    "NMID: ID1020260088991 • Nominal: " +
                    "<b>Rp %,.0f</b>" +
                    "</center></html>",
                    total
                ),
                SwingConstants.CENTER
            ),
            BorderLayout.SOUTH
        );


        // =========================
        // BANK TRANSFER PANEL
        // =========================

        JPanel transfer = new JPanel(
            new GridLayout(4, 1, 0, 4)
        );

        transfer.setOpaque(false);

        transfer.add(
            new JLabel(
                "INFORMASI REKENING TRANSFER BANK",
                SwingConstants.CENTER
            )
        );

        transfer.add(
            new JLabel(
                "Bank BCA : 8830192847 " +
                "(a.n. PT AquaShine Car Wash)",
                SwingConstants.CENTER
            )
        );

        transfer.add(
            new JLabel(
                "Bank Mandiri : 1320098471625 " +
                "(a.n. PT AquaShine Car Wash)",
                SwingConstants.CENTER
            )
        );


        // COPY BANK ACCOUNT BUTTON
        JButton copy = UiComponents.primary(
            "Salin No. Rekening BCA"
        );

        copy.addActionListener(
            e -> {

                Toolkit.getDefaultToolkit()
                    .getSystemClipboard()
                    .setContents(
                        new StringSelection("8830192847"),
                        null
                    );

                JOptionPane.showMessageDialog(
                    this,
                    "Nomor rekening BCA berhasil disalin!"
                );
            }
        );

        transfer.add(copy);


        // =========================
        // PAYMENT CARD REGISTRATION
        // =========================

        extras.add(new JPanel(), "cash");
        extras.add(qris, "qris");
        extras.add(transfer, "transfer");

        extra.add(extras, BorderLayout.CENTER);


        // =========================
        // PAYMENT METHOD EVENT
        // =========================

        metode.addActionListener(
            e -> {

                String m = (String) metode.getSelectedItem();

                boolean cash = "Tunai (Cash)".equals(m);

                bayar.setEditable(cash);

                if (!cash) {
                    bayar.setText(
                        String.format("%.0f", total)
                    );
                }

                ((CardLayout) extras.getLayout()).show(
                    extras,
                    "QRIS".equals(m)
                        ? "qris"
                        : (
                            "Transfer Bank".equals(m)
                                ? "transfer"
                                : "cash"
                        )
                );

                kembali.setText("Rp 0");

                pack();
                setLocationRelativeTo(owner);
            }
        );


        // =========================
        // CHANGE CALCULATION
        // =========================

        bayar.addKeyListener(
            new KeyAdapter() {

                @Override
                public void keyReleased(KeyEvent e) {

                    try {

                        double k =
                            Double.parseDouble(
                                bayar.getText().trim()
                            ) - total;

                        kembali.setForeground(
                            k >= 0
                                ? UiComponents.GREEN
                                : UiComponents.RED
                        );

                        kembali.setText(
                            k >= 0
                                ? String.format("Rp %,.0f", k)
                                : "Kurang " +
                                  String.format("Rp %,.0f", -k)
                        );

                    } catch (Exception ex) {

                        kembali.setText("Input tidak valid");
                    }
                }
            }
        );


        // =========================
        // FOOTER BUTTONS
        // =========================

        JPanel footer = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 12)
        );

        footer.setBackground(UiComponents.BG);

        JButton cancel = UiComponents.secondary("Batal");

        JButton pay = UiComponents.success(
            "Konfirmasi Bayar & Cetak Struk"
        );


        // CANCEL BUTTON
        cancel.addActionListener(
            e -> dispose()
        );


        // CONFIRM PAYMENT BUTTON
        pay.addActionListener(
            e -> {

                try {

                    double amount = Double.parseDouble(
                        bayar.getText().trim()
                    );

                    if (amount < total) {

                        JOptionPane.showMessageDialog(
                            this,
                            "Nominal pembayaran kurang dari total tagihan!"
                        );

                        return;
                    }

                    result = new Result(
                        (String) metode.getSelectedItem(),
                        amount
                    );

                    dispose();

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Masukkan nominal pembayaran yang valid."
                    );
                }
            }
        );


        // =========================
        // ADD COMPONENTS
        // =========================

        footer.add(cancel);
        footer.add(pay);

        add(form, BorderLayout.NORTH);
        add(extra, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);


        // =========================
        // DIALOG SETTINGS
        // =========================

        pack();

        setMinimumSize(
            new Dimension(470, 430)
        );

        setLocationRelativeTo(owner);
    }


    // =========================
    // SHOW PAYMENT DIALOG
    // =========================

    public Result showDialog() {

        setVisible(true);

        return result;
    }
}
