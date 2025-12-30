package matematik;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;


public class LevelPanel extends JPanel {
    GameFrame frame;

    public LevelPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(new Color(142, 68, 173)); 

        JLabel title = new JLabel("SELECT LEVEL", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 35));
        title.setForeground(Color.WHITE);
        title.setBounds(200, 50, 400, 50);
        add(title);

        JButton lvl1 = createButton("LEVEL 1 (Easy)", 150, 1);
        JButton lvl2 = createButton("LEVEL 2 (Medium)", 220, 2);
        JButton lvl3 = createButton("LEVEL 3 (Hard)", 290, 3);
        
        add(lvl1);
        add(lvl2);
        add(lvl3);

        JButton backBtn = new JButton("GO BACK");
        backBtn.setBounds(300, 400, 200, 40);
        backBtn.addActionListener(e -> frame.switchScreen("MENU"));
        add(backBtn);
    }

    private JButton createButton(String text, int y, int level) {
        JButton btn = new JButton(text);
        btn.setBounds(250, y, 300, 50);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(Color.ORANGE);
        btn.setForeground(Color.BLACK);
        btn.addActionListener(e -> frame.startNewGame(level)); 
        return btn;
    }
}
