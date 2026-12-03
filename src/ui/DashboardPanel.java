package ui;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class DashboardPanel extends JPanel {

    // =========================
    // STATISTIK DASHBOARD
    // =========================

    private final JLabel waiting = new JLabel("0");
    private final JLabel active = new JLabel("0");
    private final JLabel done = new JLabel("0");


    // =========================
    // CONSTRUCTOR
    // =========================

    public DashboardPanel(Runnable openQueue) {

        setLayout(new BorderLayout(0, 18));
        setOpaque(false);
        setBorder(new EmptyBorder(22, 0, 0, 0));


        // =========================
        // dashboard operasional
        // =========================

        JPanel stats = new JPanel(
            new GridLayout(1, 3, 14, 0)
        );

        stats.setOpaque(false);

        stats.add(
            stat(
                "ANTREAN MENUNGGU",
                waiting,
                UiComponents.BLUE
            )
        );

        stats.add(
            stat(
                "SEDANG DICUCI (DIPROSES)",
                active,
                UiComponents.ORANGE
            )
        );

        stats.add(
            stat(
                "LAYANAN SELESAI",
                done,
                UiComponents.GREEN
            )
        );


        // =========================
        // LOWER PANEL
        // =========================

        JPanel lower = new JPanel(
            new BorderLayout(0, 14)
        );

        lower.setOpaque(false);


        // =========================
        // INTRODUCTION PANEL
        // =========================

        JPanel intro = UiComponents.whitePanel();

        intro.setLayout(
            new BorderLayout(0, 14)
        );

        intro.setBorder(
            new EmptyBorder(20, 22, 20, 22)
        );


        // =========================
        // dashboard title & banner
        // =========================

        JPanel top = new JPanel(
            new BorderLayout(0, 12)
        );

        top.setOpaque(false);

        JLabel title = new JLabel(
            "Layanan Car Wash & Auto Detailing"
        );

        title.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );

        title.setForeground(UiComponents.TEXT);

        top.add(title, BorderLayout.NORTH);

        top.add(
            new BannerImagePanel("carwash_banner.jpg", 185),
            BorderLayout.CENTER
        );


        // =========================
        // BOTTOM SECTION
        // =========================

        JPanel bottom = new JPanel(
            new BorderLayout(0, 12)
        );

        bottom.setOpaque(false);

        JLabel desc = new JLabel(
            "<html><div style='width:720px;color:#718096'>" +
            "Kelola antrean kendaraan, tentukan jenis layanan dan material, " +
            "alokasikan washer/teknisi, serta proses pembayaran dan cetak " +
            "struk pelanggan dalam satu aplikasi." +
            "</div></html>"
        );

        desc.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );


        // =========================
        // dashboard service list pelayanan
        // =========================

        JPanel services = new JPanel(
            new GridLayout(3, 1, 0, 8)
        );

        services.setOpaque(false);

        services.add(
            line(
                "01",
                "Cuci Reguler",
                "Pencucian eksterior dan interior standar (± 30-40 menit)"
            )
        );

        services.add(
            line(
                "02",
                "Cuci Hydraulic",
                "Pencucian menyeluruh dengan lift hidrolik (± 45-55 menit)"
            )
        );

        services.add(
            line(
                "03",
                "Nano Coating",
                "Perawatan dan pelapisan proteksi ceramic (± 180-210 menit)"
            )
        );

        bottom.add(desc, BorderLayout.NORTH);
        bottom.add(services, BorderLayout.CENTER);

        intro.add(top, BorderLayout.CENTER);
        intro.add(bottom, BorderLayout.SOUTH);


        // =========================
        // ACTION BUTTON
        // =========================

        JButton go = UiComponents.primary(
            "Buka Registrasi Antrean"
        );

        go.addActionListener(
            e -> openQueue.run()
        );

        JPanel action = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 0, 0)
        );

        action.setOpaque(false);
        action.add(go);


        // =========================
        // PANEL ARRANGEMENT
        // =========================

        lower.add(intro, BorderLayout.CENTER);
        lower.add(action, BorderLayout.SOUTH);

        add(stats, BorderLayout.NORTH);
        add(lower, BorderLayout.CENTER);
    }


    // =========================
    // STATISTIC COMPONENT
    // =========================

    private JPanel stat(
        String title,
        JLabel value,
        Color accent
    ) {

        JPanel p = UiComponents.whitePanel();

        p.setLayout(
            new BorderLayout(0, 10)
        );

        p.setBorder(
            new EmptyBorder(15, 17, 15, 17)
        );

        JLabel t = new JLabel(title);

        t.setFont(
            new Font("SansSerif", Font.BOLD, 10)
        );

        t.setForeground(UiComponents.MUTED);

        value.setFont(
            new Font("SansSerif", Font.BOLD, 27)
        );

        value.setForeground(accent);

        p.add(t, BorderLayout.NORTH);
        p.add(value, BorderLayout.CENTER);

        return p;
    }


    // =========================
    // SERVICE ITEM COMPONENT
    // =========================

    private JPanel line(
        String n,
        String title,
        String detail
    ) {

        JPanel p = new JPanel(
            new BorderLayout(12, 0)
        );

        p.setOpaque(false);

        JLabel no = new JLabel(n);

        no.setForeground(UiComponents.BLUE);

        no.setFont(
            new Font("SansSerif", Font.BOLD, 15)
        );


        // Service information
        JPanel t = new JPanel(
            new GridLayout(2, 1)
        );

        t.setOpaque(false);

        JLabel a = new JLabel(title);
        JLabel b = new JLabel(detail);

        a.setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );

        b.setFont(
            new Font("SansSerif", Font.PLAIN, 11)
        );

        b.setForeground(UiComponents.MUTED);

        t.add(a);
        t.add(b);

        p.add(no, BorderLayout.WEST);
        p.add(t, BorderLayout.CENTER);

        return p;
    }


    // =========================
    // UPDATE DASHBOARD STATISTICS
    // =========================

    public void setStats(int w, int a, int d) {

        waiting.setText(String.valueOf(w));
        active.setText(String.valueOf(a));
        done.setText(String.valueOf(d));
    }
}
