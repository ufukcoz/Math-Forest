package matematik;

import java.awt.Graphics;
import java.awt.Rectangle;

abstract class GameEntity {

    protected int x, y;
    protected int width = 50;  
    protected int height = 50; 

    public GameEntity(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Rectangle getBounds() { 
        return new Rectangle(x, y, width, height);
    }

    public abstract void draw(Graphics g); 
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}