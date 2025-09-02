package ru.javanumba.pox;

import java.awt.*;

public class Settings {

    public static final int SIZE_CELL = 50; //Оптимально Min = 10, Max = 20
    public static final int MAX_ROWS = 10; //высота двумерного пространства, в клетках
    public static final int MAX_COLS = 20; //ширина двумерного пространства, в клетках

    public static final long TICK_SIZE_MILLISECONDS = 500; //врем тика, в миллисекундах
    public static final int COUNT_TICKS = 10; //Количество тиков

    public static final int RECOVERY_TIME = 50; //Время выздоровления, в тиках
    public static final int INCUBATION_TIME = 30; //Время инкубационного периода, в тиках

    public static final int SUSCEPTIBLE = 100; //количество людей подверженных заражению
    public static final int INFECTED = 30; //количество людей зараженных
    public static final int INFECTIOUS = 1; //количество людей заразных(могут заражать других)
    public static final int RECOVERED = 1; //количество выздоровевших(имеют иммунитет и не заразятся)

    //Можно узнать размер экрана
    private void sizeMonitor(){
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();

        int width = screenSize.width;
        int height = screenSize.height;

        System.out.println("Ширина экрана: " + width + " пикселей");
        System.out.println("Высота экрана: " + height + " пикселей");
    }
}