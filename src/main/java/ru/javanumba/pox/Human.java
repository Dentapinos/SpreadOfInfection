package ru.javanumba.pox;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Класс, представляющий человека с параметрами и состоянием.
 */
@Data
public class Human {

    private static final AtomicLong countHumans = new AtomicLong(1);
    private final long id;

    @Setter(AccessLevel.NONE)
    private int currentTickAfterInfection = 0;

    private final InfectionsParams infectionsParams;
    private final Position position;

    private final MovementService movementService;

    private int currentSpeed = 1;                // Количество шагов за один ход

    public Human(InfectionsParams infectionsParams, Position position, int[][] field) {
        this.id = countHumans.getAndIncrement();
        this.infectionsParams = infectionsParams;
        this.position = position;
        this.movementService = new MovementService(this, field);
        initCurrentTickAfterInfection();
    }

    /**
     * Выполняет движение человека.
     */
    public void move() {
        Direction direction = getRandomDirection();
        movementService.move(direction);
    }

    /**
     * Обновляет состояние человека: увеличивает тик и меняет статус при необходимости.
     */
    public void updateState() {
        if (infectionsParams.isInfectedOrInfectious()) {
            currentTickAfterInfection++;
            infectionsParams.updateInfectionStatus(currentTickAfterInfection);
        }
    }

    /**
     * Попытка ускориться. Увеличивает скорость на 1, максимум до 3.
     */
    public void tryAccelerate() {
        if (infectionsParams.getPersonalRandomBehaviorGenerator().nextDouble() <= infectionsParams.getAccelerationDivisor() && currentSpeed < 3) {
            currentSpeed++;
        }
    }

    private Direction getRandomDirection() {
        int directionIndex = infectionsParams.getPersonalRandomBehaviorGenerator()
                .nextInt(Direction.values().length);
        return Direction.values()[directionIndex];
    }

    public int getIndexInfection(){
        return infectionsParams.getInfectionStatus().getIndex();
    }

    private void initCurrentTickAfterInfection(){
        if (infectionsParams.getInfectionStatus().equals(InfectionStatus.INFECTIOUS)) {
            currentTickAfterInfection = Settings.INCUBATION_TIME + 1;
        }
    }
}
