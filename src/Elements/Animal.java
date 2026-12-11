package Elements;

import java.awt.Image;
import java.util.ArrayList;

public abstract class Animal extends GameObject {

    int futureX, futureY;
    int lookRadius=0;

    ArrayList<GameObject> surroundings;
    public Animal(int x, int y, int width, int height, ID id, boolean alive, ArrayList<Image> images,int lookRadius) {
        super(x, y, width, height, id, alive, images);
        this.lookRadius = lookRadius;
        surroundings = new ArrayList<>();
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

    public int getLookRadius() {
        return lookRadius;
    }

    public void setLookRadius(int lookRadius) {
        this.lookRadius = lookRadius;
    }

    public ArrayList<GameObject> getSurroundings() {
        return surroundings;
    }

    public void setSurroundings(ArrayList<GameObject> surroundings) {
        this.surroundings = surroundings;
    }

}
