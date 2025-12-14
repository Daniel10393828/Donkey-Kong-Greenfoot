import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(650, 730, 1); 
        prepare();
        
    }
    private void prepare(){
        Jumpman jumpman = new Jumpman();
        addObject(jumpman,150,580);
        Barrel barrel = new Barrel();
        addObject(barrel,450,150);
        GreenCube greencube = new GreenCube();
        addObject(greencube, 90,715-118);
        
        GreenCube greencube3 = new GreenCube();
        addObject(greencube3, 220,715);
        RedLine redline = new RedLine();
        addObject(redline, 308,630);
        BlueLine blueline = new BlueLine();
        addObject(blueline, 315,610);
    }
}
