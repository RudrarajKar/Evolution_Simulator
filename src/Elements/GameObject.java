package Elements;

import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

public abstract class GameObject {

    public boolean isActivatedNow = false;

    int x, y, width, height, xspeed=0, yspeed=0, health, damage, hunger, energy;
    int[][] attributes = new int[5][10]; // Nature of beings [attribute index][scale of attribute from 0-9 with 0 being least and 9 being most]

    /*
        Types of attributes (and their index):

        Freakiness - 0 More freaky means will go to mate before food
        Eating - 1 More eating means will go to food before mate
        Discover - 2 More discover means will go to explore before anything else
        Collect - 3 More collect means will continue to collect food after full feast to bring to tribe
        Fight - 4 More fight means will try to fight predator, less fight means will try to run away from predator
        Growth Speed - 5 How fast each organism grows
        Fruits bore - 6 (for trees) decides how many fruits each tree will give
        

        Pick - 7 will pick and drop stuff (leading to creaation of weapons that can be carried) --> this is a bit advanced so probably won't use it right now
        

    */
    ID id;
    Image image;
    boolean isAlive;
    ArrayList<Image> images = new ArrayList<Image>();

    protected GameObject(int x, int y, int width, int height, ID id, boolean alive, ArrayList<Image> images) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.id = id;
        this.isAlive = alive;

        for(Image temp: images)
        {
            this.images.add(temp);
        }
        images = null;
    }

    public abstract void draw(Graphics g);
    public  abstract void update();
    protected abstract void attributeAssigning(int[][] attribute_parent_1, int[][] attribute_parent_2);

    public void setX(int x) {
        this.x = x;
    }   

    public void setY(int y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    void setXSpeed(int speed) {
        this.xspeed = speed;
    }

    void setYSpeed(int speed)
    {
        this.yspeed = speed;
    }

    void setHealth(int health) {
        this.health = health;
    }

    void setDamage(int damage) {
        this.damage = damage;
    }

    void setHunger(int hunger) {
        this.hunger = hunger;
    }

    void setEnergy(int energy) {
        this.energy = energy;
    }

    void setAlive(boolean alive) {
        this.isAlive = alive;
    }

    public ArrayList<Image> getImages()
    {
        return images;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    int getXSpeed() {
        return xspeed;
    }

    int getYSpeed()
    {
        return yspeed;
    }

    int getHealth() {
        return health;
    }

    int getDamage() {
        return damage;
    }

    int getHunger() {
        return hunger;
    }

    int getEnergy() {
        return energy;
    }

    public ID getId() {
        return id;
    }

    boolean isAlive() {
        return isAlive;
    }
}
