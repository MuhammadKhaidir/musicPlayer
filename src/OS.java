import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import Library.ProgressBar;

import java.awt.*;
import java.io.File;
import javax.sound.sampled.*;

public class OS extends OOP implements ActionListener {
    JButton mediev1, mediev2, mediev3, mediev4, mediev5, mediev6;
    JButton playButton, resetButton, backButton, quitButton, stopButton;
    String lagudipilih = "";  
    Clip clip;     
    JFrame frame;
	ProgressBar slider;
    OS() {
		ImageIcon anime1 = new ImageIcon("anime.jpg");
		
        frame = new JFrame("POP LIBRARY");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.black);
        Font MyFont = new Font("Ink Free", Font.BOLD, 20);
       
        playButton = buatButtonIcon("play.png");
		playButton.setBorderPainted(false);
		
		slider = new ProgressBar();
		slider.setBounds(50, 500, 300, 40);
		slider.setVisible(false);
		frame.add(slider);
		
		// Tambahan: label judul lagu
		JLabel title = slider.getTitleLabel();
		title.setBounds(50, 480, 300, 20);
		title.setVisible(false);
		frame.add(title);

		JLabel time = slider.getTimeLabel();
		time.setBounds(50, 540, 300, 20);
		time.setVisible(false);
		frame.add(time);
		
        stopButton = buatButtonIcon("stop.png");
		stopButton.setBorderPainted(false);

        resetButton = buatButtonIcon("reset.png");
		resetButton.setBorderPainted(false);

        backButton = buatButtonIcon("kembali.png");
		backButton.setBorderPainted(false);
        
		playButton.setBounds(360, 115, 75, 50);
		backButton.setBounds(360, 55, 75, 50);
		resetButton.setBounds(360, 235, 75, 50);
		stopButton.setBounds(360, 175, 75, 50);

        mediev1 = new RoundedButton("1. Justin Bieber - Ghost");
        mediev1.setBounds(50, 55, 300, 50);
        settingButtonLagu(mediev1);
        mediev1.setBackground(Color.black);

        mediev2 = new RoundedButton("2. Sylvie Vartan - La Maritza");
        mediev2.setBounds(50, 115, 300, 50);
        settingButtonLagu(mediev2);

        mediev3 = new RoundedButton("3. The Midnight - Los Angeles");
        mediev3.setBounds(50, 175, 300, 50);
        settingButtonLagu(mediev3);
        
        mediev4 = new RoundedButton("4. Apocalypse - Cigarettes After Sex");
        mediev4.setBounds(50, 235, 300, 50);
        settingButtonLagu(mediev4);
        
        mediev5 = new RoundedButton("5. Impostor Syndrome - Sidney Gish");
        mediev5.setBounds(50, 295, 300, 50);
        settingButtonLagu(mediev5);
        
        playButton.addActionListener(this);
        stopButton.addActionListener(this);
        resetButton.addActionListener(this);
        backButton.addActionListener(this);
        mediev1.addActionListener(this);
        mediev2.addActionListener(this);
        mediev3.addActionListener(this);
        mediev4.addActionListener(this);
        mediev5.addActionListener(this);
		
        frame.add(playButton);
        frame.add(stopButton);
        frame.add(resetButton);
        frame.add(backButton);
        frame.add(mediev1);
        frame.add(mediev2);
        frame.add(mediev3);
        frame.add(mediev4);
        frame.add(mediev5);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    private JButton buatButtonIcon(String file) {
        ImageIcon Icon = new ImageIcon(file);
        Image img = Icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(img);

        JButton btn = new JButton();
        btn.setIcon(newIcon);
        btn.setBackground(Color.black);
        btn.setFocusable(false);
        
        return btn;
    }
	public void go() {
		System.out.println("A catchy and upbeat song that immediately grabs your attention, featuring relatable lyrics about love, life, or friendship. Its lively rhythm and memorable hooks make it perfect for singing along or lifting your mood anytime.");
		
	}

    private void settingButtonLagu(JButton btn) {
        btn.setBackground(Color.black);
        btn.setForeground(Color.white);
        btn.setFocusable(false);
    }

    public void putarLagu(String file) {
        try {
            // MATIKAN CLIP LAMA
            if (clip != null) {
                clip.stop();
                clip.close();
            }

            // BUKA CLIP BARU
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(file));
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            slider.bindClip(clip);

        } catch (Exception e) {
            System.out.println("Error memutar lagu!");
            e.printStackTrace();
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == mediev1) {
            lagudipilih = "Justin Bieber_Ghost(Lyrics)_Unique Sound.wav";
        }

        if (e.getSource() == mediev2) {
            lagudipilih = "Sylvie Vartan - La Maritza (Lyrics).wav";
        }
        if (e.getSource() == mediev3) {
            lagudipilih = "The Midnight - Los Angeles.wav";
        }
        if (e.getSource() == mediev4) {
            lagudipilih = ("Apocalypse - Cigarettes After Sex.wav");
        }
        if (e.getSource()== mediev5) {
        	lagudipilih = "Impostor Syndrome.wav";
        }
        if (e.getSource()== mediev6) {
        	lagudipilih = "";
        }
        if (e.getSource() == playButton) {
            if (lagudipilih.equals("")) return;

            String namaFile = new File(lagudipilih).getName();

            slider.setSongTitle(namaFile);
            slider.getTitleLabel().setVisible(true);
            slider.getTimeLabel().setVisible(true);
            slider.setVisible(true);
            try {
                if (clip != null && clip.isOpen()) {
                    clip.stop();
                    clip.close();
                }

                File file = new File(lagudipilih);
                AudioInputStream ais = AudioSystem.getAudioInputStream(file);
                clip = AudioSystem.getClip();
                clip.open(ais);

                slider.bindClip(clip);

                if (GUI.isLooping) {
                    clip.loop(Clip.LOOP_CONTINUOUSLY);
                } else {
                    clip.start();
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == stopButton) {
            if (clip != null) {
                clip.stop();
                slider.getTitleLabel().setVisible(false);
                slider.getTimeLabel().setVisible(false);
                slider.setVisible(false);
            }
        }

        // RESET = kembali ke pos awal
        if (e.getSource() == resetButton) {
            if (clip != null) {
                clip.setMicrosecondPosition(0);
            }
        }
        
        if (e.getSource()==backButton) {
            if (clip != null) {
            	if (clip != null) clip.stop();
        }
            new GUI();
            frame.dispose();}
    }

    public static void main(String[] args) {
    	OS os = new OS();
    }
    
}


