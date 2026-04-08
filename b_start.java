import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class b_start here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class b_start extends butoane
{
    /**
     * Act - do whatever the b_start wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private void b_start()
    {
      if(Greenfoot.mouseClicked(this))
          {
            Greenfoot.setWorld(new Level1());
          }
    }
    public void act()
    {
        b_start();
    }
}
