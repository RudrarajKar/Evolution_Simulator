package Elements;

import java.util.ArrayList;

public class CollisionManager {
    
    public void verify(GameObject object, ArrayList<GameObject> objects)
    {
        for(GameObject temp: objects)
        {
            if(object.getId()==ID.Player)
            {
                if(((Blob)object).getFutureX()==temp.getX() && ((Blob)object).getFutureY()==temp.getY())
                {
                    if(temp.getId()==ID.Tree || temp.getId() == ID.Rock)
                    {
                        ((Blob)object).setFutureX(object.getX());
                        ((Blob)object).setFutureY(object.getY());
                    }
                    else if(temp.getId()==ID.Enemy)
                    {
                        object.setHealth(object.getHealth()-temp.getDamage());
                        object.setX(((Blob)object).getFutureX());
                        object.setY(((Blob)object).getFutureY());
                    }
                }
            }
        }

    }
}
