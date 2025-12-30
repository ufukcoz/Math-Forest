package matematik;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import javax.imageio.ImageIO;

public class GamePanel extends JPanel implements ActionListener {

    GameFrame frame;
    Timer timer;
    Random random = new Random();

    // Lists for Game Objects
    ArrayList<Fireball> fireballs = new ArrayList<>(); //
    ArrayList<WaterBall> waterBalls = new ArrayList<>(); // 
    ArrayList<ScoreEffect> scoreEffects = new ArrayList<>(); // 

    // TREE DATA
    int[] treeX = new int[10];
    boolean[] isTreeBurning = new boolean[10];
    int treeWidth = 80;

    WaterBall selectedBall = null; 
    int score = 0;
    int forestHealth = 100; 
    int level = 1;
    boolean isGameOver = false;
    public boolean isGameStarted = false;

    // --- DATABASE LOCK ---
    boolean scoreSaved = false; 

    // --- BOSS SYSTEM ---
    Boss boss = null;   
    boolean bossActive = false;
    int bossSpawnScore = 200; 
    int bossCooldown = 0;     

    // COMBO
    int comboCounter = 0; 

    // WIND AND SPEED BOOST
    boolean isWindy = false; // ruzgarEsti
    int windCounter = 0;
    boolean isFastMode = false; // ateslerHizli
    int speedCounter = 0;

    Image forestBgImage;
    Image fireEffectImage;

    int ballSpeed = 1;
    int numberRange = 10;
    
    // RAIN BUTTON
    JButton rainBtn;
    int rainDuration = 0;

    final int MAX_FIREBALLS = 4;
    final int MAX_WATERBALLS = 6;

