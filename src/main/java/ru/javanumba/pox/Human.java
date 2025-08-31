package ru.javanumba.pox;

import java.util.Random;

/**
 * Класс, представляющий человека с параметрами и состоянием.
 */
public class Human {

    private final MovementService movementService;

    private static long countHumans = 1;

    private final long id;
    private ParametersHuman parametersHuman;
    private InfectionStatus infectionStatus;

    private int positionX;
    private int positionY;

    private int oldPositionX = FieldUtils.UNUSED_VALUE;
    private int oldPositionY = FieldUtils.UNUSED_VALUE;

    private Random rand = new Random();

    /**
     * Конструктор человека.
     *
     * @param parametersHuman параметры человека
     * @param infectionStatus статус инфекции
     * @param positionX       начальная позиция X
     * @param positionY       начальная позиция Y
     * @param field           игровое поле
     */
    public Human(ParametersHuman parametersHuman, InfectionStatus infectionStatus, int positionX, int positionY, int[][] field) {
        this.id = countHumans++;
        this.parametersHuman = parametersHuman;
        this.infectionStatus = infectionStatus;
        this.positionX = positionX;
        this.positionY = positionY;
        this.movementService = new MovementService(this, field);
    }

    public InfectionStatus getInfectionStatus() {
        return infectionStatus;
    }

    public void setInfectionStatus(InfectionStatus infectionStatus) {
        this.infectionStatus = infectionStatus;
    }

    /**
     * Выполняет движение человека.
     */
    public void move(){
        movementService.move();
    }

    /** Геттеры и сеттеры */

    public int getPositionX() {
        return positionX;
    }

    public void setPositionX(int positionX) {
        this.positionX = positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public void setPositionY(int positionY) {
        this.positionY = positionY;
    }

    public int getOldPositionX() {
        return oldPositionX;
    }

    public void setOldPositionX(int oldPositionX) {
        this.oldPositionX = oldPositionX;
    }

    public int getOldPositionY() {
        return oldPositionY;
    }

    public void setOldPositionY(int oldPositionY) {
        this.oldPositionY = oldPositionY;
    }

    /**
     * Обновляет старую позицию X текущей позицией.
     */
    public void updateOldPositionX() {
        this.oldPositionX = positionX;
    }

    /**
     * Обновляет старую позицию Y текущей позицией.
     */
    public void updateOldPositionY() {
        this.oldPositionY = positionY;
    }

    public long getId() {
        return id;
    }

    /**
     * Возвращает цветовой индекс, соответствующий статусу инфекции.
     *
     * @return цветовой индекс
     */
    public int getColorIndex() {
        return infectionStatus.getColor();
    }

    public ParametersHuman getParametersHuman() {
        return parametersHuman;
    }
}

