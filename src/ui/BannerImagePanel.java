package ui;

import java.awt.*;
import java.io.File;

import javax.swing.*;
import javax.swing.border.*;

public class BannerImagePanel extends JPanel {

    private Image image;


    // =========================
    // CONSTRUCTOR
    // =========================

    public BannerImagePanel(String fileName, int height) {

        setPreferredSize(new Dimension(800, height));
        setMinimumSize(new Dimension(400, height));

        setBackground(new Color(238, 244, 252));

        setBorder(
            BorderFactory.createLineBorder(
                new Color(220, 228, 240)
            )
        );

        // Mencari gambar di folder assets
        File f = new File("assets", fileName);

        if (!f.exists()) {
            f = new File(fileName);
        }

        // Memuat gambar jika file ditemukan
        if (f.exists()) {
            image = new ImageIcon(
                f.getAbsolutePath()
            ).getImage();
        }
    }


    // =========================
    // PAINT COMPONENT
    // =========================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (image != null && image.getWidth(null) > 0) {

            Graphics2D g2 = (Graphics2D) g.create();

            // Mengatur kualitas rendering gambar
            g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );

            // Menghitung skala gambar
            double scale = Math.max(
                (double) getWidth() / image.getWidth(null),
                (double) getHeight() / image.getHeight(null)
            );

            int w = (int) (image.getWidth(null) * scale);
            int h = (int) (image.getHeight(null) * scale);

            // Menampilkan gambar di tengah panel
            g2.drawImage(
                image,
                (getWidth() - w) / 2,
                (getHeight() - h) / 2,
                w,
                h,
                this
            );

            g2.dispose();

        } else {

            // Pesan jika gambar tidak ditemukan
            g.setColor(UiComponents.MUTED);

            g.drawString(
                "Simpan carwash_banner.jpg di folder assets",
                20,
                30
            );
        }
    }
}
