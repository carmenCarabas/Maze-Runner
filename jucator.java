import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class jucator here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class jucator extends Actor
{
    /**
     * Act - do whatever the jucator wants to do. This method is called whenever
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
    int ok1=0,ok2=0,ok3=0;
    Level1 sc;
    public void act()
    {
       miscare();
       if(isTouching(recompense.class))
            {
                removeTouching(recompense.class);
                sc.scor+=5;
            }
       if((isTouching(inamic1.class)||isTouching(inamic2.class)||isTouching(inamic3.class)||isTouching(inamic4.class)) && ok1==0)
            {
                removeTouching(jucator.class);
                setLocation(27,87);
                getWorld().removeObjects(getWorld().getObjects(viata1.class));
                getWorld().removeObjects(getWorld().getObjects(recompense.class));
                recompense recompense = new recompense();
                getWorld().addObject(recompense,256,93);
                recompense recompense2 = new recompense();
                getWorld().addObject(recompense2,564,139);
                recompense recompense3 = new recompense();
                getWorld().addObject(recompense3,408,59);
                recompense recompense4 = new recompense();
                getWorld().addObject(recompense4,706,101);
                recompense recompense5 = new recompense();
                getWorld().addObject(recompense5,825,388);
                recompense recompense6 = new recompense();
                getWorld().addObject(recompense6,476,376);
                recompense recompense7 = new recompense();
                getWorld().addObject(recompense7,27,439);
                recompense recompense8 = new recompense();
                getWorld().addObject(recompense8,113,218);
                recompense recompense9 = new recompense();
                getWorld().addObject(recompense9,323,468);
                recompense recompense10 = new recompense();
                getWorld().addObject(recompense10,545,525);
                recompense recompense11 = new recompense();
                getWorld().addObject(recompense11,947,171);
                ok1=1;
                sc.scor=0;
            }
       if((isTouching(inamic1.class)||isTouching(inamic2.class)||isTouching(inamic3.class)||isTouching(inamic4.class)) && ok2==0)
        {
               removeTouching(jucator.class);
               setLocation(27,87);
               getWorld().removeObjects(getWorld().getObjects(viata2.class));
               getWorld().removeObjects(getWorld().getObjects(recompense.class));
                recompense recompense = new recompense();
                getWorld().addObject(recompense,256,93);
                recompense recompense2 = new recompense();
                getWorld().addObject(recompense2,564,139);
                recompense recompense3 = new recompense();
                getWorld().addObject(recompense3,408,59);
                recompense recompense4 = new recompense();
                getWorld().addObject(recompense4,706,101);
                recompense recompense5 = new recompense();
                getWorld().addObject(recompense5,825,388);
                recompense recompense6 = new recompense();
                getWorld().addObject(recompense6,476,376);
                recompense recompense7 = new recompense();
                getWorld().addObject(recompense7,27,439);
                recompense recompense8 = new recompense();
                getWorld().addObject(recompense8,113,218);
                recompense recompense9 = new recompense();
                getWorld().addObject(recompense9,323,468);
                recompense recompense10 = new recompense();
                getWorld().addObject(recompense10,545,525);
                recompense recompense11 = new recompense();
                getWorld().addObject(recompense11,947,171);
               ok2=1;
               sc.scor=0;
        }
       if((isTouching(inamic1.class)||isTouching(inamic2.class)||isTouching(inamic3.class)||isTouching(inamic4.class)) && ok3==0)
        {
               removeTouching(jucator.class);
               setLocation(27,87);
               getWorld().removeObjects(getWorld().getObjects(viata3.class));
               getWorld().removeObjects(getWorld().getObjects(recompense.class));
               recompense recompense = new recompense();
                getWorld().addObject(recompense,256,93);
                recompense recompense2 = new recompense();
                getWorld().addObject(recompense2,564,139);
                recompense recompense3 = new recompense();
                getWorld().addObject(recompense3,408,59);
                recompense recompense4 = new recompense();
                getWorld().addObject(recompense4,706,101);
                recompense recompense5 = new recompense();
                getWorld().addObject(recompense5,825,388);
                recompense recompense6 = new recompense();
                getWorld().addObject(recompense6,476,376);
                recompense recompense7 = new recompense();
                getWorld().addObject(recompense7,27,439);
                recompense recompense8 = new recompense();
                getWorld().addObject(recompense8,113,218);
                recompense recompense9 = new recompense();
                getWorld().addObject(recompense9,323,468);
                recompense recompense10 = new recompense();
                getWorld().addObject(recompense10,545,525);
                recompense recompense11 = new recompense();
                getWorld().addObject(recompense11,947,171);
                ok3=1;
                sc.scor=0;
                Greenfoot.setWorld(new nivelEsuat());
        }
       if(sc.scor==55)
       {
           getWorld().removeObjects(getWorld().getObjects(blocaj_v.class));
            if(isTouching(finish.class))
            {
             sc.scor=0;
             Greenfoot.setWorld(new nivelCastigat());
            }
       }
    }    
}
