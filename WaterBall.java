package matematik;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.net.URL;
import java.awt.Image;
import javax.imageio.ImageIO;

 public class WaterBall extends GameEntity {

    private String operation; 
    private int result;       
    private int speed = 2;    
    private Image waterImage;

    public WaterBall(int x, int y, String operation, int result) {
        super(x, y);
        this.operation = operation;
        this.result = result;
        try {
            URL url = getClass().getResource("su.png");
            if (url != null) {
                waterImage = ImageIO.read(url);
            } else {
                System.out.println("WARNING: su.png not found.");
            }
        } catch (Exception e) {
            System.err.println("Error loading water image: " + e.getMessage());
        }
    }

    public void fallDown() { 
        this.y += speed;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw(Graphics g) {
        if (waterImage != null) {
            g.drawImage(waterImage, x, y, width, height, null);
        } else {
            g.setColor(new Color(30, 144, 255));
            g.fillOval(x, y, width, height);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.drawString(operation, x + 5, y + 30);
    }

    public int getResult() { 
        return result;
    }
}
