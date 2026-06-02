import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class comida here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Comida extends Actor
{
    public void act()
    {
        caer();
        if(getY() >= getWorld().getHeight() - 1)
        {
            getWorld().removeObject(this);
        }
    }

    public void caer()
    {
        setLocation(getX(), getY() + 4);
    }
}