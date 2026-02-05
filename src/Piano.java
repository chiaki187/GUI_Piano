import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import javax.swing.border.TitledBorder;

public class Piano extends JFrame{
	ImageIcon icon = null;
    JLabel label = new JLabel();
    boolean isRead=false;
    String text11=null;
    String text2=null;
	String text=null;
	JTextArea tf2 = new JTextArea();
	JTextArea tf3 = new JTextArea();
	JButton buttonp=new JButton("play");
	JButton buttonw=new JButton("write");
	JButton buttong = new JButton("楽譜の参照");
	JButton button1 = new JButton(new Ldo());
	JButton button3 = new JButton(new Lmi());
	JButton button8 = new JButton(new Do());
	JButton button9 = new JButton(new Re());
	JButton button2 = new JButton(new Lre());
	JButton button4 = new JButton(new Lfa());
	JButton button5 = new JButton(new Lso());
	JButton button6 = new JButton(new Lra());
	JButton button7 = new JButton(new Lsi());
	JButton button10 = new JButton(new Mi());
	JButton button11 = new JButton(new Fa());
	JButton button12 = new JButton(new So());
	JButton button13 = new JButton(new Ra());
	JButton button14 = new JButton(new Si());
	JButton button15 = new JButton(new Hdo());
	JButton button111 = new JButton(new Sldo());
	JButton button112 = new JButton(new Slre());
	JButton button113 = new JButton(new Slfa());
	JButton button114 = new JButton(new Slso());
	JButton button115 = new JButton(new Slra());
	JButton button116 = new JButton(new Sdo());
	JButton button117 = new JButton(new Sre());
	JButton button118 = new JButton(new Sfa());
	JButton button119 = new JButton(new Sso());
	JButton button120 = new JButton(new Sra());
	JButton button121 = new JButton(new Shdo());
	JButton buttonup = new JButton(new UpTempo());
	JButton buttondown = new JButton(new DownTempo());
	int tempo=400;
	final int Height=200;
	final int Width=40;
	final int fWidth=-10;
	final int setHeight=50;
	final int Bfw=Width/3*2;
	final int Bheight=120;
	private boolean isPalying=false;
	private boolean isKeyPressed1=true;
	private boolean isKeyPressed2=true;
	private boolean isKeyPressed3=true;
	private boolean isKeyPressed4=true;
	private boolean isKeyPressed5=true;
	private boolean isKeyPressed6=true;
	private boolean isKeyPressed7=true;
	private boolean isKeyPressed8=true;
	private boolean isKeyPressed9=true;
	private boolean isKeyPressed10=true;
	private boolean isKeyPressed11=true;
	private boolean isKeyPressed12=true;
	private boolean isKeyPressed13=true;
	private boolean isKeyPressed14=true;
	private boolean isKeyPressed15=true;
	private boolean isKeyPressed111=true;
	private boolean isKeyPressed112=true;
	private boolean isKeyPressed113=true;
	private boolean isKeyPressed114=true;
	private boolean isKeyPressed115=true;
	private boolean isKeyPressed116=true;
	private boolean isKeyPressed117=true;
	private boolean isKeyPressed118=true;
	private boolean isKeyPressed119=true;
	private boolean isKeyPressed120=true;
	private boolean isKeyPressed121=true;
	public static void main(String[] args) {
		Piano p=new Piano("piano");
		p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		p.setSize(600,500);
		p.setVisible(true);
	}
	
