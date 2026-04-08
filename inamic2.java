import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class inamic2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class inamic2 extends Inamici
{
    /**
     * Act - do whatever the inamic2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
     int ok=0,okimgs=0,okimgf=1;
    public void act()
    { 
        if(getX()>250 && ok==0)
         {
            if(okimgs==0)
            {
                getImage().mirrorHorizontally();
                okimgs=1;
            }
            setLocation(getX()-1, getY());
            if(getX()==250)
              {
                  ok=1;
                  okimgf=0;
              }
         }
        if(getX()<570 && ok==1)
         {
            setLocation(getX()+1, getY());
            if(okimgf==0)
            {
                getImage().mirrorHorizontally();
                okimgf=1;
            }
            if(getX()==570)
            {
                  ok=0;
                  okimgs=0;
            }
         }
        
    }


}
