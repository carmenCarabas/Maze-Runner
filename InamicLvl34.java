import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class InamicLvl34 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class InamicLvl34 extends InamiciLvl3
{
    /**
     * Act - do whatever the InamicLvl34 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int ok=0;
    public void act()
    { 
        if(getY()<400 && ok==0)
         {
            setLocation(getX(), getY()+1);
            if(getY()==400)
            {
                  ok=1;
            }
        }
        if(getY()>169 && ok==1)
         {
            setLocation(getX(), getY()-1);
            if(getY()==169)
              {
                  ok=0;
              }
         }
    }
}
