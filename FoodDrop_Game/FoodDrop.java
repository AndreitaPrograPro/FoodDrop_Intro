import greenfoot.*;

/**
 * FoodDrop World
 */
public class FoodDrop extends World

{
    //musica
    private GreenfootSound musica= new GreenfootSound("musiquita.mp3");
    
    // Variables
    private int score = 0;
    private int lives = 5;

    public static int speed = 50;

    private int saludables = 0;
    private int chatarra = 0;

    private boolean hayComida = false;
    private int timer = 0;

    /**
     * Constructor
     */
    public FoodDrop()
    {
        super(600, 400, 1);
        musica.playLoop();
        setBackground("mifondoo.jpg");
        prepare();
    }

    /**
     * Prepara el mundo
     */
    private void prepare()
    {
        if(Configuracion.skinElegida == 1)
        {
            addObject(new linux(), 300, 340);
        }
        
        if(Configuracion.skinElegida == 2)
        {
            addObject(new Chavo(), 300, 340);
        }
        
        if(Configuracion.skinElegida == 3)
        {
            addObject(new Chava(), 300, 340);
        }
    }

        public void act()
    {
        showText("Saludable: " + saludables, 100, 20);
        showText("Chatarra: " + chatarra, 100, 40);
    
        timer++;
    
        if(timer > 25)
        {
            crear_comida();
            timer = 0;
        }
    }

    public void crear_comida()
    {
        int random = Greenfoot.getRandomNumber(11);

        if(random == 0)
            addObject(new Mela(), Greenfoot.getRandomNumber(600), 0);

        if(random == 1)
            addObject(new arancia(), Greenfoot.getRandomNumber(600), 0);

        if(random == 2)
            addObject(new banana(), Greenfoot.getRandomNumber(600), 0);

        if(random == 3)
            addObject(new ciliega(), Greenfoot.getRandomNumber(600), 0);

        if(random == 4)
            addObject(new fragola(), Greenfoot.getRandomNumber(600), 0);

        if(random == 5)
            addObject(new hamburger(), Greenfoot.getRandomNumber(600), 0);

        if(random == 6)
            addObject(new patate_fritte(), Greenfoot.getRandomNumber(600), 0);

        if(random == 7)
            addObject(new pera(), Greenfoot.getRandomNumber(600), 0);

        if(random == 8)
            addObject(new pizza(), Greenfoot.getRandomNumber(600), 0);

        if(random == 9)
            addObject(new torta(), Greenfoot.getRandomNumber(600), 0);

        if(random == 10)
            addObject(new uva(), Greenfoot.getRandomNumber(600), 0);
    }

    public void setHayComida(boolean valor)
    {
        hayComida = valor;
    }

    public void sumarSaludable()
    {
        saludables++;
        revisarFinJuego();
    }

    public void sumarChatarra()
    {
        chatarra++;
        revisarFinJuego();
    }

    public void revisarFinJuego()
    {
        if(saludables - chatarra >= 7)
        {
            showText("¡Demasiado saludable! Date un gustito.", 300, 200);
            Greenfoot.stop();
        }

        if(chatarra - saludables >= 3)
        {
            showText("PERDISTE, recuerda comer balanceado", 300, 200);
            Greenfoot.stop();
        }
    }
}