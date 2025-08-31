package ru.javanumba.pox;

/**
 * Параметры человека, влияющие на поведение и состояние.
 */
public class ParametersHuman {

    private final double coughThreshold;       // Частота кашля
    private final double breathThreshold;      // Частота дыхания
    private int accelerationDivisor;  // Вероятность ускорения
    private final int recoveryTime;             // Время выздоровления (тиков)
    private final int infectionRadius;          // Радиус заражения (не по диагонали)
    private final int incubationTime;            // Время инкубации (тиков)

    public ParametersHuman(double coughThreshold, double breathThreshold, int accelerationDivisor,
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

    public double getBreathThreshold() {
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
}