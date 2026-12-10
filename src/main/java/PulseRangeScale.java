import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Illustrates the base interval; the pulse labels include the equipment adjustment. */
final class PulseRangeScale extends JPanel {
    private static final Color TRACK = new Color(128, 128, 128, 65);
    private static final Color HIGHLIGHT = new Color(0x00897B);
    private final Track track = new Track();
    private boolean calculated;
    private int startPulse;
    private int targetPulse;

    PulseRangeScale() {
        super(new BorderLayout(0, 3));
        setOpaque(false);
        JLabel caption = new JLabel("Базовый диапазон: 50–70% резерва ЧСС · уд/мин", SwingConstants.CENTER);
        getAccessibleContext().setAccessibleName(caption.getText());
        getAccessibleContext().setAccessibleDescription("Границы появятся после расчета");
        add(caption, BorderLayout.NORTH);
        add(track, BorderLayout.CENTER);
    }

    void setRange(int startPulse, int targetPulse) {
        this.startPulse = startPulse;
        this.targetPulse = targetPulse;
        calculated = true;
        String description = String.format("С поправкой по тренажеру: %d–%d уд/мин", startPulse, targetPulse);
        getAccessibleContext().setAccessibleDescription(description);
        track.setToolTipText(description);
        track.repaint();
    }

    private final class Track extends JPanel {
        Track() {
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(340, 18 + getFontMetrics(getFont()).getHeight());
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            try {
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int left = 12;
                int width = getWidth() - 2 * left;
                if (width <= 0) {
                    return;
                }
                g.setColor(TRACK);
                g.fillRoundRect(left, 4, width, 8, 8, 8);
                if (!calculated) {
                    return;
                }

                int startX = left + width / 2;
                int targetX = left + width * 7 / 10;
                g.setColor(HIGHLIGHT);
                g.fillRect(startX, 4, targetX - startX, 8);
                g.drawLine(startX, 1, startX, 15);
                g.drawLine(targetX, 1, targetX, 15);

                g.setFont(getFont());
                g.setColor(getForeground());
                FontMetrics metrics = g.getFontMetrics();
                String start = Integer.toString(startPulse);
                String target = Integer.toString(targetPulse);
                int baseline = 18 + metrics.getAscent();
                g.drawString(start, startX - metrics.stringWidth(start) / 2, baseline);
                g.drawString(target, targetX - metrics.stringWidth(target) / 2, baseline);
            } finally {
                g.dispose();
            }
        }
    }
}
