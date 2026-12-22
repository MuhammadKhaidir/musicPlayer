import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.Timer;

public class RoundedButton extends JButton{

	    // Radius untuk ujung tombol
	    private int radius = 25;
	    // Progress animasi hover (0 = normal, 1 = hover penuh)
	    private float hoverProgress = 0f;

	    // Timer untuk animasi halus
	    private Timer hoverTimer;

	    // Status apakah mouse sedang di atas tombol
	    private boolean hovering = false;

	    // Warna teks normal dan warna teks saat hover   U
	    private Color normalColor = Color.green;
	    private Color hoverColor = new Color(0, 255, 0);

	    public RoundedButton(String text) {
	        super(text);
	        
	        // Menghilangkan efek default Swing
	        setContentAreaFilled(false);
	        setBorder(new RoundedBorder(radius));
	        setHorizontalAlignment(LEFT);
	        setForeground(normalColor);

	        // Timer animasi berjalan setiap 15ms
	        hoverTimer = new Timer(10, e -> animateHover());

	        // Mouse listener untuk deteksi hover
	        addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseEntered(MouseEvent e) {
	                hovering = true;
	                hoverTimer.start(); // mulai animasi ketika masuk
	            }

	            @Override
	            public void mouseExited(MouseEvent e) {
	                hovering = false;
	                hoverTimer.start(); // mulai animasi ketika keluar
	            }
	        });
	    }
	    // FUNGSI ANIMASI HOVER
	    private void animateHover() {

	        // Naikkan progress kalau mouse masuk
	        if (hovering) {
	            if (hoverProgress < 1f) hoverProgress += 0.05f;
	        }
	        // Turunkan progress kalau mouse keluar
	        else {
	            if (hoverProgress > 0f) hoverProgress -= 0.05f;
	        }

	        // Clamp 0–1
	        hoverProgress = Math.max(0f, Math.min(1f, hoverProgress));

	        // Repaint setiap frame animasi
	        repaint();

	        // Stop animasi kalau sudah sampai ujung
	        if ((hoverProgress == 1f && hovering) || (hoverProgress == 0f && !hovering)) {
	            hoverTimer.stop();
	        }
	    }
	    //BAGIAN GAMBAR & ANIMASI UTAMA
	    @Override
	    protected void paintComponent(Graphics g) {

	        Graphics2D g2 = (Graphics2D) g.create();

	        // Anti alias, biar halus
	        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	        // 1. ANIMASI MEMBESAR
	        double scale = 1 + (0.1 * hoverProgress);

	        // Membesarnya dari tengah
	        //int x = (getWidth() - scaledW) / 2;
	        //int y = (getHeight() - scaledH) / 2;

	        // Apply 
	       // g2.translate(x, y);
	        g2.scale(scale, scale);

	        // 2. CLIP AGAR ROUNDED TETAP IKUT BESAR (WAJIB!)
	        float scaledW = (float) (getWidth() / scale);
	        float scaledH = (float) (getHeight() / scale);

	        g2.setClip(new RoundRectangle2D.Float(
	            0, 0,
	            scaledW,
	            scaledH,
	            (float)(radius),
	            (float)(radius)
	        ));



	        //3. WARNA BACKGROUND ANIMASI
	        // Semakin hoverProgress, semakin hijau
	        Color bg = new Color(
	                0, //r
	                (int)(180 * hoverProgress),  //g
	                0  // b
	        );
	        
	        g2.setColor(bg);
	        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

	        //4. GAMBAR (ICON) ROUNDED
	        if (getIcon() != null) {
	            Image img = ((ImageIcon) getIcon()).getImage();
	            g2.drawImage(img, 0, 0, getWidth(), getHeight(), null);
	        }

	        // Render JLabel text & icon
	        super.paintComponent(g2);
	        g2.dispose();
	    }

	    //5. BORDER ROUNDED
	    private static class RoundedBorder implements javax.swing.border.Border {

	        private int radius;

	        RoundedBorder(int radius) { this.radius = radius; }

	        @Override
	        public Insets getBorderInsets(Component c) {
	            return new Insets(0, 5, 0, 0);   // buat atur dalam border
	        }

	        @Override
	        public boolean isBorderOpaque() { 
	        	return false; 
	       }

	        // Border merah
	        @Override
	        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
	            Graphics2D g2 = (Graphics2D) g.create();
	            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	            g2.setColor(Color.red);
	            g2.drawRoundRect(x, y, w - 1, h - 1, radius, radius);

	            g2.dispose();
}}}