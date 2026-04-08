import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Instructiuni here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Instructiuni extends World
{

    /**
     * Constructor for objects of class Instructiuni.
     * 
     */
    public Instructiuni()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(986, 540, 1); 
        prepare();
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        b_inapoi b_inapoi = new b_inapoi();
        addObject(b_inapoi,845,464);
    }
}
