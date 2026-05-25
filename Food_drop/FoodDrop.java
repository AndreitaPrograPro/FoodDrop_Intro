import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class FoodDrop here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class FoodDrop extends World
{
    // Variables de la clase
    private int score = 0;
    private int lives = 5;
    private static int speed = 1;

    /**
     * Constructor for objects of class FoodDrop.
     */
    public FoodDrop()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        prepare();
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        linux linux = new linux();
        addObject(linux, 424, 296);
        linux.setLocation(303, 341);
    }
    public void act()
    {
        crear_comida();
    }
    
    public void crear_comida()
    {
        int random = Greenfoot.getRandomNumber(10);

        if(random == 0)
        {
            addObject(new Mela(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 1)
        {
            addObject(new arancia(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 2)
        {
            addObject(new banana(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 3)
        {
            addObject(new ciliega(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 4)
        {
            addObject(new fragola(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 5)
        {
            addObject(new hamburger(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 6)
        {
            addObject(new patate_fritte(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 7)
        {
            addObject(new pera(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 8)
        {
            addObject(new pizza(), Greenfoot.getRandomNumber(600), 0);
        }
    
        if(random == 9)
        {
            addObject(new torta(), Greenfoot.getRandomNumber(600), 0);
        }
    
        }
}