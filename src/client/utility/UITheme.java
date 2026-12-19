package client.utility;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class UITheme {
    public static final Color CREAM = new Color(255, 248, 235);
    public static final Color PAPER = new Color(255, 253, 248);
    public static final Color CHARCOAL = new Color(40, 38, 38);
    public static final Color MUTED = new Color(112, 105, 98);
    public static final Color AMBER = new Color(226, 151, 55);
    public static final Color AMBER_DARK = new Color(190, 112, 35);
    public static final Color CRIMSON = new Color(160, 48, 44);
    public static final Color BORDER = new Color(224, 211, 194);

    private UITheme() {
    }

    public static Font displayFont(int size) {
        return new Font("Segoe UI", Font.BOLD, size);
    }

    public static Font bodyFont(int size) {
        return new Font("Segoe UI", Font.PLAIN, size);
    }

    public static JPanel createCardPanel() {
        return new RoundedPanel(new Color(255, 255, 255, 245), 24);
    }

    public static void stylePrimaryButton(AbstractButton button) {
        styleButton(button, AMBER, AMBER_DARK, Color.WHITE);
    }

    public static void styleSecondaryButton(AbstractButton button) {
        styleButton(button, PAPER, CREAM, CHARCOAL);
        button.setBorder(BorderFactory.createLineBorder(AMBER, 2, true));
        button.setBorderPainted(true);
    }

    public static void styleTextField(JTextComponent field) {
        field.setBackground(PAPER);
        field.setForeground(CHARCOAL);
        field.setCaretColor(CRIMSON);
        field.setFont(bodyFont(14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(9, 12, 9, 12)));
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent event) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(AMBER, 2, true),
                        new EmptyBorder(8, 11, 8, 11)));
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent event) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER, 1, true),
                        new EmptyBorder(9, 12, 9, 12)));
            }
        });
    }

    public static void styleTable(JTable table) {
        table.setBackground(PAPER);
        table.setForeground(CHARCOAL);
        table.setGridColor(BORDER);
        table.setRowHeight(30);
        table.setFont(bodyFont(13));
        table.setSelectionBackground(new Color(255, 226, 184));
        table.setSelectionForeground(CHARCOAL);
        table.getTableHeader().setBackground(CHARCOAL);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(displayFont(12));
    }

    private static void styleButton(AbstractButton button, Color normal, Color hover, Color foreground) {
        button.setBackground(normal);
        button.setForeground(foreground);
        button.setFont(displayFont(13));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setMargin(new Insets(10, 18, 10, 18));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                button.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                button.setBackground(normal);
            }

            @Override
            public void mousePressed(MouseEvent event) {
                button.setBackground(hover.darker());
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                button.setBackground(button.contains(event.getPoint()) ? hover : normal);
            }
        });
    }

    private static final class RoundedPanel extends JPanel {
        private final Color fill;
        private final int radius;

        private RoundedPanel(Color fill, int radius) {
            this.fill = fill;
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(70, 55, 40, 34));
            g.fillRoundRect(6, 8, getWidth() - 12, getHeight() - 10, radius, radius);
            g.setColor(fill);
            g.fillRoundRect(0, 0, getWidth() - 12, getHeight() - 12, radius, radius);
            g.dispose();
        }
    }
}
