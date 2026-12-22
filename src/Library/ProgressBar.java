package Library;

import javax.swing.*;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ProgressBar extends JSlider {

    private Clip clip1;
    private boolean isDragging = false;
    private Thread updateThread;
    private boolean running = false;

    // Label tambahan
    private JLabel timeLabel = new JLabel("00:00 / 00:00");
    private JLabel titleLabel = new JLabel("No song loaded");

    public ProgressBar() {
        super(0, 100, 0);

        setOpaque(false);

        timeLabel.setForeground(Color.WHITE);
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));

        // Drag update
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                isDragging = true;
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                isDragging = false;
                if (clip1 != null) {
                    long pos = (long) (clip1.getMicrosecondLength() * (getValue() /100.0));
                    clip1.setMicrosecondPosition(pos);
                }
            }
        });
    }

    public void setSongTitle(String title) {
        titleLabel.setText(title);
    }

    public void bindClip(Clip newClip) {

        running = false;
        if (updateThread != null) updateThread.interrupt();

        this.clip1 = newClip;

        running = true;
        updateThread = new Thread(() -> {
            while (running && clip1 != null && clip1.isOpen()) {

                if (!isDragging) {
                    long len = clip1.getMicrosecondLength();
                    long total = clip1.getMicrosecondPosition();

                    // lagu habis (tanpa looping): balik ke awal
                    if (!clip1.isRunning() && Math.abs(total - len) < 100_000) {
                        clip1.setMicrosecondPosition(0);
                        total = 0;
                    }

                    // saat looping posisi terus bertambah, jadi ambil sisa baginya
                    long pos = total % len;

                    int value = (int) ((pos * 100) / len);
                    SwingUtilities.invokeLater(() -> {
                        setValue(value);
                        timeLabel.setText(formatTime(pos) + " / " + formatTime(len));
                    });
                }

                try { Thread.sleep(100); }
                catch (Exception ignored) {}
            }
        });

        updateThread.start();
    }

    private String formatTime(long micro) {
        long totalSec = micro / 1_000_000;
        long min = totalSec / 60;
        long sec = totalSec % 60;
        return String.format("%02d:%02d", min, sec);
    }

    public JLabel getTimeLabel() { return timeLabel; }
    public JLabel getTitleLabel() { return titleLabel; }
}
