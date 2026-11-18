package Elements;

import java.awt.Image;
import java.util.ArrayList;

public abstract class Animal extends GameObject {

    int futureX, futureY;
    public Animal(int x, int y, int width, int height, ID id, boolean alive, ArrayList<Image> images) {
        super(x, y, width, height, id, alive, images);
    }

    public abstract void look();
    public abstract void brain();

    public void setFutureX(int futureX)
    {
        this.futureX = futureX;
    }

    public void setFutureY(int futureY)
    {
        this.futureY = futureY;
    }

    public int getFutureX()
    {
        return futureX;
    }

    public int getFutureY()
    {
        return futureY;
    }
    
}
