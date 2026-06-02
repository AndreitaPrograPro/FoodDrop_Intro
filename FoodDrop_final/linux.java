import greenfoot.*;  

public class linux extends Skin

{
    public void act()
    {
        mover();
        checkCollision();
    }

    public void mover()
    {
        if(Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - 10, getY());
        }

        if(Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + 10, getY());
        }
    }

    public void checkCollision()
    {
        // SALUDABLES

        if(isTouching(Mela.class))
        {
            removeTouching(Mela.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        if(isTouching(arancia.class))
        {
            removeTouching(arancia.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        if(isTouching(banana.class))
        {
            removeTouching(banana.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        if(isTouching(ciliega.class))
        {
            removeTouching(ciliega.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        if(isTouching(fragola.class))
        {
            removeTouching(fragola.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        if(isTouching(pera.class))
        {
            removeTouching(pera.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        if(isTouching(uva.class))
        {
            removeTouching(uva.class);
            ((FoodDrop)getWorld()).sumarSaludable();
        }

        // CHATARRA

        if(isTouching(hamburger.class))
        {
            removeTouching(hamburger.class);
            ((FoodDrop)getWorld()).sumarChatarra();
        }

        if(isTouching(patate_fritte.class))
        {
            removeTouching(patate_fritte.class);
            ((FoodDrop)getWorld()).sumarChatarra();
        }

        if(isTouching(pizza.class))
        {
            removeTouching(pizza.class);
            ((FoodDrop)getWorld()).sumarChatarra();
        }

        if(isTouching(torta.class))
        {
            removeTouching(torta.class);
            ((FoodDrop)getWorld()).sumarChatarra();
        }
    }
}
