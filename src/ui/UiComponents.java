package ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import javax.swing.border.EmptyBorder;

public final class UiComponents {

    // =========================
    // WARNA UTAMA APLIKASI
    // =========================
    public static final Color NAVY   = new Color(19, 35, 61);
    public static final Color BLUE   = new Color(36, 108, 211);
    public static final Color BG     = new Color(244, 247, 251);
    public static final Color TEXT   = new Color(37, 51, 72);
    public static final Color MUTED  = new Color(112, 126, 146);
    public static final Color GREEN  = new Color(28, 151, 112); 
    public static final Color ORANGE = new Color(220, 145, 40);
    public static final Color RED    = new Color(214, 69, 69);

    private UiComponents() {
    }

    // =========================
    // KOMPONEN LABEL
    // =========================
    public static JLabel label(String s) {
        JLabel label = new JLabel(s);

        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        label.setForeground(MUTED);

        return label;
    }

    // =========================
    // PANEL PUTIH
    // =========================
    public static JPanel whitePanel() {
        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);
        panel.setBorder(
            BorderFactory.createLineBorder(new Color(229, 235, 243))
        );

        return panel;
    }

    // =========================
    // TOMBOL
    // =========================
    public static JButton button(String s, Color bg, Color fg) {
        JButton button = new JButton(s);

        button.setFont(new Font("SansSerif", Font.BOLD, 11));
        button.setForeground(fg);
        button.setBackground(bg);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return button;
    }

    public static JButton primary(String s) {
        return button(s, GREEN, Color.WHITE);
    }

    public static JButton secondary(String s) {
        return button(s, new Color(238, 242, 247), TEXT);
    }

    public static JButton warning(String s) {
        return button(s, ORANGE, Color.WHITE);
    }

    public static JButton success(String s) {
        return button(s, GREEN, Color.WHITE);
    }

    public static JButton danger(String s) {
        return button(s, RED, Color.WHITE);
    }

    // =========================
    // STYLE INPUT
    // =========================
    public static void styleInput(JComponent c) {
        c.setFont(new Font("SansSerif", Font.PLAIN, 12));
        c.setPreferredSize(new Dimension(150, 34));
        c.setBackground(Color.WHITE);

        if (c instanceof JTextField) {
            ((JTextField) c).setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(220, 227, 236)
                    ),
                    new EmptyBorder(6, 9, 6, 9)
                )
            );
        }
    }

    // =========================
    // MODEL TABEL
    // =========================
    public static DefaultTableModel model(String... cols) {
        return new DefaultTableModel(cols, 0) {

            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
    }

    // =========================
    // STYLE TABEL
    // =========================
    public static JTable table(DefaultTableModel m) {
        JTable table = new JTable(m);

        table.setRowHeight(29);
        table.setFont(new Font("SansSerif", Font.PLAIN, 11));

        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 10)
        );
        table.getTableHeader().setBackground(
            new Color(238, 243, 249)
        );
        table.getTableHeader().setForeground(TEXT);

        table.setGridColor(new Color(235, 239, 245));
        table.setSelectionBackground(new Color(224, 237, 255));
        table.setSelectionForeground(TEXT);

        return table;
    }
}
