import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.*;

import Library.ProgressBar;

import java.awt.*;
import java.io.File;
import javax.sound.sampled.*;
import java.awt.event.*;

public class romance extends OOP implements ActionListener {
    JButton mediev1, mediev2, mediev3, mediev4, mediev5;
    JButton playButton, resetButton, backButton, quitButton, stopButton;
    String lagudipilih = "";  
    Clip clip;     
    JFrame frame;
    Timer zoomIn;
    Timer zoomOut;
	ProgressBar slider;
    romance() {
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

        mediev1 = new RoundedButton("1. Until I Found You - Stephen Sanchez");
        mediev1.setBounds(50, 55, 300, 50);
        settingButtonLagu(mediev1);
        mediev1.setBackground(Color.black);

        mediev2 = new RoundedButton("2. Blue - Yung Kai");
        mediev2.setBounds(50, 115, 300, 50);
        settingButtonLagu(mediev2);
        
        mediev3 = new RoundedButton("3. She & Him - I Thought I Saw Your Face Today");
        mediev3.setBounds(50, 175, 300, 50);
        settingButtonLagu(mediev3);
        
        mediev4 = new RoundedButton("4. Mitski - My Love Mine All Mine");
        mediev4.setBounds(50, 235, 300, 50);
        settingButtonLagu(mediev4);
        
        mediev5 = new RoundedButton("5. Golden Brown - The Stranglers");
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
		System.out.println("A soft, emotional melody that gently touches the heart, evoking deep feelings of love, longing, and tenderness. Its flowing harmonies and delicate arrangements create a dreamy, intimate atmosphere, perfect for slow moments, heartfelt memories, and quiet reflections on love.");
		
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
            lagudipilih = "Stephen Sanchez_Until I Found You(Lyrics)Dan Music.wav";
        }

        if (e.getSource() == mediev2) {
            lagudipilih = "yung kai_blue(Lyrics)_Creative Chaos.wav";
        }
        if (e.getSource() == mediev3) {
            lagudipilih = "She & Him - I Thought I Saw Your Face Today (Official Lyric Video).wav";
        }
        if (e.getSource() == mediev4) {
            lagudipilih = ("Mitski - My Love Mine All Mine (Official Lyric Video).wav");
        }
        if (e.getSource()== mediev5) {
        	lagudipilih = "Golden Brown.wav";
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
    	romance romance = new romance();
    }
    
}


