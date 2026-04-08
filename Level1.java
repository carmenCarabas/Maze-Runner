import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

public class Level1 extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public static int scor=0;
    public Level1()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(986, 560, 1); 
        prepare();
    }
    public void act()
    {
        showText("Scor: "+ scor, 920, 24); 
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        finish finish = new finish();
        addObject(finish,913,512);
        jucator jucator = new jucator();
        addObject(jucator,27,87);
        recompense recompense = new recompense();
        addObject(recompense,261,171);
        recompense recompense2 = new recompense();
        addObject(recompense2,548,139);
        recompense recompense3 = new recompense();
        addObject(recompense3,408,84);
        recompense recompense4 = new recompense();
        addObject(recompense4,692,106);
        recompense recompense5 = new recompense();
        addObject(recompense5,808,381);
        recompense recompense6 = new recompense();
        addObject(recompense6,421,363);
        recompense recompense7 = new recompense();
        addObject(recompense7,27,439);
        recompense recompense8 = new recompense();
        addObject(recompense8,113,218);
        recompense recompense9 = new recompense();
        addObject(recompense9,323,468);
        recompense recompense10 = new recompense();
        addObject(recompense10,545,525);
        recompense recompense11 = new recompense();
        addObject(recompense11,642,238);
        removeObject(finish);
        recompense5.setLocation(801,365);
        finish finish2 = new finish();
        addObject(finish2,918,516);
        recompense6.setLocation(417,372);
        viata1 viata1 = new viata1();
        addObject(viata1,26,24);
        viata2 viata2 = new viata2();
        addObject(viata2,60,24);
        viata3 viata3 = new viata3();
        addObject(viata3,94,24);
        inamic1 inamic1 = new inamic1();
        addObject(inamic1,97,318);
        inamic2 inamic2 = new inamic2();
        addObject(inamic2,280,197);
        inamic3 inamic3 = new inamic3();
        addObject(inamic3,935,31);
        inamic4 inamic4 = new inamic4();
        addObject(inamic4,491,493);
        inamic2. setLocation(550,197);

        zid_o zid_o = new zid_o();
        addObject(zid_o,218,25);
        zid_v zid_v = new zid_v();
        addObject(zid_v,340,74);
        zid_o zid_o2 = new zid_o();
        addObject(zid_o2,415,122);
        zid zid = new zid();
        addObject(zid,489,95);
        zid_o zid_o3 = new zid_o();
        addObject(zid_o3,564,94);
        zid zid2 = new zid();
        addObject(zid2,640,143);
        zid_o zid_o4 = new zid_o();
        addObject(zid_o4,715,172);
        zid zid3 = new zid();
        addObject(zid3,832,172);
        zid zid4 = new zid();
        addObject(zid4,871,172);
        zid zid5 = new zid();
        addObject(zid5,780,130);
        zid zid6 = new zid();
        addObject(zid6,780,97);
        zid_v zid_v2 = new zid_v();
        addObject(zid_v2,23,194);
        zid_v zid_v3 = new zid_v();
        addObject(zid_v3,23,327);
        zid_o zid_o5 = new zid_o();
        addObject(zid_o5,98,534);
        zid_o zid_o6 = new zid_o();
        addObject(zid_o6,289,534);
        zid_v zid_v4 = new zid_v();
        addObject(zid_v4,201,486);
        zid zid8 = new zid();
        addObject(zid8,146,173);
        zid zid9 = new zid();
        addObject(zid9,196,173);
        zid_v zid_v5 = new zid_v();
        addObject(zid_v5,196,223);
        inamic1.setLocation(87,355);
        recompense8.setLocation(98,238);
        zid_o zid_o7 = new zid_o();
        addObject(zid_o7,270,283);
        zid_v zid_v6 = new zid_v();
        addObject(zid_v6,385,332);
        recompense6.setLocation(448,350);
        zid_o zid_o8 = new zid_o();
        addObject(zid_o8,506,313);
        recompense6.setLocation(458,367);
        zid zid7 = new zid();
        addObject(zid7,580,360);
        zid zid10 = new zid();
        addObject(zid10,620,360);
        zid zid11 = new zid();
        addObject(zid11,620,404);
        zid zid12 = new zid();
        addObject(zid12,620,449);
        zid zid13 = new zid();
        addObject(zid13,572,451);
        removeObject(zid13);
        zid zid14 = new zid();
        addObject(zid14,572,450);
        zid14.setLocation(572,449);
        zid_o zid_o9 = new zid_o();
        addObject(zid_o9,778,555);
        finish2.setLocation(926,502);
        zid_v zid_v7 = new zid_v();
        addObject(zid_v7,767,386);
        inamic4.setLocation(475,503);
        zid_o zid_o10 = new zid_o();
        addObject(zid_o10,840,307);
        zid_v zid_v8 = new zid_v();
        addObject(zid_v8,894,357);
        recompense3.setLocation(408,59);
        recompense4.setLocation(706,101);
        recompense5.setLocation(825,388);
        recompense11.setLocation(947,171);
        recompense.setLocation(256,93);
        recompense6.setLocation(476,376);
        recompense2.setLocation(564,139);
        zid_o zid_o11 = new zid_o();
        addObject(zid_o11,944,307);
        blocaj_v blocaj_v = new blocaj_v();
        addObject(blocaj_v,885,516);
    }
    
}
