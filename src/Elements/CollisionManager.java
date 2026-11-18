package Elements;

import java.util.ArrayList;

public class CollisionManager {

    public void verify(GameObject subject, ArrayList<GameObject> objects)
    {
        for(GameObject temp: objects)
        {
            if(subject.getId()==ID.Player)
            {
                //Checks if future is colliding tree
                if(temp.getId()==ID.Tree || temp.getId() == ID.Rock)
                    {
                        ((Blob)subject).setFutureX(subject.getX());
                        ((Blob)subject).setFutureY(subject.getY());
                    }

                //Checks if future is colliding with enemy
                else if(temp.getId()==ID.Enemy)
                        subject.setHealth(subject.getHealth()-temp.getDamage());
                
                //Checks if future is colliding with fellow blob    
                else if(temp.getId()==ID.Player && temp.isAlive==false)
                    {
                        temp.setAlive(true);
                        temp.isActivatedNow = true;
                    }
            }
        }
    }
}
