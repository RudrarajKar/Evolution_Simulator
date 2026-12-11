package Elements;

import java.awt.Graphics;

import javax.swing.JLabel;

public abstract class Scene_Skel extends JLabel {

    public static final int OG_TILE_SIZE = 16;
    public static final int SCALER = 3;
    public static final int TILE_SIZE = OG_TILE_SIZE * SCALER;
    public static final int ROWS = 16;
    public static final int COLS = 16;

    //Let number of rows = no. of cols = n
    //Tile number = (x+[(y-1)*n])/Tilesize

    public static final int SCREEN_WIDTH = TILE_SIZE * COLS;
    public static final int SCREEN_HEIGHT = TILE_SIZE * ROWS;


    public Scene_Skel() {}

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw_On(g);
    }

    protected abstract void draw_On(Graphics g);
    
}
