import javax.swing.*;
import java.awt.*;

public class SongInfo {

    private String title;   // ENCAPSULATION
    private String story;   // ENCAPSULATION

    // CONSTRUCTOR
    public SongInfo(String title, String story) {
        this.title = title;
        this.story = story;
    }

    // GETTER
    public String getTitle() { return title; }

    // POLYMORPHISM: cerita bisa dioverride oleh child class
    public String getStory() {
        return story;
    }

    // Menampilkan info lagu (bisa dipanggil dari GUI)
    public void showStory() {
        JOptionPane.showMessageDialog(null,
            "Judul Lagu: " + title + "\n\n" +
            "Kisah Lagu:\n" + getStory(),
            "Info Lagu",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
