package ui;

import java.awt.*;
import javax.swing.*;
import java.nio.charset.StandardCharsets;

public class ScannableQrPanel extends JPanel {
    private static final int SIZE = 29; // QR Version 3 = 29x29 modul
    private final boolean[][] modules = new boolean[SIZE][SIZE];
    private final boolean[][] isFunction = new boolean[SIZE][SIZE];

public ScannableQrPanel(String text) {
        setPreferredSize(new Dimension(245, 235));
        setOpaque(false);
        encodeQrVersion3L(text);
    }

    private void encodeQrVersion3L(String text) {
        byte[] raw = text.getBytes(StandardCharsets.UTF_8);
        int maxBytes = 53;
        int len = Math.min(raw.length, maxBytes);

        int[] dataCodewords = new int[55];
        int bitPos = 0;

        bitPos = putBits(dataCodewords, bitPos, 0b0100, 4); // Byte mode
        bitPos = putBits(dataCodewords, bitPos, len, 8);    // Panjang karakter
        for (int i = 0; i < len; i++) {
            bitPos = putBits(dataCodewords, bitPos, raw[i] & 0xFF, 8);
        }
        bitPos = putBits(dataCodewords, bitPos, 0, Math.min(4, 55 * 8 - bitPos));
        while (bitPos % 8 != 0) bitPos++;

        int idx = bitPos / 8;
        int[] padBytes = {0xEC, 0x11};
        int p = 0;
        while (idx < 55) {
            dataCodewords[idx++] = padBytes[p];
            p ^= 1;
        }

        int[] ecc = computeReedSolomon(dataCodewords, 15);
        int[] allCodewords = new int[70];
        System.arraycopy(dataCodewords, 0, allCodewords, 0, 55);
        System.arraycopy(ecc, 0, allCodewords, 55, 15);

        drawFinder(0, 0);
        drawFinder(0, SIZE - 7);
        drawFinder(SIZE - 7, 0);
        drawAlignment(22, 22);

        for (int i = 8; i < SIZE - 8; i++) {
            setFunctionModule(6, i, i % 2 == 0);
            setFunctionModule(i, 6, i % 2 == 0);
        }
        setFunctionModule(SIZE - 8, 8, true);

        for (int i = 0; i < 9; i++) {
            if (i != 6) {
                isFunction[8][i] = true;
                isFunction[i][8] = true;
            }
        }
        for (int i = 0; i < 8; i++) {
            isFunction[8][SIZE - 1 - i] = true;
            isFunction[SIZE - 1 - i][8] = true;
        }

        int totalBits = allCodewords.length * 8;
        int bitIdx = 0;
        boolean upward = true;

        for (int right = SIZE - 1; right >= 1; right -= 2) {
            if (right == 6) right = 5;
            for (int vert = 0; vert < SIZE; vert++) {
                int r = upward ? (SIZE - 1 - vert) : vert;
                for (int j = 0; j < 2; j++) {
                    int c = right - j;
                    if (!isFunction[r][c]) {
                        boolean bit = false;
                        if (bitIdx < totalBits) {
                            int cw = allCodewords[bitIdx / 8];
                            bit = ((cw >>> (7 - (bitIdx % 8))) & 1) != 0;
                            bitIdx++;
                        }
                        boolean mask = ((r + c) % 2) == 0; // Mask 0
                        modules[r][c] = bit ^ mask;
                    }
                }
            }
            upward = !upward;
        }

        // Format Info untuk ECC Level L (01) + Mask 0 (000) = 0x77AA
        int formatBits = 0x77AA;
        for (int i = 0; i <= 5; i++) setFormatBit(8, i, (formatBits >>> i) & 1);
        setFormatBit(8, 7, (formatBits >>> 6) & 1);
        setFormatBit(8, 8, (formatBits >>> 7) & 1);
        setFormatBit(7, 8, (formatBits >>> 8) & 1);
        for (int i = 9; i < 15; i++) setFormatBit(14 - i, 8, (formatBits >>> i) & 1);

        for (int i = 0; i < 8; i++) setFormatBit(SIZE - 1 - i, 8, (formatBits >>> i) & 1);
        for (int i = 8; i < 15; i++) setFormatBit(8, SIZE - 15 + i, (formatBits >>> i) & 1);
    }

    private void setFormatBit(int r, int c, int val) {
        modules[r][c] = (val != 0);
    }

    private void setFunctionModule(int r, int c, boolean dark) {
        modules[r][c] = dark;
        isFunction[r][c] = true;
    }

    private void drawFinder(int row, int col) {
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                int rr = row + r, cc = col + c;
                if (rr >= 0 && rr < SIZE && cc >= 0 && cc < SIZE) {
                    boolean inBox = r >= 0 && r <= 6 && c >= 0 && c <= 6;
                    boolean dark = inBox && (r == 0 || r == 6 || c == 0 || c == 6 || (r >= 2 && r <= 4 && c >= 2 && c <= 4));
                    setFunctionModule(rr, cc, dark);
                }
            }
        }
    }

    private void drawAlignment(int centerR, int centerC) {
        for (int r = -2; r <= 2; r++) {
            for (int c = -2; c <= 2; c++) {
                boolean dark = Math.max(Math.abs(r), Math.abs(c)) != 1;
                setFunctionModule(centerR + r, centerC + c, dark);
            }
        }
    }

    private int putBits(int[] buf, int bitPos, int val, int numBits) {
        for (int i = numBits - 1; i >= 0; i--) {
            if (((val >>> i) & 1) != 0) {
                buf[bitPos / 8] |= (1 << (7 - (bitPos % 8)));
            }
            bitPos++;
        }
        return bitPos;
    }

    private int[] computeReedSolomon(int[] data, int eccLen) {
        int[] gen = new int[eccLen + 1];
        gen[0] = 1;
        int root = 1;
        for (int i = 0; i < eccLen; i++) {
            for (int j = i + 1; j >= 1; j--) {
                gen[j] = gen[j - 1] ^ gfMul(gen[j], root);
            }
            gen[0] = gfMul(gen[0], root);
            root = gfMul(root, 2);
        }

        int[] rem = new int[eccLen];
        for (int b : data) {
            int factor = b ^ rem[0];
            System.arraycopy(rem, 1, rem, 0, eccLen - 1);
            rem[eccLen - 1] = 0;
            for (int j = 0; j < eccLen; j++) {
                rem[j] ^= gfMul(gen[eccLen - 1 - j], factor);
            }
        }
        return rem;
    }

    private int gfMul(int x, int y) {
        int z = 0;
        for (int i = 7; i >= 0; i--) {
            z = (z << 1) ^ ((z >>> 7) * 0x11D);
            z ^= ((y >>> i) & 1) * x;
        }
        return z;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int cellSize = 6;
        int qrPixelSize = SIZE * cellSize;
        int quietZone = 24;
        int boxSize = qrPixelSize + quietZone * 2;
        int startX = (getWidth() - boxSize) / 2;
        int startY = (getHeight() - boxSize) / 2;

        g2.setColor(Color.WHITE);
        g2.fillRect(startX, startY, boxSize, boxSize);

        g2.setColor(Color.BLACK);
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (modules[r][c]) {
                    g2.fillRect(startX + quietZone + c * cellSize,
                            startY + quietZone + r * cellSize,
                            cellSize, cellSize);
                }
            }
        }
    }
}
