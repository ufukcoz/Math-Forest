
package matematik;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.*;

 public class ScorePanel extends JPanel {
    GameFrame frame;
    JTabbedPane tabbedPane;

    DefaultListModel<String> modelLvl1, modelLvl2, modelLvl3;
    JList<String> listLvl1, listLvl2, listLvl3;

    public ScorePanel(GameFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout()); 
        setBackground(new Color(44, 62, 80));

        JLabel title = new JLabel("LEADERBOARD", SwingConstants.CENTER); // Liderlik Tablosu
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));

        modelLvl1 = new DefaultListModel<>();
        listLvl1 = createListStyle(modelLvl1);
        
        modelLvl2 = new DefaultListModel<>();
        listLvl2 = createListStyle(modelLvl2);
        
        modelLvl3 = new DefaultListModel<>();
        listLvl3 = createListStyle(modelLvl3);

        tabbedPane.addTab("LEVEL 1", new JScrollPane(listLvl1));
        tabbedPane.addTab("LEVEL 2", new JScrollPane(listLvl2));
        tabbedPane.addTab("LEVEL 3", new JScrollPane(listLvl3));

        add(tabbedPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(44, 62, 80));
        
        JButton backBtn = new JButton("BACK TO MENU");
        backBtn.setFont(new Font("Arial", Font.BOLD, 18));
        backBtn.setBackground(Color.ORANGE);
        backBtn.addActionListener(e -> frame.switchScreen("MENU"));
        bottomPanel.add(backBtn);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JList<String> createListStyle(DefaultListModel<String> model) { // listeTasarimiYap
        JList<String> list = new JList<>(model);
        list.setFont(new Font("Verdana", Font.BOLD, 18));
        list.setBackground(new Color(236, 240, 241));
        list.setFixedCellHeight(40);
        return list;
    }

    public void refreshScores() { // skorlariYenile
        populateData(modelLvl1, 1);
        populateData(modelLvl2, 2);
        populateData(modelLvl3, 3);
    }

    private void populateData(DefaultListModel<String> model, int level) { // verileriDoldur
        model.clear();
        ArrayList<String> scores = DatabaseManager.getLevelScores(level);
        
        if (scores.isEmpty()) {
            model.addElement("No scores yet for this level.");
        } else {
            int rank = 1;
            for (String s : scores) {
                model.addElement(rank + ". " + s);
                rank++;
            }
        }
    } 
}
