package snippet;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;

public class settingOS extends JFrame implements ActionListener{
	JButton speedBox;
	JPanel panel, panel2;
	JLabel label;
	JFrame frame;
	
	settingOS(){
		frame = new JFrame();
		frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
		frame.setBackground(Color.black);
		frame.setSize(500, 500);
		
		label = new JLabel();
		label.setLayout(null);
		label.setBounds(0, 0, 3848349, 600);
		frame.setContentPane(label);
		
		panel = new JPanel();
		panel.setBounds(150, 75, 55, 175);
		panel.setBackground(Color.green);
		
		panel2 = new JPanel();
		panel2.setBounds(150, 75, 500, 600);
		panel2.setBackground(Color.blue);
		panel2.setLayout(new FlowLayout());
		
		speedBox = new JButton("speed");
		speedBox.setBounds(20, 20 ,20, 20);
		speedBox.addActionListener(this);
		speedBox.setFocusable(false);
		speedBox.setForeground(Color.magenta);
		speedBox.setBackground(Color.cyan);
		
		label.add(speedBox);
		label.add(panel);
		label.add(panel2);
	    frame.setVisible(true);
		label.setVisible(true);
		label.setFocusable(false);
	
		
		
		
		}
	
	
	
	
	public static void main(String[] args) {
		settingOS OS = new settingOS();
		

	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}

}
