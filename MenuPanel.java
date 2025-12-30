
package matematik;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MenuPanel extends JPanel {
    GameFrame frame;

    public MenuPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(new Color(44, 62, 80));

        JLabel title = new JLabel("SAVE THE FOREST", SwingConstants.CENTER); // Ormanı Kurtar
        title.setFont(new Font("Verdana", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setBounds(100, 50, 600, 50);
        add(title);

        int btnX = 250;
        int btnW = 300;
        int btnH = 50;
        int startY = 130;
        int gap = 60; 

        // 1. PLAY
        JButton playBtn = createButton("PLAY", Color.ORANGE);
        playBtn.setBounds(btnX, startY, btnW, btnH);
        playBtn.addActionListener(e -> frame.resumeGame());
        add(playBtn);

        // 2. NEW GAME
        JButton newGameBtn = createButton("NEW GAME", new Color(46, 204, 113));
        newGameBtn.setBounds(btnX, startY + gap, btnW, btnH);
        newGameBtn.addActionListener(e -> frame.startNewGame(1));
        add(newGameBtn);

        // 3. LEVELS
        JButton levelsBtn = createButton("LEVELS", new Color(52, 152, 219));
        levelsBtn.setBounds(btnX, startY + gap * 2, btnW, btnH);
        levelsBtn.addActionListener(e -> frame.switchScreen("LEVEL_SELECT"));
        add(levelsBtn);
        
        // 4. SCOREBOARD
        JButton scoreBtn = createButton("SCOREBOARD", new Color(155, 89, 182));
        scoreBtn.setBounds(btnX, startY + gap * 3, btnW, btnH);
        scoreBtn.addActionListener(e -> frame.openScoreScreen());
        add(scoreBtn);

        // 5. EXIT
        JButton exitBtn = createButton("EXIT", new Color(231, 76, 60));
        exitBtn.setBounds(btnX, startY + gap * 4, btnW, btnH);
        exitBtn.addActionListener(e -> System.exit(0));
        add(exitBtn);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        return btn;
    }
}
