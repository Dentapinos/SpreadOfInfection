package ru.javanumba.pox.entity;

import lombok.Data;
import ru.javanumba.pox.utils.FieldUtils;

/**
 * Класс, представляющий расположение человека на поле.
 */
@Data
public class Position {

    private int positionX;
    private int positionY;
    private int oldPositionX = FieldUtils.UNUSED_VALUE;
    private int oldPositionY = FieldUtils.UNUSED_VALUE;

    public Position(int positionX, int positionY) {
        this.positionX = positionX;
        this.positionY = positionY;
    }

    /**
     * Записывает на старые позиции {@code oldPositionX}
     * и {@code oldPositionY} - текущие {@code positionX} и {@code positionY},
     * а текущие меняет на новые {@code newPositionX} и {@code newPositionY}
     * @param newPositionX новая позиция по X
     * @param newPositionY новая позиция по Y
     */
    public void updatePosition(int newPositionX, int newPositionY) {
        this.oldPositionX = this.positionX;
        this.oldPositionY = this.positionY;
        this.positionX = newPositionX;
        this.positionY = newPositionY;
    }
}

