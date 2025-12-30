package matematik;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import java.util.Random;
import javax.imageio.ImageIO;

public class Boss extends GameEntity {
    private int health;    
    private int maxHealth; 
    private int value;     
    private int level;
    private Image bossImage;
    private Random random = new Random();
    
    private int movementCounter = 0; 

    public Boss(int x, int y, int health, int level) {
        super(x, y);
        this.width = 150; 
        this.height = 150;
        this.health = health;
        this.maxHealth = health;
        this.level = level;
        
        generateNewValue();

        try {
            URL url = getClass().getResource("/matematik/ates.png");
            if (url != null) {
                bossImage = ImageIO.read(url);
            }
        } catch (Exception e) {
            System.out.println("Boss image loading error.");
        }
    }

    public void fallDown() {
        movementCounter++;
        if (movementCounter % 2 == 0) {
            this.y += 1;
        }
    }

    public void generateNewValue() {
        this.value = random.nextInt(50 * level) + 10; 
    }

    public void takeDamage(int damage) {
        this.health -= damage;
    }

    public boolean isDead() { 
        return health <= 0;
    }

    public int getValue() {
        return value;
    }

    @Override
    public void draw(Graphics g) {
        if (bossImage != null) {
            g.drawImage(bossImage, x, y, width, height, null);
        } else {
            g.setColor(Color.RED);
            g.fillOval(x, y, width, height);
        }

        // Health Bar (Can Barı)
        g.setColor(Color.GRAY);
        g.fillRect(x, y - 20, width, 15);
        g.setColor(Color.GREEN);
        int greenBar = (int) (((double) health / maxHealth) * width);
        g.fillRect(x, y - 20, greenBar, 15);
        g.setColor(Color.BLACK);
        g.drawRect(x, y - 20, width, 15);

        // Value Display
        g.setColor(Color.WHITE); 
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString(String.valueOf(value), x + 45, y + 90);
    }
}