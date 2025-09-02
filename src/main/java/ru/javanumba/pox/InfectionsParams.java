package ru.javanumba.pox;

import lombok.Data;

import java.util.Random;

/**
 * Параметры, влияющие на состояние человека
 */
@Data
public class InfectionsParams {

    private InfectionStatus infectionStatus;
    private final Random personalRandomBehaviorGenerator;

    private final double coughThreshold;       // Частота кашля
    private final double breathThreshold;      // Частота дыхания
    private final double accelerationDivisor;  // Вероятность ускорения
    private final int infectionRadius;          // Радиус заражения (не по диагонали)

    private final int recoveryTime;             // Время выздоровления (тиков)
    private final int incubationTime;           // Время инкубации (тиков)

    public InfectionsParams(InfectionStatus infectionStatus, double coughThreshold, double breathThreshold,
                            double accelerationDivisor, int infectionRadius, int recoveryTime, int incubationTime,
                            Random personalRandomBehaviorGenerator) {
        this.infectionStatus = infectionStatus;
        this.coughThreshold = coughThreshold;
        this.breathThreshold = breathThreshold;
        this.accelerationDivisor = accelerationDivisor;
        this.infectionRadius = infectionRadius;
        this.recoveryTime = recoveryTime;
        this.incubationTime = incubationTime;
        this.personalRandomBehaviorGenerator = personalRandomBehaviorGenerator;
    }

    public boolean isCough() {
        return personalRandomBehaviorGenerator.nextDouble() <= coughThreshold;
    }

    public boolean isBreath() {
        return personalRandomBehaviorGenerator.nextDouble() <= breathThreshold;
    }

    public int getColorIndex() {
        return infectionStatus.getIndex();
    }

    /**
     * Проверяет, заражён ли человек (статус INFECTED или INFECTIOUS).
     */
    public boolean isInfectedOrInfectious() {
        return infectionStatus == InfectionStatus.INFECTED || infectionStatus == InfectionStatus.INFECTIOUS;
    }

    /**
     * Обновляет статус инфекции в зависимости от количества тиков после заражения.
     */
    public void updateInfectionStatus(int currentTickAfterInfection) {
        if (infectionStatus == InfectionStatus.INFECTED && currentTickAfterInfection > incubationTime) {
            infectionStatus = InfectionStatus.INFECTIOUS;
        } else if (infectionStatus == InfectionStatus.INFECTIOUS && currentTickAfterInfection > recoveryTime) {
            infectionStatus = InfectionStatus.RECOVERED;
        }
    }
}
