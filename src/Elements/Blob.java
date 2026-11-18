package Elements;

import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public class Blob extends Animal{

    public Blob(int x, int y, int width, int height, ID id, boolean alive, ArrayList<Image> images) {
        super(x, y, width, height, id, alive, images);
        this.setFutureX(getX());
        this.setFutureY(getY());
    }

    @Override
    public void look() {
    
    }

    @Override
    public void brain() {
        /*
            Will use all the info like hunger, distance from mate(or any target in general), distance from enemy, and then
            based on the attribute gradient of the particular being decide which action to do (if move then which direction,
            if stay and eat then jst stay and eat etc etc) 
        */
        if(isAlive() && isActivatedNow==false)
        {
            setXSpeed(Scene_Skel.TILE_SIZE); //Arbitrary just for testing
        }   
    }

    @Override
    public void draw(Graphics g) {

        g.drawImage(getImages().get(0), getX(), getY(), getWidth(), getHeight(), null);

    }

    @Override
    public  void update() {
        brain();
        setFutureX(getX()+getXSpeed());
        setFutureY(getY()+getYSpeed());

        if(isActivatedNow)
            isActivatedNow=false;
    }

    @Override
    protected void attributeAssigning(int[][] attribute_parent_1, int[][] attribute_parent_2) {
        


    }
    
}
