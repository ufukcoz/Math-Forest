package matematik;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.imageio.ImageIO;

public class Fireball extends GameEntity {
    private int value; 
    private int speed; 
    private Image fireImage; 

    public Fireball(int x, int y, int value, int speed) {
        super(x, y);
        this.value = value;
        this.speed = speed;
        try {
            
            URL url = getClass().getResource("/matematik/ates.png");
            if (url != null) {
                fireImage = ImageIO.read(url);
            } else {
                System.out.println("WARNING: ates.png not found.");
            }
        } catch (Exception e) {
            System.err.println("Error loading fire image: " + e.getMessage());
        }
    }

    public void fallDown() { // asagiDus
        this.y += speed;
    }

    @Override
    public void draw(Graphics g) {
        if (fireImage != null) {
            g.drawImage(fireImage, x, y, width, height, null);
        } else {
            g.setColor(Color.RED);
            g.fillOval(x, y, width, height);
        }
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(String.valueOf(value), x + 15, y + 33);
    }
    
    public int getValue() { return value; }
}
