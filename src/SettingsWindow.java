import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;

public class SettingsWindow extends JFrame implements ActionListener {

    JRadioButton loopOn, loopOff;
    GUI parent;
    
    SettingsWindow(GUI parent) {
        this.parent = parent;
        setTitle("Musiv Settings");
        setSize(320, 220);
        setLayout(null);
        setLocationRelativeTo(parent.frame);

        getContentPane().setBackground(Color.white);
        loopOn = new JRadioButton("Aktifkan Looping");
        loopOff = new JRadioButton("Nonaktifkan Looping");
        loopOn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        loopOn.setForeground(Color.WHITE);
        loopOff.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        loopOff.setForeground(Color.WHITE);

        loopOn.setBounds(5, 10, 150, 30);
        loopOff.setBounds(5, 50, 150, 30);
        loopOn.setFont(new Font("Segoe UI", Font.PLAIN, 10));

        loopOn.setForeground(Color.black);
        loopOff.setForeground(Color.black);

        loopOn.setOpaque(false);
        loopOff.setOpaque(false);

        loopOn.addActionListener(this);
        loopOff.addActionListener(this);

        ButtonGroup group = new ButtonGroup();
        group.add(loopOn);
        group.add(loopOff);
        
        if (parent.isLooping) 
        	loopOn.setSelected(true);
        else loopOff.setSelected(true);
        add(loopOn);
        add(loopOff);

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loopOn) {
            parent.isLooping = true;
            JOptionPane.showMessageDialog(parent.frame, "Looping diaktifkan");
        }

        if (e.getSource() == loopOff) {
            parent.isLooping = false;
            JOptionPane.showMessageDialog(parent.frame, "Looping dinonaktifkan");
        }

   } 
        		}