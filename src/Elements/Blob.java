package Elements;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class Blob extends Animal{

    public Blob(int x, int y, int width, int height, ID id, boolean alive, ArrayList<Image> images) {
        super(x, y, width, height, id, alive, images);
    }

    @Override
    public void look() {
    
    }

    @Override
    public void brain() {
        
        setXSpeed(10);
        System.err.println(getX());

    }

    @Override
    public void draw(Graphics g) {

        g.drawImage(getImages().get(0), getX(), getY(), getWidth(), getHeight(), null);

    }

    @Override
    public  void update() {
        brain();
        setX(getX()+getXSpeed());
        setY(getY()+getYSpeed());
    }

    @Override
    protected void attributeAssigning() {
    
    }
    
}
