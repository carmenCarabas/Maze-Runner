import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Level2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Level2 extends World
{
    public static int scor2=0;
    /**
     * Constructor for objects of class Level2.
     * 
     */
    public Level2()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(986, 560, 1); 
        prepare();
    }

   public void act()
    {
        showText("Scor: "+ scor2, 920, 24); 
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        zid_o zid_o = new zid_o();
        addObject(zid_o,391,258);
        zid_v zid_v = new zid_v();
        addObject(zid_v,467,207);
        zid_o zid_o2 = new zid_o();
        addObject(zid_o2,392,110);
        zid_v zid_v2 = new zid_v();
        addObject(zid_v2,269,59);
        zid_v2.setLocation(270,61);
        zid_o zid_o3 = new zid_o();
        addObject(zid_o3,199,110);
        zid_v zid_v4 = new zid_v();
        addObject(zid_v4,147,340);
        zid_v4.setLocation(135,403);
        zid_v4.setLocation(131,459);
        zid_v4.setLocation(132,424);
        zid_v4.setLocation(159,446);
        zid_v4.setLocation(168,414);
        zid_v4.setLocation(164,410);
        zid_v4.setLocation(164,410);
        zid_v zid_v3 = new zid_v();
        addObject(zid_v3,162,165);
        zid_v zid_v5 = new zid_v();
        addObject(zid_v5,23,287);
        zid_v zid_v6 = new zid_v();
        addObject(zid_v6,22,432);
        zid_o zid_o4 = new zid_o();
        addObject(zid_o4,286,460);
        zid_o zid_o5 = new zid_o();
        addObject(zid_o5,589,187);
        zid_v zid_v7 = new zid_v();
        addObject(zid_v7,587,282);
        zid_v zid_v8 = new zid_v();
        addObject(zid_v8,326,353);
        zid_v8.setLocation(324,408);
        zid_v zid_v9 = new zid_v();
        addObject(zid_v9,324,408);
        zid_v8.setLocation(328,418);
        removeObject(zid_v9);
        removeObject(zid_v8);
        zid zid = new zid();
        addObject(zid,317,280);
        zid zid2 = new zid();
        addObject(zid2,361,413);
        zid_o zid_o6 = new zid_o();
        addObject(zid_o6,561,545);
        zid_o zid_o7 = new zid_o();
        addObject(zid_o7,756,545);
        zid_o zid_o8 = new zid_o();
        addObject(zid_o8,946,545);
        zid_o zid_o9 = new zid_o();
        addObject(zid_o9,887,392);
        zid_o zid_o10 = new zid_o();
        addObject(zid_o10,783,392);
        zid zid3 = new zid();
        addObject(zid3,575,504);
        zid_v zid_v10 = new zid_v();
        addObject(zid_v10,961,101);
        zid_v zid_v11 = new zid_v();
        addObject(zid_v11,960,189);
        zid_o zid_o11 = new zid_o();
        addObject(zid_o11,924,132);
        zid zid4 = new zid();
        addObject(zid4,840,265);
        zid_v zid_v13 = new zid_v();
        addObject(zid_v13,840,180);
        zid_o zid_o13 = new zid_o();
        addObject(zid_o13,692,2);
        zid_o zid_o12 = new zid_o();
        addObject(zid_o12,890,2);
        jucator jucator = new jucator();
        addObject(jucator,942,471);
        InamicLvl21 inamicLvl21 = new InamicLvl21();
        addObject(inamicLvl21,530,61);
        inamicLvl21.setLocation(526,73);
        InamicLvl22 inamicLvl22 = new InamicLvl22();
        addObject(inamicLvl22,84,196);
        InamicLvl23 inamicLvl23 = new InamicLvl23();
        addObject(inamicLvl23,520,274);
        viata1 viata1 = new viata1();
        addObject(viata1,26,24);
        viata2 viata2 = new viata2();
        addObject(viata2,60,24);
        viata3 viata3 = new viata3();
        addObject(viata3,94,24);
        recompense2 recompense2 = new recompense2();
        addObject(recompense2,896,189);
        recompense2 recompense22 = new recompense2();
        addObject(recompense22,897,61);
        recompense2 recompense23 = new recompense2();
        addObject(recompense23,529,124);
        recompense2 recompense24 = new recompense2();
        addObject(recompense24,525,240);
        recompense2 recompense25 = new recompense2();
        addObject(recompense25,227,397);
        recompense2 recompense26 = new recompense2();
        addObject(recompense26,400,195);
        inamicLvl22.setLocation(88,199);
        recompense2 recompense27 = new recompense2();
        addObject(recompense27,88,199);
        recompense2 recompense28 = new recompense2();
        addObject(recompense28,227,527);
        recompense2 recompense29 = new recompense2();
        addObject(recompense29,502,480);
        recompense2 recompense210 = new recompense2();
        addObject(recompense210,641,362);
        removeObject(jucator);
        jucator2 jucator2 = new jucator2();
        addObject(jucator2,932,467);
        InamicLvl24 inamicLvl24 = new InamicLvl24();
        addObject(inamicLvl24,79,524);
        tepi2 tepi2 = new tepi2();
        addObject(tepi2,555,257);
        tepi tepi = new tepi();
        addObject(tepi,193,185);
        tepi tepi3 = new tepi();
        addObject(tepi3,54,262);
        tepi tepi4 = new tepi();
        addObject(tepi4,53,420);
        tepi2 tepi23 = new tepi2();
        addObject(tepi23,434,181);
        tepi2 tepi24 = new tepi2();
        addObject(tepi24,132,418);
        tepi2 tepi22 = new tepi2();
        addObject(tepi22,928,203);
        finish finish = new finish();
        addObject(finish,40,93);
        tepi tepi5 = new tepi();
        addObject(tepi5,871,206);
        zid zid5 = new zid();
        addObject(zid5,467,306);
        tepi tepi6 = new tepi();
        addObject(tepi6,498,259);
        tepi2 tepi25 = new tepi2();
        addObject(tepi25,808,152);
        tepi2 tepi26 = new tepi2();
        addObject(tepi26,808,234);
        tepi tepi7 = new tepi();
        addObject(tepi7,618,261);
        tepi tepi8 = new tepi();
        addObject(tepi8,391,437);
        tepi tepi9 = new tepi();
        addObject(tepi9,195,388);
        blocaj blocaj = new blocaj();
        addObject(blocaj,52,144);
        recompense24.setLocation(527,272);
    }
}
