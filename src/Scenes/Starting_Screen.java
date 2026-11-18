package Scenes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.Timer;

import Elements.Blob;
import Elements.CollisionManager;
import Elements.GameObject;
import Elements.ID;
import Elements.Scene_Skel;

public class Starting_Screen extends Scene_Skel implements ActionListener {

    Window w;
    Timer timer;

    ArrayList<Image> player,enemy,tree,floor;

    ArrayList<GameObject> objects, topLeft, topRight, bottomLeft, bottomRight;

    CollisionManager collisionManager = new CollisionManager();

    public Starting_Screen(Window w) {

        image_assigner();

        objects = new ArrayList<GameObject>();
        objects.add(new Blob(TILE_SIZE, TILE_SIZE, TILE_SIZE, TILE_SIZE, ID.Player, true, player));

        topLeft = new ArrayList<GameObject>();
        topRight = new ArrayList<GameObject>();
        bottomLeft = new ArrayList<GameObject>();
        bottomRight = new ArrayList<GameObject>();
        
        this.w = w;
        timer = new Timer((1000 / 60), this);
        
        timer.start();
    }

    void image_assigner()
    {
        player = new ArrayList<Image>();
        enemy = new ArrayList<Image>();
        tree = new ArrayList<Image>();
        floor = new ArrayList<Image>();
        //rock,water,bush = new ArrayList<Image>();

        player.add(new ImageIcon(getClass().getClassLoader().getResource("player/PLAYER.png")).getImage());

		enemy.add(new ImageIcon(getClass().getClassLoader().getResource("Enemy.png")).getImage());

		//rock,water,bush.add(new ImageIcon(getClass().getClassLoader().getResource("bullet/BULLET-1.png")).getImage());
		//bullet.add(new ImageIcon(getClass().getClassLoader().getResource("bullet/BULLET.png")).getImage());

		tree.add(new ImageIcon(getClass().getClassLoader().getResource("tree/sprite_0.png")).getImage());
		tree.add(new ImageIcon(getClass().getClassLoader().getResource("tree/sprite_1.png")).getImage());
		tree.add(new ImageIcon(getClass().getClassLoader().getResource("tree/sprite_2.png")).getImage());
		tree.add(new ImageIcon(getClass().getClassLoader().getResource("tree/sprite_3.png")).getImage());
		tree.add(new ImageIcon(getClass().getClassLoader().getResource("tree/sprite_4.png")).getImage());
		tree.add(new ImageIcon(getClass().getClassLoader().getResource("tree/sprite_5.png")).getImage());

        floor.add(new ImageIcon(getClass().getClassLoader().getResource("Floor1.png")).getImage());

    }

    protected void draw_On(Graphics g) {

        floor_drawer(g);

        // g.setColor(Color.GREEN);
        // g.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);


        // g.setColor(Color.WHITE);
        // g.drawString("Welcome to the Starting Screen!", SCREEN_WIDTH / 2 - 100, TILE_SIZE * 2);

        for(GameObject x: objects)
        {
            x.draw(g); //Draws all objects

            //Breaks all objects into 4 partitions to reduce number of checks
            if(x.getX()/TILE_SIZE <=12 && x.getY()/TILE_SIZE <= 12)
                topLeft.add(x);
            else if(x.getX()/TILE_SIZE >12 && x.getY()/TILE_SIZE <= 12)
                topRight.add(x);
            else if(x.getX()/TILE_SIZE <=12 && x.getY()/TILE_SIZE > 12)
                bottomLeft.add(x);
            else if(x.getX()/TILE_SIZE >12 && x.getY()/TILE_SIZE > 12)
                bottomRight.add(x);
        }

    }

    void floor_drawer(Graphics g)
    {
        for (int wid = 0; wid < Math.round(SCREEN_WIDTH / TILE_SIZE); wid++) {
			for (int h = 0; h < Math.round(SCREEN_HEIGHT / TILE_SIZE); h++) {
					g.drawImage(floor.get(0),wid * TILE_SIZE, h * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
				}
		}
    }

    void update()
    {
        for(GameObject x: objects)
        {
            x.update();

            if(x.getX()/TILE_SIZE <=12 && x.getY()/TILE_SIZE <= 12)
                collisionManager.verify(x, topLeft);
            else if(x.getX()/TILE_SIZE >12 && x.getY()/TILE_SIZE <= 12)
                collisionManager.verify(x, topRight);
            else if(x.getX()/TILE_SIZE <=12 && x.getY()/TILE_SIZE > 12)
                collisionManager.verify(x, bottomLeft);
            else if(x.getX()/TILE_SIZE >12 && x.getY()/TILE_SIZE > 12)
                collisionManager.verify(x, bottomRight);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        update();
        repaint();   
    }

    
}
