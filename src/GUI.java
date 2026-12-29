import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import Library.ProgressBar;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class GUI extends JFrame implements ActionListener {
	
	Clip clip;
	JFrame frame;
	JButton [] functionButton = new JButton [6];
	JButton playButton, resetButton, backButton, quitButton, stopButton, infoButton, myLibraryButton;
	JPanel panel;
	JPanel panel1;
	JLabel mainbg;
	RoundedButton jenis1, jenis2, jenis3, jenis4, jenis5, jenis6, jenis7;
	Font MyFont = new Font("Ink Free", Font.BOLD, 20);
	Font MyFont1;
	public static boolean isLooping = false;
	JButton settingButton;
	JButton loopButton;  
	ProgressBar slider;
	
	GUI (){
		frame = new JFrame("My Lagu Favorit Gwjh");
		frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
		frame.setSize(500, 600);
		ImageIcon bgRaw = new ImageIcon("purplee.jpeg");
		Image scaled = bgRaw.getImage().getScaledInstance(500, 600, Image.SCALE_SMOOTH);
		
		frame.setIconImage(scaled);
	
		frame.setBackground(Color.black);
		
		ImageIcon Icon = new ImageIcon("play.png");
		Image ukuran = Icon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
		ImageIcon icon = new ImageIcon(ukuran);
		
		ImageIcon Icon1 = new ImageIcon("reset.png");
		Image ukuran1 = Icon1.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		ImageIcon icon1 = new ImageIcon(ukuran1);
		
		ImageIcon Icon2 = new ImageIcon("kembali.png");
		Image ukuran2 = Icon2.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		ImageIcon icon2 = new ImageIcon(ukuran2);
		
		ImageIcon Icon3 = new ImageIcon("stop.png");
		Image ukuran3 = Icon3.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		ImageIcon icon3 = new ImageIcon(ukuran3);
		
		ImageIcon Icon4 = new ImageIcon("setting.png");
		Image ukuran4 = Icon4.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		ImageIcon icon4 = new ImageIcon(ukuran4);
		
		ImageIcon Icon5 = new ImageIcon("2adde9417d3fd8469f48f2f2e3799a17.jpg");
		Image ukuran5 = Icon5.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		ImageIcon icon5 = new ImageIcon(ukuran5);
		
		mainbg = new JLabel();
		mainbg.setLayout(null);
		mainbg.setBounds(0, 0, 3848349, 600);
		mainbg.setBackground(Color.blue);
		frame.setContentPane(mainbg);
		
		slider = new ProgressBar();
		slider.setBounds(50, 500, 300, 40);
		slider.setVisible(false);
		mainbg.add(slider);
		
		// Tambahan: label judul lagu
		JLabel title = slider.getTitleLabel();
		title.setBounds(50, 480, 300, 20);
		title.setVisible(false);
		mainbg.add(title);

		JLabel time = slider.getTimeLabel();
		time.setBounds(300, 480, 300, 20);
		time.setVisible(false);
		mainbg.add(time);
		
		ImageIcon pop1 = new ImageIcon("pop.jpg");
		Image pop12 = pop1.getImage().getScaledInstance(293, 115, Image.SCALE_SMOOTH);
		ImageIcon Pop1 = new ImageIcon(pop12);
		
		ImageIcon medieval1 = new ImageIcon("Medieval.jpg");
		Image medieval12 = medieval1.getImage().getScaledInstance(293, 115, Image.SCALE_SMOOTH);
		ImageIcon Medieval1 = new ImageIcon(medieval12);
		
		ImageIcon phonk1 = new ImageIcon("Phonk.jpg");
		Image phonk12 = phonk1.getImage().getScaledInstance(293, 115, Image.SCALE_SMOOTH);
		ImageIcon Phonk1 = new ImageIcon(phonk12);
		
		ImageIcon anime1 = new ImageIcon("anime.jpg");
		Image anime12 = anime1.getImage().getScaledInstance(293, 115, Image.SCALE_SMOOTH);
		ImageIcon Anime1 = new ImageIcon(anime12);
		
		ImageIcon arab1 = new ImageIcon("arab.jpg");
		Image arab12 = arab1.getImage().getScaledInstance(293, 115, Image.SCALE_SMOOTH);
		ImageIcon Arab1 = new ImageIcon(arab12);
		
		ImageIcon romance1 = new ImageIcon("ROMS.jpg");
		Image romance12 = romance1.getImage().getScaledInstance(293, 80, Image.SCALE_SMOOTH);
		ImageIcon Romance1 = new ImageIcon(romance12);
		
		ImageIcon romance2 = new ImageIcon("Rock.jpg");
		Image romance13 = romance2.getImage().getScaledInstance(313, 75, Image.SCALE_SMOOTH);
		ImageIcon Romance2 = new ImageIcon(romance13);
		
		panel = new JPanel();
		panel.setBounds(0, 0, 400, 500);
		panel.setBackground(new Color(0, 0, 0, 120));
		panel.setLayout(null);
		
		playButton = new JButton();
		playButton.setIcon(icon);
		playButton.setSelectedIcon(icon3);
		playButton.setBackground(Color.black);
		playButton.setFocusable(false);
		playButton.setVisible(true);
		playButton.setBorderPainted(false);

		resetButton = new JButton();
		resetButton.setIcon(icon1);
		resetButton.setBackground(Color.black);
		resetButton.setFocusable(false);
		resetButton.setVisible(true);
		resetButton.setBorderPainted(false);
		
		backButton = new JButton();
		backButton.setIcon(icon2);
		backButton.setBackground(Color.black);
		backButton.setFocusable(false);
		backButton.setVisible(true);
		backButton.setBorderPainted(false);
		
		quitButton = new JButton("QUIT");
		stopButton = new JButton();
		stopButton.setIcon(icon3);
		stopButton.setBackground(Color.black);
		stopButton.setFocusable(false);
		stopButton.setVisible(true);
		stopButton.setBorderPainted(false);
		
		infoButton = new JButton();
		infoButton.setBackground(Color.black);
		infoButton.setIcon(icon5);
		infoButton.setForeground(Color.white);
		infoButton.setFocusable(false);
		infoButton.setVisible(true);
		infoButton.setBorderPainted(false);
		infoButton.addActionListener(this);
		
		
		functionButton [0] = playButton;
		functionButton [1] = resetButton;
		functionButton [2] = backButton;
		functionButton [3] = quitButton;
		functionButton [4] = stopButton;
		functionButton [5] = infoButton;
		
		
		for(int i = 0; i<5; i++) {
			System.out.println();
			functionButton [i] .addActionListener(this);
			functionButton [i] .setFont(MyFont);
			functionButton [i] .setFocusable(false);
			}
		
		playButton.setBounds(360, 115, 75, 50);
		backButton.setBounds(360, 175, 75, 50);
		resetButton.setBounds(360, 235, 75, 50);
		stopButton.setBounds(360, 295, 75, 50);
		infoButton.setBounds(360, 355, 75, 50);
		
		
		panel1 = new JPanel();
		panel1.setBackground(Color.black);
		panel1.setBounds(50, 80, 300, 300);
		panel1.setLayout(null);
		
		jenis1 = new RoundedButton("POP");
		jenis1.setIcon(Pop1);
		jenis1.setHorizontalAlignment(jenis1.LEFT);
		jenis1.setHorizontalTextPosition(jenis1.CENTER);
		jenis1.setBounds(50, 55, 300, 50);
		jenis1.setBackground(Color.black);
		jenis1.setForeground(Color.white);
		jenis1.setFocusable(false);
		jenis1.addActionListener(this);
		
		jenis2 = new RoundedButton("MEDIEVAL");
		jenis2.setBounds(50, 115, 300, 50);
		jenis2.setIcon(Medieval1);
		jenis2.setHorizontalAlignment(jenis1.LEFT);
		jenis2.setHorizontalTextPosition(jenis1.CENTER);
		jenis2.setBackground(Color.black);
		jenis2.setForeground(Color.white);
		jenis2.setFocusable(false);
		jenis2.addActionListener(this);
	
		jenis3 = new RoundedButton("PHONK");
		jenis3.setBounds(50, 175, 300, 50);
		jenis3.setIcon(Phonk1);
		jenis3.setHorizontalAlignment(jenis1.LEFT);
		jenis3.setHorizontalTextPosition(jenis1.CENTER);
		jenis3.setBackground(Color.black);
		jenis3.setForeground(Color.white);
		jenis3.setFocusable(false);
		jenis3.addActionListener(this);
		
		jenis4 = new RoundedButton("ANIME");
		jenis4.setBounds(50, 235, 300, 50);
		jenis4.setIcon(Anime1);
		jenis4.setHorizontalAlignment(jenis1.LEFT);
		jenis4.setHorizontalTextPosition(jenis1.CENTER);
		jenis4.setBackground(Color.black);
		jenis4.setForeground(Color.white);
		jenis4.setFocusable(false);
		jenis4.addActionListener(this);
		
		jenis5 = new RoundedButton("ARABIC");
		jenis5.setBounds(50, 295, 300, 50);
		jenis5.setIcon(Arab1);
		jenis5.setHorizontalAlignment(jenis1.LEFT);
		jenis5.setHorizontalTextPosition(jenis1.CENTER);
		jenis5.setBackground(Color.black);
		jenis5.setForeground(Color.white);
		jenis5.setFocusable(false);
		jenis5.addActionListener(this);
		
		jenis6 = new RoundedButton("ROMANCE");
		jenis6.setBounds(50, 355, 300, 50);
		jenis6.setIcon(Romance1);
		jenis6.setHorizontalAlignment(jenis6.LEFT);
		jenis6.setHorizontalTextPosition(jenis6.CENTER);
		jenis6.setFocusable(false);
		jenis6.setForeground(Color.white);
		jenis6.setFont(MyFont1);
		jenis6.setBackground(Color.green);
		jenis6.addActionListener(this);
		
		jenis7 = new RoundedButton("ROCK");
		jenis7.setBounds(50, 415, 300, 50);
		jenis7.setIcon(Romance2);
		jenis7.setHorizontalAlignment(jenis7.LEFT);
		jenis7.setHorizontalTextPosition(jenis7.CENTER);
		jenis7.setFocusable(false);
		jenis7.setForeground(Color.white);
		jenis7.setFont(MyFont1);
		jenis7.setBackground(Color.green);
		jenis7.addActionListener(this);
		
		settingButton = new JButton();
		settingButton.setIcon(icon4);
		settingButton.setBounds(360, 55, 75, 50);
		settingButton.setBackground(Color.black);
		settingButton.setFocusable(false);
		settingButton.addActionListener(this);
		settingButton.setBorderPainted(false);

		myLibraryButton = new JButton("LIBRARY");
		myLibraryButton.setBounds(360, 415, 75, 50);
		myLibraryButton.setBackground(Color.black);
		myLibraryButton.setForeground(Color.white);
		myLibraryButton.setFont(new Font("Arial", Font.BOLD, 11));
		myLibraryButton.setFocusable(false);
		myLibraryButton.addActionListener(this);


		mainbg.add(jenis1);
		mainbg.add(jenis2);
		mainbg.add(jenis3);
		mainbg.add(jenis4);
		mainbg.add(jenis5);
		mainbg.add(jenis6);
		mainbg.add(jenis7);
		mainbg.add(panel1);
		mainbg.add(resetButton);
		mainbg.add(stopButton);
		mainbg.add(playButton);
		mainbg.add(backButton);
		mainbg.add(settingButton);
		mainbg.add(infoButton);
		mainbg.add(myLibraryButton);
		mainbg.add(panel);
		mainbg.setVisible(true);
		frame.setVisible(true);	
		frame.setResizable(false);
	}
	
	public static void main(String[] args) {
		GUI gui = new GUI();	
		
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == infoButton) {
			new Info(); // ini yang cetak ke console
			frame.dispose();
			dispose();
		}

		if (e.getSource() == loopButton) {
		    isLooping = !isLooping;

		    if (isLooping) {
		        loopButton.setText("Loop: ON");
		    } else {
		        loopButton.setText("Loop: OFF");
		    }}

		if (e.getSource() == playButton) {
		    try {
		        File file = new File("Ava Max - Kings & Queens (Lyrics).wav");
		        String namaLagu = file.getName();
		        
		        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);

		        if (clip != null) {
		            clip.stop();
		            clip.close();
		        }

		        JLabel time = slider.getTimeLabel();
				JLabel title = slider.getTitleLabel();
				title.setVisible(true);
		        clip = AudioSystem.getClip();
		        clip.open(audioStream);
		        
		        slider.setSongTitle(namaLagu);
		        slider.bindClip(clip);
		        slider.setVisible(true);
		        time.setVisible(true);

		        if (isLooping) {
		            clip.loop(Clip.LOOP_CONTINUOUSLY);
		        }
		        clip.start();

		    } catch (Exception ex) {
		        ex.printStackTrace();
		    }
		}

			else if(e.getSource() == stopButton && clip != null) {
				clip.stop();
			}
			else if(e.getSource() == resetButton && clip != null) {
			    clip.setMicrosecondPosition(0);
			    clip.start();
			}
			else if(e.getSource() == quitButton && clip != null) {
				clip.stop();
                clip.close();
			}	
			
			else if (e.getSource()==jenis1) {
			    frame.dispose();
			    new OS();
			    if (clip != null) clip.stop();
			}
		
		if (e.getSource() == settingButton) {
		    new SettingsWindow(this);
		    return;
		}
		if (e.getSource() == myLibraryButton) {
		    if (clip != null) clip.stop();
		    frame.setVisible(false);
		    new MusicLibraryWindow(this).setVisible(true);
		    return;
		}
			else if (e.getSource()==jenis2) {
				frame.dispose();
				mediev mediev = new mediev();
				if (clip != null) clip.stop();
				
			}
			else if (e.getSource()==jenis3) {
				frame.dispose();
				phonk phonk = new phonk();
				if (clip != null) clip.stop();

	}
			else if (e.getSource()==jenis4) {
				frame.dispose();
				anime anime = new anime();
				if (clip != null) clip.stop();
	}
			else if (e.getSource()==jenis5) {
				frame.dispose();
				arabic arabic = new arabic();
				if (clip != null) clip.stop();
			}
			else if (e.getSource()==jenis6) {
				frame.dispose();
				romance romance = new romance();
				if (clip != null) clip.stop();
}
			else if (e.getSource()==jenis7) {
				frame.dispose();
				Rock rock = new Rock();
				if (clip != null) clip.stop();
}
	}}
	

