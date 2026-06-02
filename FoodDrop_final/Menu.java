import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Menu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Menu extends World
{
public Menu()
    {
        super(600, 400, 1);

        showText("Presiona 1 = Linux", 300, 150);
        showText("Presiona 2 = Chavo", 300, 200);
        showText("Presiona 3 = Chava", 300, 250);
    }

    public void act()
    {
        if(Greenfoot.isKeyDown("1"))
        {
            Configuracion.skinElegida = 1;
            Greenfoot.setWorld(new FoodDrop());
        }

        if(Greenfoot.isKeyDown("2"))
        {
            Configuracion.skinElegida = 2;
            Greenfoot.setWorld(new FoodDrop());
        }

        if(Greenfoot.isKeyDown("3"))
        {
            Configuracion.skinElegida = 3;
            Greenfoot.setWorld(new FoodDrop());
        }
    }
}
