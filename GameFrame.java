package matematik;

import java.awt.CardLayout;
import javax.swing.*;
import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;


public class GameFrame extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    MenuPanel menuPanel;
    LevelPanel levelPanel;
    GamePanel gamePanel;
    ScorePanel scorePanel;

    private Clip backgroundMusic;

    public GameFrame() {
        setTitle("Math Forest - MySQL Version");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        menuPanel = new MenuPanel(this);
        levelPanel = new LevelPanel(this);
        gamePanel = new GamePanel(this);
        scorePanel = new ScorePanel(this);

        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(levelPanel, "LEVEL_SELECT");
        mainPanel.add(gamePanel, "GAME");
        mainPanel.add(scorePanel, "SCORES");

        add(mainPanel);
        setVisible(true);
    }

    // --- MUSIC CONTROLS ---
    private void startMusic() { 
        try {
            if (backgroundMusic != null && backgroundMusic.isRunning()) {
                return;
            }

            InputStream audioSrc = getClass().getResourceAsStream("/matematik/oyun_muzik.wav");
            if (audioSrc == null) {
                System.out.println("Music file not found! Check src/matematik/oyun_muzik.wav");
                return;
            }

            InputStream bufferedIn = new BufferedInputStream(audioSrc);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);
            backgroundMusic = AudioSystem.getClip();
            backgroundMusic.open(audioStream);
            
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundMusic.start();
        } catch (Exception e) {
            System.err.println("Music play error: " + e.getMessage());
        }
    }

    private void stopMusic() { 
        if (backgroundMusic != null && backgroundMusic.isRunning()) {
            backgroundMusic.stop();
        }
    }

    // --- SCREEN SWITCHING ---
    public void switchScreen(String screenName) { 
        cardLayout.show(mainPanel, screenName);
        
        if (screenName.equals("MENU")) {
            stopMusic();
        }
    }

    public void openScoreScreen() { 
        scorePanel.refreshScores();
        cardLayout.show(mainPanel, "SCORES");
    }

    public void startNewGame(int startLevel) { 
        gamePanel.resetAndStartGame(startLevel);
        cardLayout.show(mainPanel, "GAME");
        gamePanel.requestFocusInWindow();
        
        startMusic();
    }

    public void resumeGame() {
        if (!gamePanel.isGameStarted) {
            startNewGame(1);
        } else {
            cardLayout.show(mainPanel, "GAME");
            gamePanel.startTimer();
            gamePanel.requestFocusInWindow();
            
            startMusic();
        }
    }
}

    

