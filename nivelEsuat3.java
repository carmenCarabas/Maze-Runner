import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class nivelEsuat3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class nivelEsuat3 extends World
{

    /**
     * Constructor for objects of class nivelEsuat3.
     * 
     */
    public nivelEsuat3()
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
        addObject(b_niv3,472,467);
    }
}
