package ru.javanumba.pox.entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import ru.javanumba.pox.service.MovementService;
import ru.javanumba.pox.Settings;
import ru.javanumba.pox.enums.Direction;
import ru.javanumba.pox.enums.InfectionStatus;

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
    private Direction currentDirection;

    public Human(InfectionsParams infectionsParams, Position position, int[][] field) {
        this.id = countHumans.getAndIncrement();
        this.infectionsParams = infectionsParams;
        this.position = position;
        this.movementService = new MovementService(this, field);
        this.currentDirection = getRandomDirection();
        initCurrentTickAfterInfection();
    }

    /**
     * Выполняет движение человека.
     */
    public void move() {
        tryAccelerate();
        tryToContinueMovingTowards();
        movementService.move();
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
        if (infectionsParams.getPersonalRandomBehaviorGenerator().nextDouble() <= infectionsParams.getAccelerationDivisor() && currentSpeed < Settings.MAX_SPEED) {
            currentSpeed++;
        }
    }

    public void tryToContinueMovingTowards(){
        if (infectionsParams.getPersonalRandomBehaviorGenerator().nextDouble() > infectionsParams.getAccelerationDivisor()) {
           currentDirection = getRandomDirection();
        }
    }

    /**
     * Возвращает случайное направление движения из перечисления Direction.
     *
     * @return случайное направление движения
     */
    private Direction getRandomDirection() {
        int directionIndex = infectionsParams.getPersonalRandomBehaviorGenerator()
                .nextInt(Direction.values().length);
        return Direction.values()[directionIndex];
    }

    /**
     * Возвращает индекс текущего статуса инфекции.
     *
     * @return индекс статуса инфекции
     */
    public int getIndexInfection(){
        return infectionsParams.getInfectionStatus().getIndex();
    }

    /**
     * Инициализирует счетчик тиков после заражения,
     * если человек находится в состоянии INFECTIOUS.
     */
    private void initCurrentTickAfterInfection() {
        if (infectionsParams.getInfectionStatus().equals(InfectionStatus.INFECTIOUS)) {
            currentTickAfterInfection = infectionsParams.getIncubationTime() + 1;
        }
    }
}
