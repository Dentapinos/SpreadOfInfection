package ru.javanumba.pox.utils;

import ru.javanumba.pox.entity.DataInfections;
import ru.javanumba.pox.entity.Human;

import java.util.List;

/**
 * Утилитарный класс для работы c двумерным пространством.
 */
public class FieldUtils {

    public static final int UNUSED_VALUE = -10;

    /**
     * Создаёт двумерный массив int заданного размера и инициализирует все элементы нулями.
     * Опционально устанавливает препятствие в заданном прямоугольнике.
     *
     * @param rows количество строк поля
     * @param cols количество столбцов поля
     * @return двумерный массив int, представляющий игровое поле
     */
    public static int[][] getField(int rows, int cols) {
        int[][] field = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                field[i][j] = 0;
            }
        }
        return field;
    }

    /**
     * Устанавливает препятствие (значение obstacle) в прямоугольной области поля.
     * Координаты задаются верхним левым и нижним правым углами.
     * Метод должен проверять корректность координат.
     *
     * @param leftTopPointX   верхняя левая координата по X
     * @param leftTopPointY   верхняя левая координата по Y
     * @param rightDownPointX нижняя правая координата по X
     * @param rightDownPointY нижняя правая координата по Y
     * @param field           массив для заполнения
     * @param fillValue       значение, которым необходимо заполнить прямоугольную область
     */
    public static void installAnObstacle(int leftTopPointX, int leftTopPointY, int rightDownPointX, int rightDownPointY,
                                         int[][] field, int fillValue) {
        int height = field.length;          // количество строк (Y)
        int width = field[0].length;        // количество столбцов (X)

        if (leftTopPointX < 0 || leftTopPointY < 0 || rightDownPointX < 0 || rightDownPointY < 0 ||
                leftTopPointX > width - 1 || rightDownPointX > width - 1 ||
                leftTopPointY > height - 1 || rightDownPointY > height - 1 ||
                leftTopPointX > rightDownPointX || leftTopPointY > rightDownPointY) {
            throw new RuntimeException("Значения вне границ поля");
        }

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
                String printingCell = cell + "  ";
                if (cell != 0) {
                    printingCell = "\u001b[32m" + cell + "\u001b[0m ";
                    if (cell > 0) {
                        printingCell += " ";
                    }
                }
                System.out.print(printingCell);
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

    /**
     * Подсчитывает количество ячеек на поле с заданным значением.
     *
     * @param field игровое поле (двумерный массив int)
     * @param value искомое значение
     * @return количество ячеек с заданным значением
     */
    public static int countValue(int[][] field, int value) {
        int count = 0;
        for (int[] row : field) {
            for (int cell : row) {
                if (cell == value) count++;
            }
        }
        return count;
    }

    /**
     * Выводит статистику по количеству людей с разными статусами на поле.
     *
     * @param dataInfections список объектов со статусами инфицирования на каждом тике
     */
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

