import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class b_niv3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class b_niv3 extends butoane
{
    /**
     * Act - do whatever the b_niv3 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private void b_niv3()
    {
      if(Greenfoot.mouseClicked(this))
          {
            Greenfoot.setWorld(new Level3());
            }
    }
    public void act()
    {
        b_niv3();
    }
}
