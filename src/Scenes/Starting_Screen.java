package Scenes;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.Timer;

import Elements.Animal;
import Elements.Blob;
import Elements.CollisionManager;
import Elements.GameObject;
import Elements.ID;
import Elements.Scene_Skel;

public class Starting_Screen extends Scene_Skel implements ActionListener {

    Window w;
    Timer timer;

    ArrayList<Image> player,enemy,tree,floor;

    ArrayList<GameObject>[] objects; // first dimension contains tile number second dimension the list of objects;
    CollisionManager collisionManager = new CollisionManager();

    @SuppressWarnings("unchecked")
    public Starting_Screen(Window w) {

        image_assigner();

        objects = new ArrayList[Scene_Skel.COLS*Scene_Skel.ROWS];
        for(int i =0; i<objects.length; i++)
        {
            objects[i] = new ArrayList<GameObject>();
        }

        playerSpawn();

        // topLeft = new ArrayList<GameObject>();
        // topRight = new ArrayList<GameObject>();
        // bottomLeft = new ArrayList<GameObject>();
        // bottomRight = new ArrayList<GameObject>();
        
        this.w = w;
        timer = new Timer(250, this);
        
        timer.start();
    }

    void playerSpawn()
    {
        Random rnd = new Random();
        int chance = 0;
        for(int i = 0; i < objects.length; i++)
        {
            chance = rnd.nextInt(0,100);
                // System.out.println(chance);
                //if (chance==69 && objects[i][j].size()==0)
                if(chance==69)
                {
                    Blob temp = new Blob(i%ROWS * TILE_SIZE, i/ROWS * TILE_SIZE, TILE_SIZE, TILE_SIZE, ID.Player, true, player,rnd.nextInt(TILE_SIZE, TILE_SIZE*3));
                    objects[i].add(temp);
                }
        }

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
        floor.add(new ImageIcon(getClass().getClassLoader().getResource("Floor2.png")).getImage());

    }

    protected void draw_On(Graphics g) {

        floor_drawer(g);

        // g.setColor(Color.GREEN);
        // g.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);


        // g.setColor(Color.WHITE);
        // g.drawString("Welcome to the Starting Screen!", SCREEN_WIDTH / 2 - 100, TILE_SIZE * 2);


        for(int i=0; i< objects.length; i++)
        {
            for(GameObject x: objects[i])
            {
                x.draw(g); //Draws all objects
                    //tile number starts from zero! so 16*16 map will have 0->255!
                    int num = (x.getX()+((x.getY()+1)*ROWS))/TILE_SIZE; //this equation is very important
                    //System.out.print(x.getX()+" ; "+(x.getY()+1)+"; ");
                    //to find tile number of mid point the equation will be:
                    // num = ((x.getX()+x.getWidth())+(((x.getY()+x.getHeight())+1)*16))/TILE_SIZE
                   // System.out.println("Tile Size: "+num);
            }
        }

    }

    void floor_drawer(Graphics g)
    {
        for (int wid = 0; wid < Math.round(SCREEN_WIDTH / TILE_SIZE); wid++) {
			for (int h = 0; h < Math.round(SCREEN_HEIGHT / TILE_SIZE); h++) {
                    if((wid+h)%2==0)
					    g.drawImage(floor.get(0),wid * TILE_SIZE, h * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
                    if((wid+h)%2!=0)
					    g.drawImage(floor.get(1),wid * TILE_SIZE, h * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
				}
		}
    }

    void update()
    {

        //Asks all objects to evaluate their wanted move
        for(int i = 0; i<objects.length; i++)
        {

            for(GameObject x: objects[i])
            {
                x.update();
            }
        }

        
        for(int i = 0; i<objects.length; i++)
        {
            for(GameObject x: objects[i])
            {
                if(x.getId()==ID.Player || x.getId()==ID.Enemy)
                { 
                    if(((Animal) x).getFutureX()/TILE_SIZE>=0 &&((Animal) x).getFutureX()/TILE_SIZE<Scene_Skel.COLS && ((Animal) x).getFutureY()/TILE_SIZE>=0 &&((Animal) x).getFutureY()/TILE_SIZE<Scene_Skel.ROWS)
                    {

                    }    //collisionManager.verify(x, objects[((Animal) x).getFutureX()/TILE_SIZE][((Animal)x).getFutureY()/TILE_SIZE]);   
                }
            }

            for(GameObject x: objects[i])
            {
                if(x.getId()==ID.Player || x.getId()==ID.Enemy)
                { 
                    if(((Animal) x).getFutureX()/TILE_SIZE>=0 &&((Animal) x).getFutureX()/TILE_SIZE<Scene_Skel.COLS && ((Animal) x).getFutureY()/TILE_SIZE>=0 &&((Animal) x).getFutureY()/TILE_SIZE<Scene_Skel.ROWS)
                     {

                     }  // collisionManager.verify(x, objects[((Animal) x).getFutureX()/TILE_SIZE][((Animal)x).getFutureY()/TILE_SIZE]);   
                }
            }
        }

        for(int i = 0; i<objects.length; i++)
        {
            for(GameObject x: objects[i])
            {
                //Checks if out of boundary of the screen
                if(0 > ((Blob)x).getFutureX() || ((Blob)x).getFutureX()+x.getWidth() > Scene_Skel.SCREEN_WIDTH)
                {    ((Blob)x).setFutureX((((Blob)x).getX()));
                }
                
                if(0 > ((Blob)x).getFutureY() || ((Blob)x).getFutureY()+x.getHeight()>Scene_Skel.HEIGHT)
                {    ((Blob)x).setFutureY(((Blob)x).getY());
                }    

                x.setX(((Blob)x).getFutureX());
                x.setY(((Blob)x).getFutureY());
            }
        }

    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        update();
        repaint();   
    }

    
}
