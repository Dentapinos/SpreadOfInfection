package ru.javanumba.pox;

import java.util.List;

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
        installAnObstacle(3, 1, 7, 2, field, -1);
        return field;
    }

    /**
     * Заполняет прямоугольную область указанным значением
     * @param leftTopPointX верхняя левая координата по X
     * @param leftTopPointY верхняя левая координата по Y
     * @param rightDownPointX нижняя правая координата по X
     * @param rightDownPointY нижняя правая координата по Y
     * @param field массив для заполнения
     * @param fillValue значение, которым необходимо заполнить прямоугольную область
     */
    public static void installAnObstacle(int leftTopPointX,int leftTopPointY, int rightDownPointX, int rightDownPointY, int[][] field, int fillValue){
        for (int i = leftTopPointY; i <= rightDownPointY; i++) {
            for (int j = leftTopPointX; j <= rightDownPointX; j++) {
                field[i][j] = fillValue;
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
                    if (cell < 0) {
                        System.out.print("\u001b[32m" + cell + "\u001b[0m ");
                    } else {
                        System.out.print("\u001b[32m" + cell + "\u001b[0m  ");
                    }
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
        if (human.getPosition().getOldPositionX() != UNUSED_VALUE && human.getPosition().getOldPositionY() != UNUSED_VALUE) {
            field[human.getPosition().getOldPositionY()][human.getPosition().getOldPositionX()] = 0;
        }
        field[human.getPosition().getPositionY()][human.getPosition().getPositionX()] = human.getIndexInfection();
    }

    // Подсчёт количества клеток с заданным значением
    public static int countValue(int[][] field, int val) {
        int count = 0;
        for (int[] row : field) {
            for (int cell : row) {
                if (cell == val) count++;
            }
        }
        return count;
    }

    public static void printListDataInfections(List<DataInfections> dataInfections) {
        for (DataInfections dataInfection : dataInfections) {
            System.out.println("<====Tick " + (dataInfection.getTick() + 1) + "====>");
            System.out.println("\u001b[34mПодвержены: " + dataInfection.getSusceptible() + "\u001b[0m");
            System.out.println("\u001b[33mЗаражены: " + dataInfection.getInfected() + "\u001b[0m");
            System.out.println("\u001b[31mЗаразные: " + dataInfection.getInfectious() + "\u001b[0m");
            System.out.println("\u001b[32mВыздоровели: " + dataInfection.getRecovered() + "\u001b[0m");
        }
    }
}

