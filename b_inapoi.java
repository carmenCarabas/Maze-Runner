import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class b_inapoi here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class b_inapoi extends butoane
{
    /**
     * Act - do whatever the b_inapoi wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private void b_inapoi()
    {
      if(Greenfoot.mouseClicked(this))
          {
            Greenfoot.setWorld(new Start());
            }
    }
    public void act()
    {
        b_inapoi();
    }
}
