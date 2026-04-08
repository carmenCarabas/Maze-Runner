import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class nivelEsuat2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class nivelEsuat2 extends World
{

    /**
     * Constructor for objects of class nivelEsuat2.
     * 
     */
    public nivelEsuat2()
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
        b_niv2 b_niv2 = new b_niv2();
        addObject(b_niv2,459,468);
    }
}
