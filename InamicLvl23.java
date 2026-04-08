import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class InamicLvl23 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class InamicLvl23 extends InamiciLvl2
{
    /**
     * Act - do whatever the InamicLvl23 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int ok=0;
    public void act()
    {
        if(getY()<500 && ok==0)
         {
            setLocation(getX(), getY()+1);
            if(getY()==500)
            {
                  ok=1;
            }
        }
        if(getY()>274 && ok==1)
         {
            setLocation(getX(), getY()-1);
            if(getY()==274)
              {
                  ok=0;
              }
         }
    }
}
