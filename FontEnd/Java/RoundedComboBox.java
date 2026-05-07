package bobds;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import java.awt.*;

public class RoundedComboBox<E> extends JComboBox<E> {
    private int radius;
    private Color borderColor;

    public RoundedComboBox(int radius, Color borderColor) {
        this.radius = radius;
        this.borderColor = borderColor;
        setOpaque(false);
        setFocusable(false);
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(230, 30));

        setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setOpaque(true);
                if (isSelected) {
                    setBackground(Color.WHITE);
                    setForeground(Color.BLACK);
                } else {
                    setBackground(Color.WHITE);
                    setForeground(Color.BLACK);
                }
                return this;
            }
        });

        setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton btn = super.createArrowButton();
                btn.setContentAreaFilled(false);
                btn.setBorder(null);
                btn.setBackground(Color.WHITE);
                return btn;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(Color.WHITE);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            protected ComboPopup createPopup() {
                BasicComboPopup popup = new BasicComboPopup(comboBox) {
                    @Override
                    protected JScrollPane createScroller() {
                        JScrollPane scroller = super.createScroller();
                        scroller.setBackground(Color.WHITE);
                        scroller.setBorder(null);
                        return scroller;
                    }
                };
                popup.setBackground(Color.WHITE);
                JList list = popup.getList();
                list.setBackground(Color.WHITE);
                list.setSelectionBackground(new Color(230, 230, 230));
                list.setSelectionForeground(Color.BLACK);
                popup.setBorder(BorderFactory.createLineBorder(borderColor, 1));
                return popup;
            }
        });
    }

    @Override
    public Insets getInsets() {
        return new Insets(2, 10, 2, 6);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        setOpaque(false);

        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(2.0f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();

        super.paintComponent(g);
    }
}