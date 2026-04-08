import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class InamicLvl24 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class InamicLvl24 extends InamiciLvl2
{
    /**
     * Act - do whatever the InamicLvl24 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int ok=0,okimgs=0,okimgf=1;
    public void act()
    {
        if(getX()<400 && ok==0)
         {
            setLocation(getX()+1, getY());
            if(okimgf==0)
            {
                getImage().mirrorHorizontally();
                okimgf=1;
            }
            if(getX()==400)
            {
                  ok=1;
                  okimgs=0;
            }
         }
        if(getX()>79 && ok==1)
         {
            if(okimgs==0)
            {
                getImage().mirrorHorizontally();
                okimgs=1;
            }
            setLocation(getX()-1, getY());
            if(getX()==79)
              {
                  ok=0;
                  okimgf=0;
              }
         }
    }
    }