    public GamePanel(GameFrame frame) {
        this.frame = frame;
        setLayout(null);
        setBackground(new Color(135, 206, 250)); // Light Sky Blue
        
        // Focus for ESC key
        setFocusable(true);
        requestFocusInWindow(); 

        try {
            forestBgImage = ImageIO.read(getClass().getResource("/matematik/orman.png"));
            fireEffectImage = ImageIO.read(getClass().getResource("/matematik/ates.png"));
        } catch (Exception e) {
            System.out.println("Image load warning: " + e.getMessage());
        }

        MyMouseListener listener = new MyMouseListener();
        addMouseListener(listener);
        addMouseMotionListener(listener);
        
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    timer.stop();
                    frame.switchScreen("MENU");
                }
            }
        });

        rainBtn = new JButton("RAIN (+20 HP)");
        rainBtn.setBounds(600, 20, 150, 40); 
        rainBtn.setBackground(new Color(30, 144, 255)); 
        rainBtn.setForeground(Color.WHITE); 
        rainBtn.setFocusPainted(false);
        rainBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        rainBtn.setVisible(false); 
        
        rainBtn.addActionListener(e -> triggerRain());
        add(rainBtn);

        timer = new Timer(40, this);
    }
    
    @Override
    public void addNotify() {// Oyun açılır açılmaz klavyenin algılanmasını sağlamak.
        super.addNotify();
        requestFocusInWindow();
    }

    public void resetAndStartGame(int startLevel) { 
        this.level = startLevel; 
        this.score = 0;
        this.forestHealth = 100;
        this.comboCounter = 0;
        this.isGameOver = false;
        this.isGameStarted = true;
        this.scoreSaved = false;
        
        this.bossActive = false;
        this.boss = null;
        this.bossSpawnScore = 200;
        this.bossCooldown = 0;
        
        this.isFastMode = false;
        this.speedCounter = 0;
        this.isWindy = false;
        
        rainBtn.setVisible(false);
        rainDuration = 0;

        this.ballSpeed = 1 + (startLevel / 4);
        this.numberRange = 10 * startLevel;

        fireballs.clear();
        waterBalls.clear();
        scoreEffects.clear();

        for (int i = 0; i < 10; i++) {
            treeX[i] = i * treeWidth;
            isTreeBurning[i] = false;
        }
        
        requestFocusInWindow();
        timer.start();
        spawnFireball();
    }
    
    public void startTimer() { 
        if (!isGameOver) {
            timer.start();
            requestFocusInWindow(); 
        }
    }

    private void triggerRain() { // yagmurYagdir
        if(!isGameOver) {
            forestHealth = Math.min(100, forestHealth + 20);
            for (int i = 0; i < 10; i++) {
                isTreeBurning[i] = false;
            }
            scoreEffects.add(new ScoreEffect(rainBtn.getX(), rainBtn.getY() + 50, "+20 HP", Color.BLUE));
            rainBtn.setVisible(false);
            this.requestFocusInWindow();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isGameOver) {
            gameLoop();
        }
        repaint();
    }

    private void gameLoop() { 
        if (bossCooldown > 0) 
            bossCooldown--;

        // Boss Spawn Logic
        if (!bossActive && bossCooldown <= 0 && score >= bossSpawnScore) {
            bossActive = true;
            boss = new Boss(300, -150, 100 + (level * 20), level);
            
            spawnFireball();
            spawnFireball();
            scoreEffects.add(new ScoreEffect(300, 300, "BOSS INCOMING!", Color.RED));
        }

        if (bossActive && boss != null) {
            boss.fallDown();
            if (boss.getY() >= 450) {
                forestHealth -= 50; 
                bossActive = false;
                boss = null;
                bossSpawnScore = score + 500;
                bossCooldown = 125; 
                scoreEffects.add(new ScoreEffect(300, 300, "BOSS HIT! -50", Color.RED));
                
                if (forestHealth <= 0) {
                    forestHealth = 0;
                    isGameOver = true;
                }
            }
        }
        
        // Rain Button Logic
        if (rainBtn.isVisible()) {
            rainDuration--;
            if (rainDuration <= 0) 
                rainBtn.setVisible(false); 
        } else {
            if (random.nextInt(600) < 1) {
                rainBtn.setVisible(true);
                rainDuration = 125; 
            }
        }
        
        // Speed Boost Logic
        if (isFastMode) {
            speedCounter--;
            if (speedCounter <= 0) 
                isFastMode = false;
        }

        // Update Score Effects
        Iterator<ScoreEffect> itEffect = scoreEffects.iterator();
        while (itEffect.hasNext()) {
            ScoreEffect effect = itEffect.next();
            effect.update();
            if (!effect.isAlive()) itEffect.remove();
        }

        // Update Fireballs
        Iterator<Fireball> itFire = fireballs.iterator();
        while (itFire.hasNext()) {
            Fireball fire = itFire.next();
            
            fire.fallDown();
            if (isFastMode) {
                fire.fallDown(); 
            }

            // Hit Ground Check
            if (fire.getY() >= 500) {
                int hitTreeIndex = fire.getX() / treeWidth;
                if (hitTreeIndex >= 0 && hitTreeIndex < 10) {
                    if (!isTreeBurning[hitTreeIndex]) {
                        isTreeBurning[hitTreeIndex] = true;
                        forestHealth -= 10;
                        if(comboCounter > 0) scoreEffects.add(new ScoreEffect(treeX[hitTreeIndex], 450, "COMBO LOST!", Color.RED));
                        comboCounter = 0;
                        scoreEffects.add(new ScoreEffect(treeX[hitTreeIndex], 480, "-10 HP", Color.RED));
                    }
                }
                itFire.remove();
            }
        }

        // Update WaterBalls
        Iterator<WaterBall> itWater = waterBalls.iterator();
        while (itWater.hasNext()) {
            WaterBall water = itWater.next();
            if (water != selectedBall)
                water.fallDown();
            if (water.getY() >= 520)
                itWater.remove();
        }
        
        // Wind Event
        if (!bossActive && random.nextInt(600) < 1) { 
            isWindy = true;
            windCounter = 125; 
            isFastMode = true;
            speedCounter = 125; 
            forestHealth -= 10;
            scoreEffects.add(new ScoreEffect(20, 150, "WIND! -10", Color.RED));
            if (forestHealth <= 0) isGameOver = true;
        }

        // Game Over Check
        if (forestHealth <= 0) {
            isGameOver = true;
            isGameStarted = false;
            timer.stop();
            
            if (!scoreSaved) {
                DatabaseManager.saveScore("Player", score, this.level);
                scoreSaved = true;
            }
        }

        int fireLimit = bossActive ? 2 : MAX_FIREBALLS;
        
        if (fireballs.size() < fireLimit && random.nextInt(100) < 2)
            spawnFireball();
        if (waterBalls.size() < MAX_WATERBALLS && random.nextInt(100) < 4) 
            spawnWaterBall();
    }

    private void spawnWaterBall() { // yeniSuUret
        int answer = 0;
        boolean targetBoss = false;
        
        if (bossActive && boss != null) {
            if (fireballs.isEmpty() || random.nextInt(100) < 60) targetBoss = true;
        }

        if (targetBoss) {
             answer = boss.getValue();
        } else {
             if (fireballs.isEmpty())
                 return ;
             Fireball target = fireballs.get(random.nextInt(fireballs.size()));
             answer = target.getValue();
        }

        String operation = "";
        int opType = random.nextInt(4);
        switch (opType) {
            case 0: int a = random.nextInt(answer > 0 ? answer : 1); operation = a + " + " + (answer - a);
            break;
            case 1: int b = random.nextInt(10) + 1; operation = (answer + b) + " - " + b; 
            break;
            case 2: 
                ArrayList<Integer> factors = new ArrayList<>();
                for (int i = 2; i <= answer / 2; i++) if (answer % i == 0) factors.add(i);
                if (!factors.isEmpty()) { int c = factors.get(random.nextInt(factors.size())); operation = c + " x " + (answer / c); } 
                else operation = "1 x " + answer; 
                break;
            case 3: int divisor = random.nextInt(5) + 2; operation = (answer * divisor) + " / " + divisor; 
            break;
        }
        int x = random.nextInt(700);
        waterBalls.add(new WaterBall(x, -50, operation, answer));
    }

    private void spawnFireball() { // yeniAtesUret
        int attempts = 0;
        int x = 0;
        boolean collision;
        
        do {
            collision = false;
            
            if (bossActive && boss != null) {
                boolean leftSide = random.nextBoolean();
                if (leftSide) {
                    x = random.nextInt(250); 
                } else {
                    x = random.nextInt(250) + 480; 
                }
            } else {
                x = random.nextInt(700);
            }
            
            Rectangle newBounds = new Rectangle(x, -50, 60, 60);

            for (Fireball fire : fireballs) {
                if (fire.getY() < 150 && fire.getBounds().intersects(newBounds)) {
                    collision = true;
                    break;
                }
            }
            
            attempts++;
        } while (collision && attempts < 100); 

        int value = random.nextInt(numberRange) + 1;
        fireballs.add(new Fireball(x, -50, value, ballSpeed));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int i = 0; i < 10; i++) {
            int drawX = treeX[i];
            if (isWindy) {
                int shake = random.nextInt(6) - 3; 
                drawX += shake;
            }

            if (forestBgImage != null) {
                g.drawImage(forestBgImage, drawX, 500, treeWidth, 100, null);
            } else {
                g.setColor(new Color(34, 139, 34));
                g.fillRect(drawX, 500, treeWidth, 100);
            }
            
            if (isTreeBurning[i]) {
                int flameSize = 50; 
                int flameX = drawX + 15;
                int flameY = 510;

                if (isWindy) {
                    flameSize = 70; 
                    flameX -= 10;
                    flameY -= 10;
                    flameX += (random.nextInt(4) - 2);
                }

                if (fireEffectImage != null) {
                    g.drawImage(fireEffectImage, flameX, flameY, flameSize, flameSize, null);
                } else {
                    g.setColor(Color.ORANGE); 
                    g.fillRect(flameX, flameY, flameSize, flameSize);
                }
            }
        }

        for (Fireball fire : fireballs) fire.draw(g);
        
        if (bossActive && boss != null) {
            boss.draw(g);
        }

        for (WaterBall water : waterBalls) water.draw(g);
        for (ScoreEffect effect : scoreEffects) effect.draw(g);

        
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 20, 30);
        
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Health: " + forestHealth, 20, 60);
        g.drawString("Level: " + level, 20, 90);
        
        if (comboCounter > 1) {
            g.setColor(new Color(155, 89, 182)); 
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Combo: x" + comboCounter, 20, 120);
        }
        
        if (isWindy) {
            g.setColor(new Color(255, 69, 0));
            g.setFont(new Font("Arial", Font.BOLD, 22));
            g.drawString(" WIND BLOWING!", 20, 160);
            g.setFont(new Font("Arial", Font.PLAIN, 10));
            windCounter--;
            if (windCounter <= 0) isWindy = false;
        }
        
        if(isGameOver) {
            g.setColor(new Color(0,0,0,180));
            g.fillRect(0,0,800,600);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 280, 250);
            g.drawString("SCORE: " + score, 320, 300);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press ESC to Exit", 300, 350);
        }
    }

  class MyMouseListener extends MouseAdapter {
        public void mousePressed(MouseEvent e) {
            requestFocusInWindow();
            
            if(isGameOver) return;
            for (WaterBall water : waterBalls) {
                if (water.getBounds().contains(e.getPoint())) {
                    selectedBall = water;
                    break;
                }
            }
        }
        
        public void mouseDragged(MouseEvent e) {
            if (selectedBall != null) {
                int newX = e.getX() - 25;
                int newY = e.getY() - 25;

                if (newX < 0) newX = 0;
                if (newX > 735) newX = 735; 

                if (newY < 0) newY = 0;
                if (newY > 520) newY = 520;

                selectedBall.setPosition(newX, newY);
            }
        }

        public void mouseReleased(MouseEvent e) {
            if (selectedBall != null) {
                boolean hit = false;
                
                if (bossActive && boss != null) {
                     if (selectedBall.getBounds().intersects(boss.getBounds())) {
                         if (selectedBall.getResult() == boss.getValue()) {
                             // CORRECT BOSS HIT
                             boss.takeDamage(20); 
                             comboCounter++;
                             int earnedScore = 20 * comboCounter;
                             score += earnedScore;
                             scoreEffects.add(new ScoreEffect(boss.getX() + 50, boss.getY() + 50, "+" + earnedScore, Color.GREEN));
                             boss.generateNewValue();
                             
                             if (boss.isDead()) {
                                 // BOSS KILLED
                                 bossActive = false;
                                 boss = null;
                                 
                                 bossSpawnScore = score + 500;
                                 bossCooldown = 125; 
                                 
                                 scoreEffects.add(new ScoreEffect(150, 300, "AMAZING!", Color.MAGENTA));
                                 scoreEffects.add(new ScoreEffect(50, 340, "FOREST SAVED FROM DANGER", Color.GREEN));
                                 
                                 forestHealth = Math.min(100, forestHealth + 30); 
                             }
                             hit = true;
                         } else {
                             // WRONG BOSS HIT
                             comboCounter = 0;
                             score -= 10;
                             scoreEffects.add(new ScoreEffect(boss.getX(), boss.getY(), "WRONG!", Color.RED));
                         }
                         waterBalls.remove(selectedBall);
                         selectedBall = null;
                         return; 
                     }
                }

                if (!hit) {
                    Iterator<Fireball> it = fireballs.iterator();
                    while (it.hasNext()) {
                        Fireball fire = it.next();
                        if (selectedBall.getBounds().intersects(fire.getBounds())) {
                            if (selectedBall.getResult() == fire.getValue()) {
                                // CORRECT
                                comboCounter++;
                                int earnedScore = 10 * comboCounter; 
                                score += earnedScore;
                                
                                if (comboCounter > 1) {
                                     scoreEffects.add(new ScoreEffect(fire.getX(), fire.getY() - 30, "Combo x" + comboCounter, Color.MAGENTA));
                                }
                                scoreEffects.add(new ScoreEffect(fire.getX(), fire.getY(), "+" + earnedScore, Color.GREEN));
                                
                                
                                for (int i = 0; i < 10; i++) {
                                    if (isTreeBurning[i]) {
                                        isTreeBurning[i] = false;
                                        break;
                                    }
                                }
                                it.remove();
                                hit = true;
                            } else {
                               
                                comboCounter = 0; 
                                score -= 5;
                                scoreEffects.add(new ScoreEffect(fire.getX(), fire.getY(), "-5", Color.RED));
                            }
                            break;
                        }
                    }
                }
                
                if (hit) waterBalls.remove(selectedBall);
                selectedBall = null;
            }
        }
    }

    class ScoreEffect {
        int x, y;
        String text;
        Color color;
        int life = 40;

        public ScoreEffect(int x, int y, String text, Color color) {
            this.x = x; this.y = y; this.text = text; this.color = color;
        }

        public void update() { y -= 1; life--; }
        public boolean isAlive() { return life > 0; }
        public void draw(Graphics g) {
            if (life > 0) {
                g.setColor(color);
                g.setFont(new Font("Arial", Font.BOLD, 24));
                g.drawString(text, x, y);
            }
        }
    }
}