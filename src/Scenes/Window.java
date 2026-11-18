package Scenes;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;
import Elements.Scene_Skel;

public class Window extends JFrame implements KeyListener, MouseListener {

    KeyEvent keyEvent;
    MouseEvent mouseEvent;

    public Window() {
        setTitle("My Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        this.add(new Starting_Screen(this));
        setSize(Scene_Skel.SCREEN_WIDTH + (Scene_Skel.TILE_SIZE/2), Scene_Skel.SCREEN_HEIGHT + Scene_Skel.TILE_SIZE);
        setLocationRelativeTo(null);
        this.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        keyEvent = e;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        keyEvent = null;
    }


    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        mouseEvent = e;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        mouseEvent = e;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        mouseEvent = null;
    }
    
}
