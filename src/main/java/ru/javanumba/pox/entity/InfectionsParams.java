package ru.javanumba.pox.entity;

import lombok.Data;
import ru.javanumba.pox.Settings;
import ru.javanumba.pox.enums.InfectionStatus;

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
        if (infectionRadius > Settings.MAX_INFECTION_RADIUS) throw new IllegalArgumentException("infectionRadius больше допустимого " + Settings.MAX_INFECTION_RADIUS);
        this.infectionRadius = infectionRadius;
        this.recoveryTime = recoveryTime;
        this.incubationTime = incubationTime;
        this.personalRandomBehaviorGenerator = personalRandomBehaviorGenerator;
    }

    /**
     * Определяет, происходит ли кашель в текущем тике.
     *
     * @return true, если кашель происходит, иначе false
     */
    public boolean isCough() {
        return personalRandomBehaviorGenerator.nextDouble() <= coughThreshold;
    }

    /**
     * Определяет, происходит ли дыхание в текущем тике.
     *
     * @return true, если дыхание происходит, иначе false
     */
    public boolean isBreath() {
        return personalRandomBehaviorGenerator.nextDouble() <= breathThreshold;
    }

    /**
     * Проверяет, заражён ли человек (статус INFECTED или INFECTIOUS).
     *
     * @return true, если человек заражён или заразен, иначе false
     */
    public boolean isInfectedOrInfectious() {
        return infectionStatus == InfectionStatus.INFECTED || infectionStatus == InfectionStatus.INFECTIOUS;
    }

    /**
     * Обновляет статус инфекции в зависимости от количества тиков после заражения.
     *
     * @param currentTickAfterInfection количество тиков после заражения
     */
    public void updateInfectionStatus(int currentTickAfterInfection) {
        if (infectionStatus == InfectionStatus.INFECTED && currentTickAfterInfection > incubationTime) {
            infectionStatus = InfectionStatus.INFECTIOUS;
        } else if (infectionStatus == InfectionStatus.INFECTIOUS && currentTickAfterInfection > recoveryTime) {
            infectionStatus = InfectionStatus.RECOVERED;
        }
    }
}
