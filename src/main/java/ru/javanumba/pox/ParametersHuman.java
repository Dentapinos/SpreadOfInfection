package ru.javanumba.pox;

import lombok.Data;

import java.util.Random;

/**
 * Параметры человека, влияющие на поведение и состояние.
 */
@Data
public class ParametersHuman {

    private InfectionStatus infectionStatus;
    private Random personalRandomBehaviorGenerator;

    private double coughThreshold;       // Частота кашля
    private double breathThreshold;      // Частота дыхания
    private double accelerationDivisor;      // Вероятность ускорения
    private final int infectionRadius;    // Радиус заражения (не по диагонали)

    private final int recoveryTime;       // Время выздоровления (тиков)
    private final int incubationTime;     // Время инкубации (тиков)

    private int positionX;
    private int positionY;
    private int oldPositionX = FieldUtils.UNUSED_VALUE;
    private int oldPositionY = FieldUtils.UNUSED_VALUE;
    private int currentSpeed = 1;  // количество шагов за один ход

    public ParametersHuman(InfectionStatus infectionStatus, double coughThreshold, double breathThreshold, double accelerationDivisor, int infectionRadius, int recoveryTime, int incubationTime, int positionX, int positionY, long seed) {
        this.infectionStatus = infectionStatus;
        this.coughThreshold = coughThreshold;
        this.breathThreshold = breathThreshold;
        this.accelerationDivisor = accelerationDivisor;
        this.infectionRadius = infectionRadius;
        this.recoveryTime = recoveryTime;
        this.incubationTime = incubationTime;
        this.positionX = positionX;
        this.positionY = positionY;
        this.personalRandomBehaviorGenerator = new Random(seed);
    }

    /**
     * Кашляет ли в данный момент
     */
    public boolean isCough(){
        double randomValue = personalRandomBehaviorGenerator.nextDouble();
        return randomValue <= coughThreshold;
    }

    /**
     * Дышит ли в данный момент
     */
    public boolean isBreath(){
        double randomValue = personalRandomBehaviorGenerator.nextDouble();
        return randomValue <= breathThreshold;
    }

    /**
     * Ускорится ли в данный момент, если да, то текущая скорость {@code currentSpeed} увеличится на 1,
     * но не более чем на 3 в общем
     */
    public int getCurrentSpeed(){
        double randomValue = personalRandomBehaviorGenerator.nextDouble();
        if (randomValue <= accelerationDivisor){
            if (currentSpeed < 3) {
                currentSpeed++;
            }
        }
        return currentSpeed;
    }

    /**
     * Возвращает цветовой индекс, соответствующий статусу инфекции.
     */
    public int getColorIndex() {
        return infectionStatus.getColor();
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


}