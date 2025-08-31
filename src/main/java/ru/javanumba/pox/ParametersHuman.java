package ru.javanumba.pox;

import java.util.Random;

/**
 * Параметры человека, влияющие на поведение и состояние.
 */
public class ParametersHuman {

    private final double coughThreshold;       // Частота кашля
    private boolean breathThreshold;      // Частота дыхания(дышит ли сейчас)
    private int accelerationDivisor;  // Вероятность ускорения
    private final int recoveryTime;             // Время выздоровления (тиков)
    private final int infectionRadius;          // Радиус заражения (не по диагонали)
    private final int incubationTime;            // Время инкубации (тиков)

    public ParametersHuman(double coughThreshold, int accelerationDivisor,
                           int recoveryTime, int infectionRadius, int incubationTime) {
        this.coughThreshold = coughThreshold;
        this.breathThreshold = breathThreshold;
        this.accelerationDivisor = accelerationDivisor;
        this.recoveryTime = recoveryTime;
        this.infectionRadius = infectionRadius;
        this.incubationTime = incubationTime;
    }

    // Геттеры

    public double getCoughThreshold() {
        return coughThreshold;
    }

    public boolean getBreathThreshold() {
        return breathThreshold;
    }

    public int getAccelerationDivisor() {
        return accelerationDivisor;
    }

    public int getRecoveryTime() {
        return recoveryTime;
    }

    public int getInfectionRadius() {
        return infectionRadius;
    }

    public int getIncubationTime() {
        return incubationTime;
    }

    public void setAccelerationDivisor(int accelerationDivisor) {
        this.accelerationDivisor = accelerationDivisor;
    }


    public void setBreath() {
        Random random = new Random();
        this.breathThreshold = random.nextBoolean();
    }
}