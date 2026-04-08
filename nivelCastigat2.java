import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class nivelCastigat2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class nivelCastigat2 extends World
{

    /**
     * Constructor for objects of class nivelCastigat2.
     * 
     */
    public nivelCastigat2()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(986, 560, 1); 
        prepare();
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        b_niv3 b_niv3 = new b_niv3();
        addObject(b_niv3,458,449);
        b_niv3.setLocation(465,454);
    }
}
