package ru.javanumba.pox;

import java.util.Random;

/**
 * Параметры человека, влияющие на поведение и состояние.
 */
public class ParametersHuman {

    private boolean coughThreshold;       // Частота кашля(кашляет ли сейчас)
    private boolean breathThreshold;      // Частота дыхания(дышит ли сейчас)
    private int accelerationDivisor;  // Вероятность ускорения
    private final int recoveryTime;             // Время выздоровления (тиков)
    private final int infectionRadius;          // Радиус заражения (не по диагонали)
    private final int incubationTime;            // Время инкубации (тиков)

    public ParametersHuman( int accelerationDivisor, int recoveryTime, int infectionRadius, int incubationTime) {
        this.accelerationDivisor = accelerationDivisor;
        this.recoveryTime = recoveryTime;
        this.infectionRadius = infectionRadius;
        this.incubationTime = incubationTime;
    }

    // Геттеры

    public boolean getCoughThreshold() {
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

    public void setCough() {
        Random random = new Random();
        this.coughThreshold = random.nextBoolean();
    }


}