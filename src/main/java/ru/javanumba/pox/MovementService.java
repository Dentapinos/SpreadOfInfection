package ru.javanumba.pox;

import java.util.Random;

/**
 * Сервис, отвечающий за движение человека по полю.
 */
public class MovementService {

    private final Human human;
    private final int[][] field;
    private final Random rand = new Random();

    /**
     * Конструктор сервиса движения.
     *
     * @param human человек, которым управляет сервис
     * @param field поле
     */
    public MovementService(Human human, int[][] field) {
        this.human = human;
        this.field = field;
    }

    /**
     * Пытается сдвинуть человека в случайном направлении,
     * если целевая клетка доступна и в пределах поля.
     */
    public void move() {
        Direction direction = getRandomDirection();

        setAcceleration();

        int currentX = human.getPositionX();
        int currentY = human.getPositionY();

        int steps = human.getParametersHuman().getAccelerationDivisor(); // количество шагов за один ход

        int newX = currentX;
        int newY = currentY;

        for (int i = 1; i <= steps; i++) {
            int nextX = currentX + direction.getDx();
            int nextY = currentY + direction.getDy();

            if (canMoveTo(nextX, nextY)) {
                newX = nextX;
                newY = nextY;
            } else {
                // Столкновение или граница — остановиться на последней доступной позиции
                human.getParametersHuman().setAccelerationDivisor(1);
                break;
            }
        }

        if (newX != currentX || newY != currentY) {
            human.updateOldPositionX();
            human.updateOldPositionY();
            human.setPositionX(newX);
            human.setPositionY(newY);
            FieldUtils.setHumanInPosition(human, field);
        } else {
            human.setOldPositionX(FieldUtils.UNUSED_VALUE);
            human.setOldPositionY(FieldUtils.UNUSED_VALUE);
        }
    }

    //добавляем ускорение
    private void setAcceleration(){
        //ускорится ли
        if (human.getParametersHuman().getAccelerationDivisor() == 1){
            int probability = (int) (rand.nextDouble() * 10);
            switch (probability / 3){
                case 1 -> human.getParametersHuman().setAccelerationDivisor(human.getParametersHuman().getAccelerationDivisor() + 1);
                case 2 -> human.getParametersHuman().setAccelerationDivisor(human.getParametersHuman().getAccelerationDivisor() + 2);
                case 3 -> human.getParametersHuman().setAccelerationDivisor(human.getParametersHuman().getAccelerationDivisor() + 3);
            }
        }
    }

    /**
     * Проверяет, можно ли переместиться в целевую клетку.
     *
     * @param x координата X
     * @param y координата Y
     * @return true, если перемещение возможно
     */
    private boolean canMoveTo(int x, int y) {
        return isWithinBounds(x, y) && field[y][x] == 0;
    }

    /**
     * Проверяет, находится ли клетка внутри границ поля.
     *
     * @param x координата X
     * @param y координата Y
     * @return true, если в пределах поля
     */
    private boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < field[0].length && y >= 0 && y < field.length;
    }

    /**
     * Возвращает случайное направление из перечисления Direction.
     *
     * @return случайное направление
     */
    private Direction getRandomDirection() {
        int directionIndex = rand.nextInt(Direction.values().length);
        return Direction.values()[directionIndex];
    }
}

