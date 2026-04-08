import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class InamicLvl32 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class InamicLvl32 extends InamiciLvl3
{
    /**
     * Act - do whatever the InamicLvl32 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int ok=0;
    public void act()
    { 
        if(getY()<350 && ok==0)
         {
            setLocation(getX(), getY()+1);
            if(getY()==350)
            {
                  ok=1;
            }
        }
        if(getY()>91 && ok==1)
         {
            setLocation(getX(), getY()-1);
            if(getY()==91)
              {
                  ok=0;
              }
         }
    }
}
