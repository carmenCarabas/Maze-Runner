import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class inamic3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class inamic3 extends Inamici
{
    /**
     * Act - do whatever the inamic3 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int ok=0,okimgs=0,okimgf=1;
    public void act()
    { 
        if(getY()<220 && ok==0)
         {
            setLocation(getX(), getY()+1);
            setRotation(90);
            if(getY()==220)
            {
                  ok=1;
            }
         }
        if(getY()>20 && ok==1)
         {
            setLocation(getX(), getY()-1);
            setRotation(270);
            if(getY()==20)
              {
                  ok=0;
              }
         }
        }
}
