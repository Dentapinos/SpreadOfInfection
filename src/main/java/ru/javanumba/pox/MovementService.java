package ru.javanumba.pox;

import java.util.Random;

/**
 * Сервис, отвечающий за движение человека в двумерном пространстве.
 */
public class MovementService {

    private final Human human;
    private final int[][] field;

    public MovementService(Human human, int[][] field) {
        this.human = human;
        this.field = field;
    }

    /**
     * Пытается сдвинуть человека в случайном направлении,
     * если целевая клетка доступна и в пределах поля.
     */
    public void move(Direction direction) {
        int currentX = human.getPosition().getPositionX();
        int currentY = human.getPosition().getPositionY();

        human.tryAccelerate();
        int steps = human.getCurrentSpeed(); // количество шагов за один ход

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
                human.setCurrentSpeed(1);
                break;
            }
        }

        if (newX != currentX || newY != currentY) {
            human.getPosition().updatePosition(newX, newY);
            FieldUtils.setHumanInPosition(human, field);
        } else {
            human.getPosition().setOldPositionX(FieldUtils.UNUSED_VALUE);
            human.getPosition().setOldPositionY(FieldUtils.UNUSED_VALUE);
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
}

