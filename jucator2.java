import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class jucator2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class jucator2 extends Actor
{
    /**
     * Act - do whatever the jucator2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
     public void miscare()
    {
        if(Greenfoot.isKeyDown("Up"))
        {
            setLocation(getX(), getY()-3);
            if(lovesteZid()==true)
            {
                setLocation(getX(), getY()+3);
            }
            if(lovesteBlocaj()==true)
            {
                setLocation(getX(), getY()+3);
            }
        }
        if(Greenfoot.isKeyDown("Down"))
        {
            setLocation(getX(), getY()+3);
            if(lovesteZid()==true)
            {
                setLocation(getX(), getY()-3);
            }
            if(lovesteBlocaj()==true)
            {
                setLocation(getX(), getY()-3);
            }
        }
        if(Greenfoot.isKeyDown("Left"))
        {
            setLocation(getX()-3, getY());
            if(lovesteZid()==true)
            {
                setLocation(getX()+3, getY());
            }
            if(lovesteBlocaj()==true)
            {
                setLocation(getX()+3, getY());
            }
        }
        if(Greenfoot.isKeyDown("Right"))
        {
            setLocation(getX()+3, getY());
            if(lovesteZid()==true)
            {
                setLocation(getX()-3, getY());
            }
            if(lovesteBlocaj()==true)
            {
                setLocation(getX()-3, getY());
            }
        }
    }
    public boolean lovesteZid()
    {
        if(isTouching(zid.class)|| isTouching(zid_v.class)|| isTouching(zid_o.class))
         return true;
        else
          return false;
    }
    public boolean lovesteBlocaj()
    {
        if(isTouching(blocaj.class))
         return true;
        else
          return false;
    }
    Level2 sc;
    int ok1=0,ok2=0,ok3=0;
    public void act()
    {
       miscare();
       if(isTouching(recompense2.class))
            {
                removeTouching(recompense2.class);
                sc.scor2+=5;
            }
       if((isTouching(InamicLvl21.class)||isTouching(InamicLvl22.class)||isTouching(InamicLvl23.class)||isTouching(tepi.class)|| isTouching(tepi2.class)) && ok1==0)
            {
                removeTouching(jucator2.class);
                setLocation(932,467);
                getWorld().removeObjects(getWorld().getObjects(viata1.class));
                getWorld().removeObjects(getWorld().getObjects(recompense2.class));
                recompense2 recompense2 = new recompense2();
                getWorld().addObject(recompense2,896,189);
                recompense2 recompense22 = new recompense2();
                getWorld().addObject(recompense22,897,61);
                recompense2 recompense23 = new recompense2();
                getWorld().addObject(recompense23,529,124);
                recompense2 recompense24 = new recompense2();
                getWorld().addObject(recompense24,525,272);
                recompense2 recompense25 = new recompense2();
                getWorld().addObject(recompense25,227,397);
                recompense2 recompense26 = new recompense2();
                getWorld().addObject(recompense26,400,195);
                recompense2 recompense27 = new recompense2();
                getWorld().addObject(recompense27,88,199);
                recompense2 recompense28 = new recompense2();
                getWorld().addObject(recompense28,227,527);
                recompense2 recompense29 = new recompense2();
                getWorld().addObject(recompense29,502,480);
                recompense2 recompense210 = new recompense2();
                getWorld().addObject(recompense210,641,362);
                ok1=1;
                sc.scor2=0;
            }
       if((isTouching(InamicLvl21.class)||isTouching(InamicLvl22.class)||isTouching(InamicLvl23.class)||isTouching(tepi.class)|| isTouching(tepi2.class))&& ok2==0)
            {
                removeTouching(jucator2.class);
                setLocation(932,467);
                getWorld().removeObjects(getWorld().getObjects(viata2.class));
                getWorld().removeObjects(getWorld().getObjects(recompense2.class));
                recompense2 recompense2 = new recompense2();
                getWorld().addObject(recompense2,896,189);
                recompense2 recompense22 = new recompense2();
                getWorld().addObject(recompense22,897,61);
                recompense2 recompense23 = new recompense2();
                getWorld().addObject(recompense23,529,124);
                recompense2 recompense24 = new recompense2();
                getWorld().addObject(recompense24,525,272);
                recompense2 recompense25 = new recompense2();
                getWorld().addObject(recompense25,227,397);
                recompense2 recompense26 = new recompense2();
                getWorld().addObject(recompense26,400,195);
                recompense2 recompense27 = new recompense2();
                getWorld().addObject(recompense27,88,199);
                recompense2 recompense28 = new recompense2();
                getWorld().addObject(recompense28,227,527);
                recompense2 recompense29 = new recompense2();
                getWorld().addObject(recompense29,502,480);
                recompense2 recompense210 = new recompense2();
                getWorld().addObject(recompense210,641,362);
                ok2=1;
                sc.scor2=0;
            }
       if((isTouching(InamicLvl21.class)||isTouching(InamicLvl22.class)||isTouching(InamicLvl23.class)||isTouching(tepi.class)|| isTouching(tepi2.class))&& ok3==0)
            {
                removeTouching(jucator2.class);
                setLocation(932,467);
                getWorld().removeObjects(getWorld().getObjects(viata3.class));
                getWorld().removeObjects(getWorld().getObjects(recompense2.class));
                recompense2 recompense2 = new recompense2();
                getWorld().addObject(recompense2,896,189);
                recompense2 recompense22 = new recompense2();
                getWorld().addObject(recompense22,897,61);
                recompense2 recompense23 = new recompense2();
                getWorld().addObject(recompense23,529,124);
                recompense2 recompense24 = new recompense2();
                getWorld().addObject(recompense24,525,272);
                recompense2 recompense25 = new recompense2();
                getWorld().addObject(recompense25,227,397);
                recompense2 recompense26 = new recompense2();
                getWorld().addObject(recompense26,400,195);
                recompense2 recompense27 = new recompense2();
                getWorld().addObject(recompense27,88,199);
                recompense2 recompense28 = new recompense2();
                getWorld().addObject(recompense28,227,527);
                recompense2 recompense29 = new recompense2();
                getWorld().addObject(recompense29,502,480);
                recompense2 recompense210 = new recompense2();
                getWorld().addObject(recompense210,641,362);
                ok3=1;
                sc.scor2=0;
                Greenfoot.setWorld(new nivelEsuat2());
            }
       if(sc.scor2==50)
       {
           getWorld().removeObjects(getWorld().getObjects(blocaj.class));
            if(isTouching(finish.class))
            {
             sc.scor2=0;
             Greenfoot.setWorld(new nivelCastigat2());
            }
       }
    }    
}