	public Piano(String title) {
		super(title);
		enableEvents( AWTEvent.KEY_EVENT_MASK ); 
		
		//メニューバー
		
		JMenuBar menuBar=new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu menu=new JMenu("メニュー");
		menuBar.add(menu);
		
		buttonw.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fileName = JOptionPane.showInputDialog(null, "ファイル名を入力してください。拡張子はつけないでください:", "ファイル名入力", JOptionPane.PLAIN_MESSAGE);
                if (fileName != null && !fileName.trim().isEmpty()) {
                    System.out.println("入力されたファイル名: " + fileName);
                    Write(fileName);
                    // ここでファイル名を使った処理を追加できます
                } else {
                    System.out.println("ファイル名が入力されませんでした。");
                }
            }
        });
		menuBar.add(buttonw);
		
		buttonp.addActionListener(new PlayAction());
		menuBar.add(buttonp);
		
		
        buttong.addActionListener(new LoadFile());
        menuBar.add(buttong);
		
		JMenuItem item;
		
		item=new JMenuItem("説明");
		item.addActionListener(new role());
		menu.add(item);
		
		item=new JMenuItem("キーと鍵盤の位置");
		item.addActionListener(new alpha());
		menu.add(item);
		
		//鍵盤
		// JLayeredPaneの作成
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setLayout(null);
        
        // 鍵盤
        //白鍵
        
        button1.setBounds(fWidth, setHeight, Width, Height); // 位置とサイズを手動で設定
        button1.setBackground(Color.WHITE);
        layeredPane.add(button1, JLayeredPane.DEFAULT_LAYER);
        
        
        button2.setBounds(fWidth+Width, setHeight, Width, Height); // 位置とサイズを手動で設定
        button2.setBackground(Color.WHITE);
        layeredPane.add(button2, JLayeredPane.DEFAULT_LAYER);
        
        
        button3.setBounds(fWidth+Width*2, setHeight, Width, Height); // 位置とサイズを手動で設定
        button3.setBackground(Color.WHITE);
        layeredPane.add(button3, JLayeredPane.DEFAULT_LAYER);
        
        
        button4.setBounds(fWidth+Width*3, setHeight, Width, Height); // 位置とサイズを手動で設定
        button4.setBackground(Color.WHITE);
        layeredPane.add(button4, JLayeredPane.DEFAULT_LAYER);
        
        
        button5.setBounds(fWidth+Width*4, setHeight, Width, Height); // 位置とサイズを手動で設定
        button5.setBackground(Color.WHITE);
        layeredPane.add(button5, JLayeredPane.DEFAULT_LAYER);
        
        
        button6.setBounds(fWidth+Width*5, setHeight, Width, Height); // 位置とサイズを手動で設定
        button6.setBackground(Color.WHITE);
        layeredPane.add(button6, JLayeredPane.DEFAULT_LAYER);
        
        
        button7.setBounds(fWidth+Width*6, setHeight, Width, Height); // 位置とサイズを手動で設定
        button7.setBackground(Color.WHITE);
        layeredPane.add(button7, JLayeredPane.DEFAULT_LAYER);
        
        
        button8.setBounds(fWidth+Width*7, setHeight, Width, Height); // 位置とサイズを手動で設定
        button8.setBackground(Color.WHITE);
        layeredPane.add(button8, JLayeredPane.DEFAULT_LAYER);
        
        
        button9.setBounds(fWidth+Width*8, setHeight, Width, Height); // 位置とサイズを手動で設定
        button9.setBackground(Color.WHITE);
        layeredPane.add(button9, JLayeredPane.DEFAULT_LAYER);
        
        
        button10.setBounds(fWidth+Width*9, setHeight, Width, Height); // 位置とサイズを手動で設定
        button10.setBackground(Color.WHITE);
        layeredPane.add(button10, JLayeredPane.DEFAULT_LAYER);

        
        button11.setBounds(fWidth+Width*10, setHeight, Width, Height); // 位置とサイズを手動で設定
        button11.setBackground(Color.WHITE);
        layeredPane.add(button11, JLayeredPane.DEFAULT_LAYER);
        
        
        button12.setBounds(fWidth+Width*11, setHeight, Width, Height); // 位置とサイズを手動で設定
        button12.setBackground(Color.WHITE);
        layeredPane.add(button12, JLayeredPane.DEFAULT_LAYER);
        
        
        button13.setBounds(fWidth+Width*12, setHeight, Width, Height); // 位置とサイズを手動で設定
        button13.setBackground(Color.WHITE);
        layeredPane.add(button13, JLayeredPane.DEFAULT_LAYER);
        
        
        button14.setBounds(fWidth+Width*13, setHeight, Width, Height); // 位置とサイズを手動で設定
        button14.setBackground(Color.WHITE);
        layeredPane.add(button14, JLayeredPane.DEFAULT_LAYER);
        
        
        button15.setBounds(fWidth+Width*14, setHeight, Width, Height); // 位置とサイズを手動で設定
        button15.setBackground(Color.WHITE);
        layeredPane.add(button15, JLayeredPane.DEFAULT_LAYER);
        		
        
        //黒鍵
        
        button111.setBounds(fWidth+Bfw+Width*0, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button111.setBackground(Color.BLACK);
        layeredPane.add(button111, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置

        
        button112.setBounds(fWidth+Bfw+Width*1, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button112.setBackground(Color.BLACK);
        layeredPane.add(button112, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button113.setBounds(fWidth+Bfw+Width*3, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button113.setBackground(Color.BLACK);
        layeredPane.add(button113, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button114.setBounds(fWidth+Bfw+Width*4, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button114.setBackground(Color.BLACK);
        layeredPane.add(button114, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置

        
        button115.setBounds(fWidth+Bfw+Width*5, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button115.setBackground(Color.BLACK);
        layeredPane.add(button115, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button116.setBounds(fWidth+Bfw+Width*7, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button116.setBackground(Color.BLACK);
        layeredPane.add(button116, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button117.setBounds(fWidth+Bfw+Width*8, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button117.setBackground(Color.BLACK);
        layeredPane.add(button117, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button118.setBounds(fWidth+Bfw+Width*10, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button118.setBackground(Color.BLACK);
        layeredPane.add(button118, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button119.setBounds(fWidth+Bfw+Width*11, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button119.setBackground(Color.BLACK);
        layeredPane.add(button119, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置

        
        button120.setBounds(fWidth+Bfw+Width*12, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button120.setBackground(Color.BLACK);
        layeredPane.add(button120, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        
        button121.setBounds(fWidth+Bfw+Width*14, setHeight, Bfw, Bheight); // 位置とサイズを手動で設定
        button121.setBackground(Color.BLACK);
        layeredPane.add(button121, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置

        //Volume button
        buttonup=new JButton("Tempo Up");
        buttonup.addActionListener(new UpTempo());
        buttonup.setBounds(130, 260, 100, 30); // 位置とサイズを手動で設定
        layeredPane.add(buttonup, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        
        buttondown=new JButton("Tempo Down");
        buttondown.addActionListener(new DownTempo());
        buttondown.setBounds(300, 260, 120, 30); // 位置とサイズを手動で設定
        layeredPane.add(buttondown, JLayeredPane.PALETTE_LAYER); // 上のボタンを前面に配置
        // JLayeredPaneをJFrameに追加
        setContentPane(layeredPane);
        
      
        
        //楽譜入力

        
        tf2.setBorder(new TitledBorder("楽譜"));
        Font font = new Font("MS Gothic", Font.PLAIN, 30); // フォントサイズを変更
        tf2.setFont(font);
        tf2.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                Character.UnicodeBlock block = Character.UnicodeBlock.of(c);
                if (!Character.UnicodeBlock.HIRAGANA.equals(block) &&
                    !Character.UnicodeBlock.KATAKANA.equals(block) &&
                    c != '　') {
                    e.consume(); // 日本語以外の入力を無効にする
                }
              
                
            }
        });
        
        // JTextAreaをJScrollPaneに包む
        JScrollPane scrollPane = new JScrollPane(tf2);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds(0, 300, 600, 100); // 位置とサイズを設定
        layeredPane.add(scrollPane, JLayeredPane.DEFAULT_LAYER);
        
 

        setFocusable(true);
        requestFocusInWindow();

	}
	
	class Ldo extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更
	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("ldo.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	      
	    }
	}
	//黒鍵アクション
	class Sldo extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lsdo.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Slre extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lsre.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Slfa extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lsfa.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Slso extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lsso.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Slra extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lsra.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Sdo extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("sdo.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Sre extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("sre.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Sfa extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("sfa.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Sso extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("sso.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Sra extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("sra.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	class Shdo extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("shdo.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	
	
	//白鍵アクション
	
	class Lre extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lreo.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Lmi extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lmi.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Lfa extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lfa.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Lso extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lso.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Lra extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lra.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Lsi extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("lsi.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	
	
	


	class Do extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("do.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Re extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("re.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Mi extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("mi.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Fa extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更;

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("fa.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class So extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("so.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Ra extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更
	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("ra.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Si extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("si.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	}
	
	class Hdo extends AbstractAction {
	    public void actionPerformed(ActionEvent event) { // パラメーター名を 'event' に変更

	        try {
	            // 音声ファイルのパス
	            File soundFile = new File("hdo.wav");

	            // オーディオ入力ストリームを取得
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

	            // オーディオフォーマットを取得
	            AudioFormat format = audioStream.getFormat();

	            // データラインの情報を取得
	            DataLine.Info info = new DataLine.Info(Clip.class, format);

	            // クリップを取得
	            Clip audioClip = (Clip) AudioSystem.getLine(info);

	            // クリップを開く
	            audioClip.open(audioStream);

	            // 再生
	            audioClip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
	            ex.printStackTrace();
	        }requestFocusInWindow();
	    }
	   

	}
	
	//キーを押し続けても反応しないようにするため
	protected void processKeyEvent( KeyEvent e ) {
	    int id = e.getID();
	    int keyCode=e.getKeyCode();
	    if( id == KeyEvent.KEY_PRESSED ){ 
		      if(keyCode==KeyEvent.VK_Q) {
		    	  if(isKeyPressed1) {
		    		button1.doClick();
		    		isKeyPressed1=false;
		    	  }
		    	}else if(keyCode==KeyEvent.VK_W) {
		    		if(isKeyPressed2) {
			    		button2.doClick();
			    		isKeyPressed2=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_E) {
		    		if(isKeyPressed3) {
			    		button3.doClick();
			    		isKeyPressed3=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_R) {
		    		if(isKeyPressed4) {
			    		button4.doClick();
			    		isKeyPressed4=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_T) {
		    		if(isKeyPressed5) {
			    		button5.doClick();
			    		isKeyPressed5=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_Y) {
		    		if(isKeyPressed6) {
			    		button6.doClick();
			    		isKeyPressed6=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_U) {
		    		if(isKeyPressed7) {
			    		button7.doClick();
			    		isKeyPressed7=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_V) {
		    		if(isKeyPressed8) {
			    		button8.doClick();
			    		isKeyPressed8=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_B) {
		    		if(isKeyPressed9) {
			    		button9.doClick();
			    		isKeyPressed9=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_N) {
		    		if(isKeyPressed10) {
			    		button10.doClick();
			    		isKeyPressed10=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_M) {
		    		if(isKeyPressed11) {
			    		button11.doClick();
			    		isKeyPressed11=false;
			    	  }
		    	}else if(keyCode==44) {
		    		if(isKeyPressed12) {
			    		button12.doClick();
			    		isKeyPressed12=false;
			    	  }
		    	}else if(keyCode==46) {
		    		if(isKeyPressed13) {
			    		button13.doClick();
			    		isKeyPressed13=false;
			    	  }
		    	}else if(keyCode==47) {
		    		if(isKeyPressed14) {
			    		button14.doClick();
			    		isKeyPressed14=false;
			    	  }
		    	}else if(keyCode==92) {
		    		if(isKeyPressed15) {
			    		button15.doClick();
			    		isKeyPressed15=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_2) {
		    		if(isKeyPressed111) {
			    		button111.doClick();
			    		isKeyPressed111=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_3) {
		    		if(isKeyPressed112) {
			    		button112.doClick();
			    		isKeyPressed112=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_5) {
		    		if(isKeyPressed113) {
			    		button113.doClick();
			    		isKeyPressed113=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_6) {
		    		if(isKeyPressed114) {
			    		button114.doClick();
			    		isKeyPressed114=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_7) {
		    		if(isKeyPressed115) {
			    		button115.doClick();
			    		isKeyPressed115=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_G) {
		    		if(isKeyPressed116) {
			    		button116.doClick();
			    		isKeyPressed116=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_H) {
		    		if(isKeyPressed117) {
			    		button117.doClick();
			    		isKeyPressed117=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_K) {
		    		if(isKeyPressed118) {
			    		button118.doClick();
			    		isKeyPressed118=false;
			    	  }
		    	}else if(keyCode==KeyEvent.VK_L) {
		    		if(isKeyPressed119) {
			    		button119.doClick();
			    		isKeyPressed119=false;
			    	  }
		    	}else if(keyCode==59) {
		    		if(isKeyPressed120) {
			    		button120.doClick();
			    		isKeyPressed120=false;
			    	  }
		    	}else if(keyCode==93) {
		    		if(isKeyPressed121) {
			    		button121.doClick();
			    		isKeyPressed121=false;
			    	  }
		    	}
		    }
	    if( id == KeyEvent.KEY_RELEASED ){
	    	if(keyCode==KeyEvent.VK_Q) {
	    		isKeyPressed1=true;
	    	}else if(keyCode==KeyEvent.VK_W) {
	    		isKeyPressed2=true;
	    	}else if(keyCode==KeyEvent.VK_E) {
	    		isKeyPressed3=true;
	    	}else if(keyCode==KeyEvent.VK_R) {
	    		isKeyPressed4=true;
	    	}else if(keyCode==KeyEvent.VK_T) {
	    		isKeyPressed5=true;
	    	}else if(keyCode==KeyEvent.VK_Y) {
	    		isKeyPressed6=true;
	    	}else if(keyCode==KeyEvent.VK_U) {
	    		isKeyPressed7=true;
	    	}else if(keyCode==KeyEvent.VK_V) {
	    		isKeyPressed8=true;
	    	}else if(keyCode==KeyEvent.VK_B) {
	    		isKeyPressed9=true;
	    	}else if(keyCode==KeyEvent.VK_N) {
	    		isKeyPressed10=true;
	    	}else if(keyCode==KeyEvent.VK_M) {
	    		isKeyPressed11=true;
	    	}else if(keyCode==44) {
	    		isKeyPressed12=true;
	    	}else if(keyCode==46) {
	    		isKeyPressed13=true;
	    	}else if(keyCode==47) {
	    		isKeyPressed14=true;
	    	}else if(keyCode==92) {
	    		isKeyPressed15=true;
	    	}else if(keyCode==KeyEvent.VK_2) {
	    		isKeyPressed111=true;
	    	}else if(keyCode==KeyEvent.VK_3) {
	    		isKeyPressed112=true;
	    	}else if(keyCode==KeyEvent.VK_5) {
	    		isKeyPressed113=true;
	    	}else if(keyCode==KeyEvent.VK_6) {
	    		isKeyPressed114=true;
	    	}else if(keyCode==KeyEvent.VK_7) {
	    		isKeyPressed115=true;
	    	}else if(keyCode==KeyEvent.VK_G) {
	    		isKeyPressed116=true;
	    	}else if(keyCode==KeyEvent.VK_H) {
	    		isKeyPressed117=true;
	    	}else if(keyCode==KeyEvent.VK_K) {
	    		isKeyPressed118=true;
	    	}else if(keyCode==KeyEvent.VK_L) {
	    		isKeyPressed119=true;
	    	}else if(keyCode==59) {
	    		isKeyPressed120=true;
	    	}else if(keyCode==93) {
	    		isKeyPressed121=true;
	    	}

	    }

	  }
	
	//playが押されたとき
	class PlayAction extends AbstractAction {
		private int counter = 0;
	    private Timer timer;
		
        public void actionPerformed( ActionEvent e ){
        	if(isRead) {
        		text=text2;
        	}else {
        		text = tf2.getText();
        	}
    
        	String[] array = text.split("");
            
            // 1秒間隔でbutton7を3回押すタイマーを設定
            timer = new Timer(tempo, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (counter < array.length) {
                    	if(array[counter].equals("ド")) {
                    		button1.doClick();
                    	}else if(array[counter].equals("レ")) {
                    		button2.doClick();
                    	}else if(array[counter].equals("ミ")) {
                    		button3.doClick();
                    	}else if(array[counter].equals("フ")) {
                    		button4.doClick();
                    	}else if(array[counter].equals("ソ")) {
                    		button5.doClick();
                    	}else if(array[counter].equals("ラ")) {
                    		button6.doClick();
                    	}else if(array[counter].equals("シ")) {
                    		button7.doClick();
                    	}else if(array[counter].equals("ど")) {
                    		button8.doClick();
                    	}else if(array[counter].equals("れ")) {
                    		button9.doClick();
                    	}else if(array[counter].equals("み")) {
                    		button10.doClick();
                    	}else if(array[counter].equals("ふ")) {
                    		button11.doClick();
                    	}else if(array[counter].equals("そ")) {
                    		button12.doClick();
                    	}else if(array[counter].equals("ら")) {
                    		button13.doClick();
                    	}else if(array[counter].equals("し")) {
                    		button14.doClick();
                    	}else if(array[counter].equals("と")) {
                    		button15.doClick();
                    	}else if(array[counter].equals("カ")) {
                    		button111.doClick();
                    	}else if(array[counter].equals("キ")) {
                    		button112.doClick();
                    	}else if(array[counter].equals("ク")) {
                    		button113.doClick();
                    	}else if(array[counter].equals("ケ")) {
                    		button114.doClick();
                    	}else if(array[counter].equals("コ")) {
                    		button115.doClick();
                    	}else if(array[counter].equals("か")) {
                    		button116.doClick();
                    	}else if(array[counter].equals("き")) {
                    		button117.doClick();
                    	}else if(array[counter].equals("く")) {
                    		button118.doClick();
                    	}else if(array[counter].equals("け")) {
                    		button119.doClick();
                    	}else if(array[counter].equals("こ")) {
                    		button120.doClick();
                    	}else if(array[counter].equals("が")) {
                    		button121.doClick();
                    	}
                    
                        counter++;
                    } else {
                        timer.stop();
                        counter=0;
                        isRead=false;
                    }
                }
            });

            // タイマーを開始
            timer.start();
           
        }
      }
   
	
	//楽譜ファイルの読み込み
	 class LoadFile extends AbstractAction {
	        public void actionPerformed( ActionEvent e ){
	          JFileChooser fileChooser = new JFileChooser( "." ); // カレントディレクトリを指定してファイルチューザを生成
	          fileChooser.setFileSelectionMode( JFileChooser.FILES_ONLY ); // モードを設定
	          fileChooser.setDialogTitle( "画像選択" ); // タイトルを指定

	          int ret = fileChooser.showOpenDialog( label); // ダイアログを開く

	          if( ret != JFileChooser.APPROVE_OPTION ) return; // 選ばれていなければ

	          String fileName = fileChooser.getSelectedFile().getAbsolutePath(); // 選ばれていればそのファイルのパスを得る
	          read(fileName);
	        }
	      }
	    
	    //ファイルから文字列抽出
	    public void read(String filename) {
	    	String text=null;
	    	try {
	            BufferedReader reader = new BufferedReader(new FileReader(filename));
	            String line;
	            while ((line = reader.readLine()) != null) {
	            	text=text+line;
	            }
	            reader.close();
	            text2=text;
	            isRead=true;
	            buttonp.doClick();
	        } catch (FileNotFoundException e) {
	            System.out.println(filename + "が見つかりません。");
	        } catch (IOException e) {
	            System.out.println(e);
	        }
	    	
	    }

	    public void Write(String fileName){
	    	try {
                PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName+".txt")));
                text=tf2.getText();
                writer.print(text);
 
                writer.close();
            } catch (IOException ee) {
                System.out.println(ee);
            }
        }
	    
	    //キー入力の方法
	    class alpha extends AbstractAction {
	        public void actionPerformed( ActionEvent e ){
	        	 JFrame imageFrame = new JFrame("Image Window");
	             ImageIcon imageIcon = new ImageIcon("alpha.png");
	             JLabel imageLabel = new JLabel(imageIcon);
	             imageFrame.add(imageLabel);
	             imageFrame.pack();
	             imageFrame.setLocation(600, 0);
	             imageFrame.setVisible(true);
	        }
	      }
	    
	    //使いかた説明
	    class role extends AbstractAction{
	    	public void actionPerformed(ActionEvent e) {
	    		JFrame imageFrame=new JFrame("Image Window");
	    		ImageIcon imageIcon=new ImageIcon("role.png");
	    		JLabel imageLabel=new JLabel(imageIcon);
	    		imageFrame.add(imageLabel);
	    		imageFrame.pack();
	    		imageFrame.setLocation(600,0);
	    		imageFrame.setVisible(true);
	    		
	    	}
	    }
	    
	    
	  //テンポの速度変更
	    class UpTempo extends AbstractAction {
	        public void actionPerformed( ActionEvent e ){
	        	 if(tempo>=100) {
		        	  tempo-=50;
		        	}
	        	 System.out.println("テンポが"+tempo+"に変更されました。");
	        }
	      }
	    class DownTempo extends AbstractAction {
	        public void actionPerformed( ActionEvent e ){
	        	tempo+=50;
	        	 System.out.println("テンポが"+tempo+"に変更されました。");
	        }
	      } 

	        
}


