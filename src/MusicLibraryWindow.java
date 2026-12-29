import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;
import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import Library.ProgressBar;

public class MusicLibraryWindow extends JFrame {
    private static final String[] DEFAULTS = {"POP","MEDIEVAL","PHONK","ANIME","ARABIC","ROMANCE","ROCK"};
    private static final String[] AUDIO = {"wav","aif","aiff","au"};
    private final GUI parent;
    private final DefaultListModel<String> folderData = new DefaultListModel<>();
    private final DefaultListModel<File> songData = new DefaultListModel<>();
    private final JList<String> folders = new JList<>(folderData);
    private final JList<File> songs = new JList<>(songData);
    private final JLabel location = new JLabel(), playing = new JLabel("No song selected");
    private final ProgressBar progress = new ProgressBar();
    private Path root;
    private Clip clip;

    public MusicLibraryWindow(GUI parent) {
        this.parent=parent; root=loadLocation(); setTitle("My Music Library"); setSize(820,540);
        setMinimumSize(new Dimension(700,450)); setLocationRelativeTo(parent.frame); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        buildUI(); addWindowListener(new WindowAdapter(){@Override public void windowClosed(WindowEvent e){closeClip();parent.frame.setVisible(true);}});
        try{Files.createDirectories(root);defaultsIfEmpty();refreshFolders(null);}catch(Exception ex){error("Cannot open library",ex);}
    }
    private void buildUI(){
        JPanel all=new JPanel(new BorderLayout(8,8)); all.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JPanel head=new JPanel(new BorderLayout(8,4)); JLabel title=new JLabel("MY MUSIC LIBRARY"); title.setFont(new Font("Segoe UI",Font.BOLD,20));
        location.setText(root.toString()); JPanel labels=new JPanel(new GridLayout(2,1));labels.add(title);labels.add(location);
        JButton change=new JButton("Change location");change.addActionListener(e->chooseLocation());head.add(labels);head.add(change,BorderLayout.EAST);all.add(head,BorderLayout.NORTH);
        JPanel left=new JPanel(new BorderLayout(5,5));left.setBorder(BorderFactory.createTitledBorder("Folders"));
        folders.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);folders.addListSelectionListener(e->{if(!e.getValueIsAdjusting())refreshSongs();});left.add(new JScrollPane(folders));
        JPanel fb=new JPanel(new GridLayout(1,3,4,0));JButton addF=new JButton("New"),renF=new JButton("Rename"),delF=new JButton("Delete");
        addF.addActionListener(e->addFolder());renF.addActionListener(e->renameFolder());delF.addActionListener(e->deleteFolder());fb.add(addF);fb.add(renF);fb.add(delF);left.add(fb,BorderLayout.SOUTH);
        JPanel right=new JPanel(new BorderLayout(5,5));right.setBorder(BorderFactory.createTitledBorder("Songs"));
        songs.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);songs.setCellRenderer((l,f,i,s,focus)->{JLabel x=new JLabel(strip(f.getName()));x.setOpaque(true);x.setBorder(BorderFactory.createEmptyBorder(4,8,4,8));x.setBackground(s?l.getSelectionBackground():l.getBackground());x.setForeground(s?l.getSelectionForeground():l.getForeground());return x;});
        songs.addMouseListener(new MouseAdapter(){@Override public void mouseClicked(MouseEvent e){if(e.getClickCount()==2)playSong();}});right.add(new JScrollPane(songs));
        JPanel sb=new JPanel(new FlowLayout(FlowLayout.LEFT,5,0));JButton addS=new JButton("Add songs"),renS=new JButton("Rename"),delS=new JButton("Remove");
        addS.addActionListener(e->importSongs());renS.addActionListener(e->renameSong());delS.addActionListener(e->deleteSong());sb.add(addS);sb.add(renS);sb.add(delS);right.add(sb,BorderLayout.SOUTH);
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,left,right);split.setResizeWeight(.28);split.setDividerLocation(220);all.add(split,BorderLayout.CENTER);
        JPanel player=new JPanel(new BorderLayout(5,4));player.setBorder(BorderFactory.createTitledBorder("Player"));JPanel top=new JPanel(new BorderLayout());top.add(playing);
        JPanel controls=new JPanel(new FlowLayout(FlowLayout.RIGHT,5,0));JButton play=new JButton("Play / Pause"),stop=new JButton("Stop");play.addActionListener(e->togglePlay());stop.addActionListener(e->stopPlay());controls.add(play);controls.add(stop);top.add(controls,BorderLayout.EAST);player.add(top,BorderLayout.NORTH);
        progress.setPreferredSize(new Dimension(650,28));JPanel bar=new JPanel(new BorderLayout(5,0));bar.add(progress);bar.add(progress.getTimeLabel(),BorderLayout.EAST);player.add(bar);progress.getTitleLabel().setVisible(false);all.add(player,BorderLayout.SOUTH);setContentPane(all);
    }
    private Path loadLocation(){Path p=Paths.get(System.getProperty("user.home"),".musicplayer","library.properties");Properties x=new Properties();try(InputStream in=Files.exists(p)?Files.newInputStream(p):null){if(in!=null)x.load(in);String s=x.getProperty("library.location","").trim();if(!s.isEmpty())return Paths.get(s);}catch(Exception ignored){}return Paths.get(System.getProperty("user.home"),"MusicPlayerLibrary");}
    private void saveLocation()throws IOException{Path p=Paths.get(System.getProperty("user.home"),".musicplayer","library.properties");Files.createDirectories(p.getParent());Properties x=new Properties();x.setProperty("library.location",root.toAbsolutePath().toString());try(OutputStream out=Files.newOutputStream(p)){x.store(out,"Music Player library");}}
    private void defaultsIfEmpty()throws IOException{File[] d=root.toFile().listFiles(File::isDirectory);File[] f=root.toFile().listFiles(File::isFile);if((d==null||d.length==0)&&(f==null||f.length==0))for(String s:DEFAULTS)Files.createDirectories(root.resolve(s));}
    private void chooseLocation(){JFileChooser c=new JFileChooser(root.toFile());c.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);if(c.showOpenDialog(this)!=JFileChooser.APPROVE_OPTION)return;try{root=c.getSelectedFile().toPath().toAbsolutePath();Files.createDirectories(root);defaultsIfEmpty();saveLocation();location.setText(root.toString());refreshFolders(null);}catch(Exception e){error("Cannot change location",e);}}
    private void refreshFolders(String selected){folderData.clear();File[] d=root.toFile().listFiles(File::isDirectory);if(d!=null){Arrays.sort(d,Comparator.comparing(File::getName,String.CASE_INSENSITIVE_ORDER));for(File f:d)folderData.addElement(f.getName());}if(!folderData.isEmpty()){int i=0;if(selected!=null)for(int n=0;n<folderData.size();n++)if(folderData.get(n).equalsIgnoreCase(selected))i=n;folders.setSelectedIndex(i);}else songData.clear();}
    private void refreshSongs(){songData.clear();String s=folders.getSelectedValue();if(s==null)return;File[] fs=root.resolve(s).toFile().listFiles(f->f.isFile()&&supported(f.toPath()));if(fs==null)return;Arrays.sort(fs,Comparator.comparing(File::getName,String.CASE_INSENSITIVE_ORDER));for(File f:fs)songData.addElement(f);}
    private void addFolder(){String s=JOptionPane.showInputDialog(this,"Folder name:");if(s==null)return;String n=clean(s);if(n.isEmpty())return;try{Path p=root.resolve(n);if(Files.exists(p)){JOptionPane.showMessageDialog(this,"Folder already exists.");return;}Files.createDirectory(p);refreshFolders(n);}catch(Exception e){error("Cannot create folder",e);}}
    private void renameFolder(){String old=folders.getSelectedValue();if(old==null)return;String s=JOptionPane.showInputDialog(this,"New folder name:",old);if(s==null)return;String n=clean(s);if(n.isEmpty()||n.equals(old))return;try{Path p=root.resolve(n);if(Files.exists(p)){JOptionPane.showMessageDialog(this,"Folder already exists.");return;}Files.move(root.resolve(old),p);refreshFolders(n);}catch(Exception e){error("Cannot rename folder",e);}}
    private void deleteFolder(){String n=folders.getSelectedValue();if(n==null||JOptionPane.showConfirmDialog(this,"Delete '"+n+"' and all songs inside?","Delete folder",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;try(Stream<Path>s=Files.walk(root.resolve(n))){for(Path p:s.sorted(Comparator.reverseOrder()).collect(Collectors.toList()))Files.deleteIfExists(p);refreshFolders(null);}catch(Exception e){error("Cannot delete folder",e);}}
    private void importSongs(){String folder=folders.getSelectedValue();if(folder==null){JOptionPane.showMessageDialog(this,"Select a folder first.");return;}JFileChooser c=new JFileChooser();c.setMultiSelectionEnabled(true);c.setFileFilter(new FileNameExtensionFilter("Audio files (WAV, AIFF, AU)",AUDIO));if(c.showOpenDialog(this)!=JFileChooser.APPROVE_OPTION)return;File[] fs=c.getSelectedFiles();if(fs.length==0&&c.getSelectedFile()!=null)fs=new File[]{c.getSelectedFile()};for(File f:fs){if(!supported(f.toPath()))continue;String s=JOptionPane.showInputDialog(this,"Name this song:",strip(f.getName()));if(s==null)continue;String n=clean(s);if(n.isEmpty())continue;try{Files.copy(f.toPath(),unique(root.resolve(folder),n,ext(f.getName())),StandardCopyOption.COPY_ATTRIBUTES);}catch(Exception e){error("Cannot import "+f.getName(),e);}}refreshSongs();}
    private void renameSong(){File f=songs.getSelectedValue();if(f==null)return;String s=JOptionPane.showInputDialog(this,"New song name:",strip(f.getName()));if(s==null)return;String n=clean(s);if(n.isEmpty()||n.equals(strip(f.getName())))return;try{Files.move(f.toPath(),unique(f.toPath().getParent(),n,ext(f.getName())));refreshSongs();}catch(Exception e){error("Cannot rename song",e);}}
    private void deleteSong(){File f=songs.getSelectedValue();if(f==null||JOptionPane.showConfirmDialog(this,"Remove '"+f.getName()+"' from this library?","Remove song",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;try{if(clip!=null&&playing.getText().equals(strip(f.getName())))closeClip();Files.deleteIfExists(f.toPath());refreshSongs();}catch(Exception e){error("Cannot remove song",e);}}
    private void playSong(){File f=songs.getSelectedValue();if(f==null)return;try{closeClip();try(AudioInputStream in=AudioSystem.getAudioInputStream(f)){clip=AudioSystem.getClip();clip.open(in);}playing.setText(strip(f.getName()));progress.setSongTitle(playing.getText());progress.getTitleLabel().setVisible(true);progress.getTimeLabel().setVisible(true);progress.bindClip(clip);if(GUI.isLooping)clip.loop(Clip.LOOP_CONTINUOUSLY);clip.start();}catch(Exception e){closeClip();JOptionPane.showMessageDialog(this,"Playback supports WAV, AIFF and AU files.\n"+e.getMessage(),"Playback error",JOptionPane.ERROR_MESSAGE);}}
    private void togglePlay(){if(clip==null||!clip.isOpen())playSong();else if(clip.isRunning())clip.stop();else{if(GUI.isLooping)clip.loop(Clip.LOOP_CONTINUOUSLY);clip.start();}}
    private void stopPlay(){if(clip!=null&&clip.isOpen()){clip.stop();clip.setMicrosecondPosition(0);}}
    private void closeClip(){if(clip!=null){try{clip.stop();clip.close();}catch(Exception ignored){}clip=null;}}
    private boolean supported(Path p){String x=ext(p.getFileName().toString()).toLowerCase(Locale.ROOT);for(String a:AUDIO)if(a.equals(x))return true;return false;}
    private static String ext(String s){int i=s.lastIndexOf('.');return i<0?"":s.substring(i+1);}
    private static String strip(String s){int i=s.lastIndexOf('.');return i<=0?s:s.substring(0,i);}
    private static String clean(String s){return s.trim().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]","_");}
    private static Path unique(Path d,String n,String e){String x=e.isEmpty()?"":"."+e;Path p=d.resolve(n+x);int i=2;while(Files.exists(p))p=d.resolve(n+" ("+i+++ ")"+x);return p;}
    private void error(String s,Exception e){JOptionPane.showMessageDialog(this,s+":\n"+e.getMessage(),"Music Library",JOptionPane.ERROR_MESSAGE);}
}