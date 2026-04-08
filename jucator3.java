import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class jucator2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class jucator3 extends Actor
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
        if(isTouching(blocaj_v.class))
         return true;
        else
          return false;
    }
    Level3 sc;
    int ok1=0,ok2=0,ok3=0;
    public void act()
    {
       miscare();
       if(isTouching(recompense3.class))
            {
                removeTouching(recompense3.class);
                sc.scor3+=5;
            }
       if((isTouching(InamicLvl31.class)||isTouching(InamicLvl32.class)||isTouching(InamicLvl33.class)||isTouching(InamicLvl34.class)
       ||isTouching(InamicLvl35.class)||isTouching(zidOtravit.class)||isTouching(zidOtravit_v.class)||isTouching(zidOtravit_o.class)
       ||isTouching(tepi.class)|| isTouching(tepi2.class)) && ok1==0)
            {
                removeTouching(jucator3.class);
                setLocation(912,36);
                getWorld().removeObjects(getWorld().getObjects(viata1.class));
                getWorld().removeObjects(getWorld().getObjects(recompense2.class));
                recompense3 recompense3 = new recompense3();
                getWorld().addObject(recompense3,776,132);
                recompense3 recompense32 = new recompense3();
                getWorld().addObject(recompense32,545,28);
                recompense3 recompense33 = new recompense3();
                getWorld().addObject(recompense33,138,101);
                recompense3 recompense34 = new recompense3();
                getWorld().addObject(recompense34,118,361);
                recompense3 recompense35 = new recompense3();
                getWorld().addObject(recompense35,321,499);
                recompense3 recompense36 = new recompense3();
                getWorld().addObject(recompense36,492,348);
                recompense3 recompense37 = new recompense3();
                getWorld().addObject(recompense37,760,522);
                recompense3 recompense38 = new recompense3();
                getWorld().addObject(recompense38,494,166);
                recompense3 recompense39 = new recompense3();
                getWorld().addObject(recompense39,824,273);
                recompense3 recompense310 = new recompense3();
                getWorld().addObject(recompense310,100,232);
                recompense3 recompense311 = new recompense3();
                getWorld().addObject(recompense311,624,401);
                ok1=1;
                sc.scor3=0;
            }
       if((isTouching(InamicLvl31.class)||isTouching(InamicLvl32.class)||isTouching(InamicLvl33.class)||isTouching(InamicLvl34.class)
       ||isTouching(InamicLvl35.class)||isTouching(zidOtravit.class)||isTouching(zidOtravit_v.class)||isTouching(zidOtravit_o.class)
       ||isTouching(tepi.class)|| isTouching(tepi2.class))&& ok2==0)
            {
                removeTouching(jucator3.class);
                setLocation(912,36);
                getWorld().removeObjects(getWorld().getObjects(viata2.class));
                getWorld().removeObjects(getWorld().getObjects(recompense2.class));
                recompense3 recompense3 = new recompense3();
                getWorld().addObject(recompense3,776,132);
                recompense3 recompense32 = new recompense3();
                getWorld().addObject(recompense32,545,28);
                recompense3 recompense33 = new recompense3();
                getWorld().addObject(recompense33,138,101);
                recompense3 recompense34 = new recompense3();
                getWorld().addObject(recompense34,118,361);
                recompense3 recompense35 = new recompense3();
                getWorld().addObject(recompense35,321,499);
                recompense3 recompense36 = new recompense3();
                getWorld().addObject(recompense36,492,348);
                recompense3 recompense37 = new recompense3();
                getWorld().addObject(recompense37,760,522);
                recompense3 recompense38 = new recompense3();
                getWorld().addObject(recompense38,494,166);
                recompense3 recompense39 = new recompense3();
                getWorld().addObject(recompense39,824,273);
                recompense3 recompense310 = new recompense3();
                getWorld().addObject(recompense310,100,232);
                recompense3 recompense311 = new recompense3();
                getWorld().addObject(recompense311,624,401);
                ok2=1;
                sc.scor3=0;
            }
       if((isTouching(InamicLvl31.class)||isTouching(InamicLvl32.class)||isTouching(InamicLvl33.class)||isTouching(InamicLvl34.class)
       ||isTouching(InamicLvl35.class)||isTouching(zidOtravit.class)||isTouching(zidOtravit_v.class)||isTouching(zidOtravit_o.class)
       ||isTouching(tepi.class)|| isTouching(tepi2.class)) && ok3==0)
            {
                removeTouching(jucator3.class);
                setLocation(912,36);
                getWorld().removeObjects(getWorld().getObjects(viata3.class));
                getWorld().removeObjects(getWorld().getObjects(recompense2.class));
                recompense3 recompense3 = new recompense3();
                getWorld().addObject(recompense3,776,132);
                recompense3 recompense32 = new recompense3();
                getWorld().addObject(recompense32,545,28);
                recompense3 recompense33 = new recompense3();
                getWorld().addObject(recompense33,138,101);
                recompense3 recompense34 = new recompense3();
                getWorld().addObject(recompense34,118,361);
                recompense3 recompense35 = new recompense3();
                getWorld().addObject(recompense35,321,499);
                recompense3 recompense36 = new recompense3();
                getWorld().addObject(recompense36,492,348);
                recompense3 recompense37 = new recompense3();
                getWorld().addObject(recompense37,760,522);
                recompense3 recompense38 = new recompense3();
                getWorld().addObject(recompense38,494,166);
                recompense3 recompense39 = new recompense3();
                getWorld().addObject(recompense39,824,273);
                recompense3 recompense310 = new recompense3();
                getWorld().addObject(recompense310,100,232);
                recompense3 recompense311 = new recompense3();
                getWorld().addObject(recompense311,624,401);
                ok3=1;
                sc.scor3=0;
                Greenfoot.setWorld(new nivelEsuat3());
            }
        if(sc.scor3==55)
       {
           getWorld().removeObjects(getWorld().getObjects(blocaj_v.class));
            if(isTouching(finish.class))
            {
             sc.scor3=0;
             Greenfoot.setWorld(new jocCastgat());
            }
       }    
        }
}

