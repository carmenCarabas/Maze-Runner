import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Level3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Level3 extends World
{

    /**
     * Constructor for objects of class Level3.
     * 
     */
    public static int scor3=0;
    public Level3()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(986, 560, 1); 
        prepare();
    }
    public void act()
    {
        showText("Scor: "+ scor3, 920, 24); 
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        zid_v zid_v = new zid_v();
        addObject(zid_v,976,71);
        zid_v zid_v2 = new zid_v();
        addObject(zid_v2,976,218);
        zid_v zid_v3 = new zid_v();
        addObject(zid_v3,858,73);
        jucator3 jucator3 = new jucator3();
        addObject(jucator3,912,36);
        zid_v zid_v4 = new zid_v();
        addObject(zid_v4,858,163);
        zid_o zid_o = new zid_o();
        addObject(zid_o,782,211);
        zid_v zid_v5 = new zid_v();
        addObject(zid_v5,706,159);
        zid_o zid_o2 = new zid_o();
        addObject(zid_o2,630,109);
        zid_o zid_o3 = new zid_o();
        addObject(zid_o3,435,109);
        zid_v zid_v6 = new zid_v();
        addObject(zid_v6,440,203);
        zid_v zid_v7 = new zid_v();
        addObject(zid_v7,574,275);
        zid_v zid_v8 = new zid_v();
        addObject(zid_v8,575,409);
        zid_o zid_o4 = new zid_o();
        addObject(zid_o4,450,424);
        zid_o zid_o5 = new zid_o();
        addObject(zid_o5,251,424);
        zid_o zid_o6 = new zid_o();
        addObject(zid_o6,175,299);
        zid_o zid_o7 = new zid_o();
        addObject(zid_o7,56,299);
        zid_v zid_v9 = new zid_v();
        addObject(zid_v9,68,396);
        zid_v9.setLocation(68,454);
        zid_v zid_v10 = new zid_v();
        addObject(zid_v10,68,454);
        zid_v zid_v11 = new zid_v();
        addObject(zid_v11,68,376);
        zid_o zid_o8 = new zid_o();
        addObject(zid_o8,647,457);
        zid zid = new zid();
        addObject(zid,691,502);
        zid zid2 = new zid();
        addObject(zid2,691,548);
        zid_o zid_o9 = new zid_o();
        addObject(zid_o9,811,457);
        zid_o zid_o10 = new zid_o();
        addObject(zid_o10,784,330);
        zid zid3 = new zid();
        addObject(zid3,780,256);
        zid zid4 = new zid();
        addObject(zid4,779,286);
        zid4.setLocation(780,286);
        zid_v9.setLocation(49,501);
        removeObject(zid_v10);
        zid_v9.setLocation(105,552);
        removeObject(zid_v9);
        finish finish = new finish();
        addObject(finish,50,515);
        zid_v zid_v12 = new zid_v();
        addObject(zid_v12,73,126);
        zid_o zid_o11 = new zid_o();
        addObject(zid_o11,152,175);
        zid zid5 = new zid();
        addObject(zid5,175,27);
        zid zid6=new zid();
        addObject(zid6,219,27);
        zid zid7 = new zid();
        addObject(zid7,264,27);
        InamicLvl31 inamicLvl31 = new InamicLvl31();
        addObject(inamicLvl31,360,39);
        InamicLvl32 inamicLvl32 = new InamicLvl32();
        addObject(inamicLvl32,290,91);
        InamicLvl33 inamicLvl33 = new InamicLvl33();
        addObject(inamicLvl33,140,515);
        InamicLvl34 inamicLvl34 = new InamicLvl34();
        addObject(inamicLvl34,634,169);
        recompense3 recompense3 = new recompense3();
        addObject(recompense3,776,132);
        recompense3 recompense32 = new recompense3();
        addObject(recompense32,545,28);
        recompense3 recompense33 = new recompense3();
        addObject(recompense33,138,101);
        recompense3 recompense34 = new recompense3();
        addObject(recompense34,118,361);
        recompense3 recompense35 = new recompense3();
        addObject(recompense35,321,499);
        recompense3 recompense36 = new recompense3();
        addObject(recompense36,492,348);
        recompense3 recompense37 = new recompense3();
        addObject(recompense37,760,522);
        recompense3 recompense38 = new recompense3();
        addObject(recompense38,494,166);
        recompense3 recompense39 = new recompense3();
        addObject(recompense39,824,273);
        recompense3 recompense310 = new recompense3();
        addObject(recompense310,100,232);
        recompense3 recompense311 = new recompense3();
        addObject(recompense311,624,401);
        tepi2 tepi2 = new tepi2();
        addObject(tepi2,945,46);
        tepi2 tepi22 = new tepi2();
        addObject(tepi22,944,128);
        tepi2 tepi23 = new tepi2();
        addObject(tepi23,944,210);
        tepi tepi = new tepi();
        addObject(tepi,607,386);
        tepi tepi3 = new tepi();
        addObject(tepi3,470,183);
        tepi tepi4 = new tepi();
        addObject(tepi4,99,370);
        zid_o10.setLocation(806,352);
        removeObject(zid_o10);
        zid4.setLocation(780,308);
        zid zid8 = new zid();
        addObject(zid8,780,300);
        zid_o zid_o12 = new zid_o();
        addObject(zid_o12,779,340);
        zid_o12.setLocation(791,336);
        viata1 viata1 = new viata1();
        addObject(viata1,26,24);
        viata2 viata2 = new viata2();
        addObject(viata2,60,24);
        viata3 viata3 = new viata3();
        addObject(viata3,94,24);
        zid_v3.setLocation(857,73);
        zidOtravit_v zidOtravit_v = new zidOtravit_v();
        addObject(zidOtravit_v,857,73);
        zid_o3.setLocation(436,109);
        zidOtravit_o zidOtravit_o = new zidOtravit_o();
        addObject(zidOtravit_o,436,109);
        zid_v6.setLocation(439,202);
        zidOtravit_v zidOtravit_v2 = new zidOtravit_v();
        addObject(zidOtravit_v2,439,202);
        zid_v8.setLocation(573,407);
        zidOtravit_v zidOtravit_v3 = new zidOtravit_v();
        addObject(zidOtravit_v3,573,407);
        zid_v8.setLocation(573,407);
        tepi.setLocation(608,344);
        removeObject(tepi);
        addObject(tepi,604,384);
        zid_o4.setLocation(449,424);
        zidOtravit_o zidOtravit_o2 = new zidOtravit_o();
        addObject(zidOtravit_o2,449,424);
        zid_v11.setLocation(68,373);
        zidOtravit_v zidOtravit_v4 = new zidOtravit_v();
        addObject(zidOtravit_v4,68,373);
        zid_o7.setLocation(69,299);
        zidOtravit zidOtravit = new zidOtravit();
        addObject(zidOtravit,69,299);
        zid_v11.setLocation(68,348);
        zidOtravit_v zidOtravit_v5 = new zidOtravit_v();
        addObject(zidOtravit_v5,68,348);
        zid.setLocation(692,506);
        zidOtravit_v zidOtravit_v6 = new zidOtravit_v();
        addObject(zidOtravit_v6,692,506);
        zid_v12.setLocation(72,125);
        zidOtravit_v zidOtravit_v7 = new zidOtravit_v();
        addObject(zidOtravit_v7,72,125);
        zid_o6.setLocation(174,299);
        zidOtravit_o zidOtravit_o3 = new zidOtravit_o();
        addObject(zidOtravit_o3,174,299);
        zid_o7.setLocation(11,300);
        zidOtravit_o zidOtravit_o4 = new zidOtravit_o();
        addObject(zidOtravit_o4,11,300);
        tepi4.setLocation(98,369);
        tepi tepi5 = new tepi();
        addObject(tepi5,98,369);
        removeObject(zid_o2);
        zid zid9 = new zid();
        addObject(zid9,656,110);
        zid zid10 = new zid();
        addObject(zid10,606,110);
        InamicLvl35 inamicLvl35 = new InamicLvl35();
        addObject(inamicLvl35,939,339);
        zid_o8.setLocation(645,455);
        zidOtravit_o zidOtravit_o5 = new zidOtravit_o();
        addObject(zidOtravit_o5,645,455);
        inamicLvl35.setLocation(920,324);
        removeObject(zid_v3);
        removeObject(zid_v4);
        zid zid11 = new zid();
        addObject(zid11,857,171);
        zid_o8.setLocation(652,465);
        removeObject(zid_o8);
        zid2.setLocation(678,535);
        removeObject(zid2);
        zid.setLocation(693,503);
        removeObject(zid);
        zid_v8.setLocation(584,380);
        removeObject(zid_v8);
        zid_o4.setLocation(462,418);
        removeObject(zid_o4);
        zid_v6.setLocation(442,195);
        removeObject(zid_v6);
        zid_o3.setLocation(450,96);
        removeObject(zid_o3);
        zidOtravit_v2.setLocation(445,195);
        zid_o7.setLocation(46,304);
        removeObject(zid_o7);
        zid_o6.setLocation(77,285);
        zid_o6.setLocation(77,285);
        removeObject(zid_o6);
        zid_v11.setLocation(57,377);
        removeObject(zid_v11);
        zid_v12.setLocation(60,174);
        removeObject(zid_v12);
        removeObject(zid_o11);
        zid_o zid_o13 = new zid_o();
        addObject(zid_o13,147,173);
        zid_o9.setLocation(789,448);
        removeObject(zid_o9);
        zid zid12 = new zid();
        addObject(zid12,768,455);
        zid zid13 = new zid();
        addObject(zid13,816,455);
        zid zid14 = new zid();
        addObject(zid14,864,455);
        zid zid15 = new zid();
        addObject(zid15,684,336);
        blocaj_v blocaj_v = new blocaj_v();
        addObject(blocaj_v,81,531);
    }
}
