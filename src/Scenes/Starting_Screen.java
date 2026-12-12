package Scenes;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.Timer;

import Elements.Blob;
import Elements.CollisionManager;
import Elements.GameObject;
import Elements.ID;
import Elements.Scene_Skel;

public class Starting_Screen extends Scene_Skel implements ActionListener {

    //tile number goes from 0, so a 16*16 map goes from 0->255
    // int num = (x.getX()+((x.getY()+1)*ROWS))/TILE_SIZE; -> this equation is very important
    
    Window w;
    Timer timer;

    ArrayList<Image> player,enemy,tree,floor;

    ArrayList<GameObject>[] objects; // first dimension contains tile number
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

        for(int i=0; i< objects.length; i++)
        {
            for(GameObject x: objects[i])
            {
                x.draw(g); //Draws all objects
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
        //Here we will gather all the surroundings for each obj based on its radius and pack them to send 
        //to each obj so that they can decide how and where to move.
        for(int i = 0; i<objects.length; i++)
        {
            for(GameObject x: objects[i])
            {
                if(x.getId()==ID.Player)
                {
                    int objRow = i/ROWS;
                    int objCol = i%COLS;

                    int offset = ((Blob)x).getLookRadius()/TILE_SIZE;

                    System.out.print("Start: ");
                    for(int j = -offset; j<=offset;j++)
                    {
                        for(int k = -offset; k<=offset; k++)
                        {
                            int targetRow = objRow-j, targetCol = objCol-k;

                            if(targetCol==objCol && targetRow==objRow)
                                continue;
                            else if(targetCol>=COLS || targetCol < 0 || targetRow>=ROWS || targetRow<0)
                                continue;
                            else
                            {
                                int targetTile = targetRow*ROWS+targetCol;
                                if(objects[targetTile].size()>0)
                                {
                                    /*
                                    add another boolean in animal class named "collided" if an object in tile a (i.e.
                                    object currently in focus of the loop let's call it alpha) has already
                                    collided with an object in tile b here then during 
                                    an object's (that is in tile b) turn during this loop it will again collide with alpha causing 
                                    things to be updated twice. Instead making it such that if alpha is found here to 
                                    surround with objects in tile b then send list of objs in tile b as part of list of surrounding
                                    objects to alpha and send alpha to all the objects in tile b as part of their surrounding
                                    and then flip a boolean in some way that makes sure that objects in tile b aren't measured again 
                                    and again
                                    */
                                    System.out.print("("+targetTile+") ");
                                }
                                
                            }
                        }
                    }
                    System.out.println(" End");
                    // System.out.println(objRow+";"+objCol+";"+offset);
                }
            }
        }

        //Asks all objects to evaluate their wanted move
        for(int i = 0; i<objects.length; i++)
        {
            for(GameObject x: objects[i])
            {
                x.update();
            }
        }

        //here we will verify the obj's wanted future move for if they are colliding with others

        //here we are checking if it goes outside the map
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

        //updating the "objects" arraylist so that it reflects the actual pos of objs
        updateObjectMap();

    }

    void updateObjectMap()
    {
        //GameObject containing arraylist ko update karate huye:

        //Firstly holding the current one in a temp one;
        ArrayList<GameObject>[] tempHold = new ArrayList[Scene_Skel.ROWS*Scene_Skel.COLS];
        for(int i = 0; i<objects.length;i++)
        {
            tempHold[i] = new ArrayList<GameObject>();
            for(GameObject x: objects[i])
            {
                tempHold[i].add(x);
            }
            objects[i].clear();
        }

        //Secondly adding the objects to their new places in the objects arraylist
        for(int i=0; i<tempHold.length; i++)
        {
            for(GameObject x: tempHold[i])
            {
                objects[(x.getX()+((x.getY()+1)*ROWS))/TILE_SIZE].add(x);
            }
            tempHold[i].clear();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        update();
        repaint();   
    }
    
}
