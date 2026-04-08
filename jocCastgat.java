import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class jocCastgat here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class jocCastgat extends World
{

    /**
     * Constructor for objects of class jocCastgat.
     * 
     */
    public jocCastgat()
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
        b_start b_start = new b_start();
        addObject(b_start,469,456);
    }
}
