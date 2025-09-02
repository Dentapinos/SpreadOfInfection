package ru.javanumba.pox;

import java.awt.*;

public class Settings {

    public static final int SIZE_CELL = 50; //Оптимально Min = 10, Max = 20

    public static final int MAX_ROWS = 10;
    public static final int MAX_COLS = 20;
    public static final long TICK_SIZE = 500;
    public static final long COUNT_TICKS = 1000;

    public static final int RECOVERY_TIME = 50;
    public static final int INCUBATION_TIME = 30;

    private void sizeMonitor(){
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();

        int width = screenSize.width;
        int height = screenSize.height;

        System.out.println("Ширина экрана: " + width + " пикселей");
        System.out.println("Высота экрана: " + height + " пикселей");
    }
}