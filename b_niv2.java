import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class b_niv2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class b_niv2 extends butoane
{
    /**
     * Act - do whatever the b_niv2 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private void b_niv2()
    {
      if(Greenfoot.mouseClicked(this))
          {
            Greenfoot.setWorld(new Level2());
            }
    }
    public void act()
    {
        b_niv2();
    }
}
