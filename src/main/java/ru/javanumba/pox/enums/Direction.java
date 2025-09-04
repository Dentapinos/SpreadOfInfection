package ru.javanumba.pox.enums;

/**
 * Перечисление направлений движения с вектором смещения.
 */
public enum Direction {
    UP("верх", 0, -1),
    UP_RIGHT("верх-право", 1, -1),
    RIGHT("право", 1, 0),
    DOWN_RIGHT("низ-право", 1, 1),
    DOWN("низ", 0, 1),
    DOWN_LEFT("низ-лево", -1, 1),
    LEFT("лево", -1, 0),
    UP_LEFT("верх-лево", -1, -1),
    DO_NOT_MOVE("остатся на месте", 0, 0);

    private final String simpleName;
    private final int dx;
    private final int dy;

    Direction(String simpleName, int dx, int dy) {
        this.simpleName = simpleName;
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * @return простое имя направления
     */
    public String getSimpleName() {
        return simpleName;
    }

    /**
     * @return смещение по X
     */
    public int getDx() {
        return dx;
    }

    /**
     * @return смещение по Y
     */
    public int getDy() {
        return dy;
    }
}

