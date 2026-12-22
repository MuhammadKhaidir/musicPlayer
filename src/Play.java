import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.*;


class Putar {
   public Putar(String path) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        Scanner scanner = new Scanner(System.in);

        File file = new File(path);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);

        String respon = "";
        while (true) { //loop biar detek
            System.out.println("\nP = Play, S = Stop, R = Reset, B = Back, Q = Quit");
            System.out.print("Enter your choice: ");
            respon = scanner.next().toUpperCase();

            switch (respon) {
                case "PLAY":
                    clip.start();
                    System.out.println("Started");
                    break;
                    
                case "S":
                    clip.stop();
                    System.out.println("Stopped");
                    break;
                    
                case "R":
                    clip.setMicrosecondPosition(0);
                    clip.start();
                    System.out.println("Reset");
                    break;
                    
                case "B":
                    clip.stop();
                    clip.close();
                    System.out.println("Kembali ke menu utama...\n");
                    return; //kluar,balik ke menu utama
                   
                    
                case "Q":
                    clip.close();
                    System.out.println("Keluar dari program...");
                    System.exit(0); //kluar total
                    break;

                default:
                    System.out.println("WRONG INPUT");
            }
        }
        
   }

    
public void GInfo() {
	
}
}
public class Play extends genre{
    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        while (true) { 
            System.out.println("LIST LAGU"+"\n1. Medieval"+"\n2. Game"+"\n3. Arabic"+"\n4. Phonk"+"\n5. Anime"+"\n6. Romance"+"\n7. POP");
            song song1 = new song();
            song song2 = new song();
            song song4 = new song();
            song song3 = new song();
            song song7 = new song();
    }}
        public void GInfo() {
        	System.out.println("hai");
        
	}}