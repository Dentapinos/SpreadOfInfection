package ru.javanumba.pox;

/**
 * Утилитарный класс для работы c двумерным пространством.
 */
public class FieldUtils {

    public static final int UNUSED_VALUE = -10;

    /**
     * Создаёт двумерный массив поля заданного размера, заполненный нулями.
     *
     * @param rows количество строк
     * @param cols количество столбцов
     * @return двумерный массив поля
     */
    public static int[][] getField(int rows, int cols) {
        int[][] field = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                field[i][j] = 0;
            }
        }
        installAnObstacle(1, 1, 2, 2, field);
        installAnObstacle(5, 5, 15, 8, field);
        return field;
    }


    public static void installAnObstacle(int leftTopPointX,int leftTopPointY, int rightDownPointX, int rightDownPointY, int[][] field){
        for (int i = leftTopPointY; i <= rightDownPointY; i++) {
            for (int j = leftTopPointX; j <= rightDownPointX; j++) {
                field[i][j] = -1;
            }
        }
    }

    /**
     * Печатает двумерное пространство в консоль.
     *
     * @param field двумерное пространство для печати
     */
    public static void printField(int[][] field) {
        for (int[] row : field) {
            for (int cell : row) {
                if (cell != 0) {
                    System.out.print("\u001b[32m" + cell + "\u001b[0m ");
                } else {
                    System.out.print(cell + "  ");
                }
            }
            System.out.println();
        }
        System.out.println("-".repeat(field[0].length));
    }

    /**
     * Устанавливает позицию человека на двумерном пространстве.
     * Очищает старую позицию, если она была.
     *
     * @param human человек
     * @param field двумерное пространство
     */
    public static void setHumanInPosition(Human human, int[][] field) {
        if (human.getParameters().getOldPositionX() != UNUSED_VALUE && human.getParameters().getOldPositionY() != UNUSED_VALUE) {
            field[human.getParameters().getOldPositionY()][human.getParameters().getOldPositionX()] = 0;
        }
        field[human.getParameters().getPositionY()][human.getParameters().getPositionX()] = human.getParameters().getColorIndex();
    }
}

