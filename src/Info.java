import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Info extends JFrame implements ActionListener {

    JButton backButton;

    Info() {
        setTitle("All Genres Information");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildUI();

        setVisible(true);
    }

    private void buildUI() {

        genre[] list = {
            new medievInfo(),
            new popInfo(),
            new phonkInfo(),
            new animeInfo(),
            new romanceInfo(),
            new arabicInfo()
        };

        StringBuilder sb = new StringBuilder();
        for (genre g : list) {
            sb.append(g.getText()).append("\n\n");
        }

        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setForeground(Color.WHITE);
        area.setBackground(Color.BLACK);

        JScrollPane scroll = new JScrollPane(area);

        //back btn
        backButton = new JButton("Back");
        backButton.addActionListener(this);
        backButton.setFocusable(false);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLACK);
        bottomPanel.add(backButton);

        add(scroll, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            new GUI();
            dispose();
        }
    }

    public static void main(String[] args) {
        new Info();
    }
}

// kelas yang di extends oleh subclass
class genre {
    public String getText() {
        return "Default genre description...";
    }
}

// subclas
class medievInfo extends genre {
    @Override
    public String getText() {
        return "1. MEDIEVAL\nA soothing and atmospheric tune that transports you back in time.";
    }
}

class popInfo extends genre {
    @Override
    public String getText() {
        return "2. POP\nA catchy and upbeat song with relatable lyrics.";
    }
}

class phonkInfo extends genre {
    @Override
    public String getText() {
        return "3. PHONK\nLo-fi beat dengan bass dalam bernuansa retro.";
    }
}

class animeInfo extends genre {
    @Override
    public String getText() {
        return "4. ANIME\nEnergetic, emotional, dan penuh petualangan.";
    }
}

class romanceInfo extends genre {
    @Override
    public String getText() {
        return "5. ROMANCE\nSoft, emotional melody yang mellow.";
    }
}

class arabicInfo extends genre {
    @Override
    public String getText() {
        return "6. ARABIC\nMelodi tradisional bercampur modern, eksotis dan megah.";
    }
}
