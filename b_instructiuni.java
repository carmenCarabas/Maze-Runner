import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class b_instructiuni here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class b_instructiuni extends butoane
{
    /**
     * Act - do whatever the b_instructiuni wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private void b_instructiuni()
    {
      if(Greenfoot.mouseClicked(this))
          {
            Greenfoot.setWorld(new Instructiuni());
            }
    }
    public void act()
    {
        b_instructiuni();
    }
}
