import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import javax.sound.sampled.*;
/* yang kurang
 * - Penambahan encapsulation
 * - Pmebersihan menu running, agar diinput nanti proses yang ditampilkan akan tetap satu
 * - 	                                                             
 */

public class song extends Play{
    String title;
    public song() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
    	Scanner scanner = new Scanner(System.in);
        /*title = "\n1. Allahi Allah Kiya Karo"+"\n2. La Maritza"+"\n3. CobbleStone Village"+"0. Exit";
        artist = "Unknown";*/

    	String theme = "";
    	while (true) {
    	    System.out.print("\nChoose your Theme (NAMA LIST): ");
    	    theme = scanner.next().toUpperCase();

    	    switch (theme) {
    	        case "MEDIEVAL":
    	            System.out.println("""
    	                1. CobbleStone Village - Brandon Fiechter's
    	                2. Rammstein - Sonne
    	                3. Dark Fantasy - Dorian Concept
    	                4. Wild Boar's Inn - Brandon Fiechter's
    	            """);

    	            System.out.print("Choose your Song (Nomor) : ");

    	            try {
    	                int Medievaltheme = scanner.nextInt(); // <- bisa error kalau user ngetik huruf

    	                if (Medievaltheme == 1) {
    	                    new Putar("Medieval Music – Cobblestone Village - Brandon Fiechter's Music.wav");
    	                } else if (Medievaltheme == 2) {
    	                    new Putar("Rammstein - Sonne [SLOWED] Best Part - the_phonkface.wav");
    	                    break;
    	                } else if (Medievaltheme == 3) {
    	                    new Putar("Dark Fantasy Tiktok Song (slowed + reverb) Yamaha - Dorian concept - ANTI.wav");
    	                    break;
    	                } else if (Medievaltheme == 4) {
    	                    new Putar("Medieval Music – Wild Boar's Inn - Brandon Fiechter's Music.wav");
    	                    break;
    	                } else {
    	                    System.out.println("INVALID! Nomor lagu tidak tersedia.");
    	                }

    	            } catch (java.util.InputMismatchException e) {
    	                System.out.println("Input salah! Mohon masukkan nomor lagu, bukan huruf...");
    	                scanner.nextLine(); // bersihkan buffer biar gak error terus
    	            }

    	            break;

    	        case "GAME" :
    	            song2 song2 = new song2();
    	            break;

    	        case "ARABIC":
    	            song3 song3 = new song3();
    	            break;

    	        case "PHONK":
    	            song4 song4 = new song4();
    	            break;

    	        case "ROMANCE":
    	            song6 song6 = new song6();
    	            break;

    	        case "POP":
    	            song7 song7 = new song7();
    	            break;

    	        case "ANIME":
    	            song5 song5 = new song5();
    	            break;

    	        default:
    	            System.out.println("Theme tidak ditemukan! Ketik sesuai nama list yang tersedia.");
    	            break;
    	    
    	    }}
    						}
    class song3 {
    	public song3() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("1. Allahi Allah Kiya Karo"+"\n2. Baraka Allahuma Lakuma");
    	System.out.print("Choose your song : ");
        int Arabictheme = scanner.nextInt();
        
        if (Arabictheme == 1) {
        	new Putar("Maher Zain feat. Irfan Makki - Allahi Allah Kiya Karo  Official Lyric Video.wav");
        }
        else if (Arabictheme == 2) {
        	new Putar("Maher Zain - Baraka Allahu Lakuma  Lirik & Terjemahan - KN_Lirycs.wav");
        }
        
    }}
    	
    class song4{
    	public song4 ()throws UnsupportedAudioFileException, IOException, LineUnavailableException {
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("1. Montagem Xonada - Waguri Kaoruko"+ "\n2. MONTAGEM RUGADA - MAFIA");
    	System.out.print("Choose your song : ");
    	int Phonktheme = scanner.nextInt();
    	if (Phonktheme == 1) {
    		new Putar ("Montagem Xonada  Kaoruko Waguri cover - cheese bob.wav");
    	}
    	else if (Phonktheme == 2) {
    		new Putar ("MONTAGEM RUGADA - MAFIA.wav");
    	}
    }
    }
    	class song2{
        	public song2 ()throws UnsupportedAudioFileException, IOException, LineUnavailableException {
       
        	
        	Scanner scanner = new Scanner(System.in);
        	System.out.println("1. Graze the Roof (In-Game) - Laura Shigihara");
        	System.out.print("Choose your song : ");
        	int Gametheme = scanner.nextInt();
        	if (Gametheme == 1) {
        		new Putar ("Graze the Roof (In-Game) - Laura Shigihara.wav");
        	
        }}}
    
        	class song6 {
        		public song6() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        			Scanner scanner = new Scanner(System.in);
                	System.out.println("1. La Maritza - Sylvie Vartan");
                	System.out.print("Choose your song : ");
                	int Gametheme = scanner.nextInt();
                	if (Gametheme == 1) {
                		new Putar ("Sylvie Vartan - La Maritza (Lyrics).wav");
        		}
        	}}
        		
       class song5 {
    	   public song5() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
   			Scanner scanner = new Scanner(System.in);
           	System.out.println("1. La Maritza - Sylvie Vartan");
           	System.out.print("Choose your song : ");
           	int Animetheme = scanner.nextInt();
           	if (Animetheme == 1) {
           		new Putar ("Sylvie Vartan - La Maritza (Lyrics).wav");
   		}
       }
    }
    	   class song7 {
    		   public song7() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
    	   			Scanner scanner = new Scanner(System.in);
    	           	System.out.println("1. Justin Bieber - Ghost"+"\n2. Sylvie Vartan - La Maritza");
    	           	System.out.print("Choose your song : ");
    	           	int Poptheme = scanner.nextInt();
    	           	if (Poptheme == 1) {
    	           		new Putar ("Justin Bieber - Ghost (Lyrics) - Unique Sound.wav");
    	   		}
    	           	else if (Poptheme == 2) {
    	           		new Putar ("Sylvie Vartan - La Maritza (Lyrics).wav");
    	           	}
    	   
    	   }}
    	   

public void playing() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
	new Putar("Medieval Music – Cobblestone Village - Brandon Fiechter's Music3.wav");
}

public void playing2 () {
	
}
}
/*
 ketika kita ingin menginput di running framework, itu harus otomatis bersih, jadi, inputan kita yang sbeelumnya itu otomatis terhapus
  Encapsulation 1 class, gunakan method setter and getter
 medieval, lagu 1 cobble, back, = bukan kemabli ke menu utqma, tapi malah direct ke isi menu lagu jenis game
  kalian buat menu pilihan untuk back bukan hanya di menu sistem pemutran lagu nya saja, tapi juga di menu yang lainnya
 kalian tambah isi dari setiap jenis lagu*/


