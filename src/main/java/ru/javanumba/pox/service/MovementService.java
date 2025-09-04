package ru.javanumba.pox.service;

import lombok.extern.slf4j.Slf4j;
import ru.javanumba.pox.utils.FieldUtils;
import ru.javanumba.pox.entity.Human;
import ru.javanumba.pox.enums.Direction;

/**
 * Сервис, отвечающий за движение человека в двумерном пространстве.
 */
@Slf4j
public class MovementService {

    private final Human human;
    private final int[][] field;

    public MovementService(Human human, int[][] field) {
        this.human = human;
        this.field = field;
    }

    /**
     * Перемещает человека в указанном направлении на количество шагов, равное его текущей скорости.
     * Обновляет координаты поэтапно, проверяя границы и столкновения на каждом шаге.
     * Если движение невозможно, сбрасывает скорость до 1 и останавливается.
     * @param direction направление движения
     */
    public void move(Direction direction) {
        int currentX = human.getPosition().getPositionX();
        int currentY = human.getPosition().getPositionY();

        human.tryAccelerate();
        int steps = human.getCurrentSpeed(); // количество шагов за один ход

        int newX = currentX;
        int newY = currentY;

        for (int i = 1; i <= steps; i++) {
            int nextX = newX + direction.getDx();
            int nextY = newY + direction.getDy();

            if (canMoveTo(nextX, nextY)) {
                newX = nextX;
                newY = nextY;
            } else {
                // Столкновение или граница — остановиться на последней доступной позиции
                human.setCurrentSpeed(1);
                break;
            }
            log.info("Human{} сделал шагов {}", human.getId(), i);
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
     * Проверяет, возможно ли переместиться в указанную позицию.
     * Учитывает границы поля и наличие препятствий или других людей.
     * @param x X-координата целевой позиции
     * @param y Y-координата целевой позиции
     * @return true, если перемещение возможно
     */
    private boolean canMoveTo(int x, int y) {
        return isWithinBounds(x, y) && field[y][x] == 0;
    }

    /**
     * Проверяет, находится ли позиция в пределах границ поля.
     * @param x X-координата
     * @param y Y-координата
     * @return true, если позиция в границах
     */
    private boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < field[0].length && y >= 0 && y < field.length;
    }
}

