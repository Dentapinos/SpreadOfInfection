package ru.javanumba.pox.utils;

import ru.javanumba.pox.Settings;
import ru.javanumba.pox.entity.Human;
import ru.javanumba.pox.entity.InfectionsParams;
import ru.javanumba.pox.entity.Position;
import ru.javanumba.pox.enums.InfectionStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HumanGenerator {

    private static final Random random = new Random(12345);
    private static final List<Position> employedPositions = new ArrayList<>();
    private static int counterNotEmptyPoints = 0;

    /**
     * Создаёт список людей с заданным количеством для каждого статуса инфекции и размещает их на поле.
     * Проверяет, что суммарное количество людей не превышает вместимость поля.
     *
     * @param field двумерное пространство (двумерный массив int) для определения размера и размещения
     * @param quantitySusceptible количество людей со статусом SUSCEPTIBLE (восприимчивые)
     * @param quantityInfected количество людей со статусом INFECTED (заражённые)
     * @param quantityInfectious количество людей со статусом INFECTIOUS (инфекционные)
     * @param quantityRecovered количество людей со статусом RECOVERED (выздоровевшие)
     * @return список объектов Human с заданными статусами, размещённых на поле
     * @throws RuntimeException если суммарное количество людей превышает вместимость поля
     */
    public static List<Human> generateHumans(int[][] field, int quantitySusceptible, int quantityInfected,
                                             int quantityInfectious, int quantityRecovered) {
        if (quantitySusceptible + quantityInfected + quantityInfectious + quantityRecovered > field.length * field[0].length) {
            throw new RuntimeException("Общее число, превышает число вместимости пространства");
        }
        List<Human> humans = new ArrayList<>();
        humans.addAll(getHumansByStatusInfected(field, quantitySusceptible, InfectionStatus.SUSCEPTIBLE));
        humans.addAll(getHumansByStatusInfected(field, quantityInfected, InfectionStatus.INFECTED));
        humans.addAll(getHumansByStatusInfected(field, quantityInfectious, InfectionStatus.INFECTIOUS));
        humans.addAll(getHumansByStatusInfected(field, quantityRecovered, InfectionStatus.RECOVERED));
        return humans;
    }

    /**
     * Создаёт список объектов Human с заданным статусом инфекции.
     * Для каждого человека вызывается метод генерации с учётом поля и статуса.
     *
     * @param field двумерное пространство (двумерный массив int) для определения позиции человека
     * @param quantity количество людей для генерации с данным статусом
     * @param infectionStatus статус инфекции для создаваемых людей
     * @return список объектов Human с указанным статусом
     */
    private static List<Human> getHumansByStatusInfected(int[][] field, int quantity, InfectionStatus infectionStatus) {
        List<Human> humans = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            humans.add(generate(field, infectionStatus));
        }
        return humans;
    }

    /**
     * Генерирует одного человека с заданным статусом инфекции и размещает его на свободной позиции поля.
     * Инициализирует параметры инфекции, включая пороги кашля, дыхания, делитель ускорения и радиус инфекции.
     * Проверяет, что поле не заполнено полностью, и находит подходящую позицию для размещения.
     *
     * @param field двумерное пространство (двумерный массив int) для размещения человека и определения размеров
     * @param infectionStatus статус инфекции для создаваемого человека (SUSCEPTIBLE, INFECTED, INFECTIOUS или RECOVERED)
     * @return объект Human с заданным статусом, размещённый на поле
     * @throws RuntimeException если поле полностью заполнено и нет свободных позиций
     */
    public static Human generate(int[][] field, InfectionStatus infectionStatus) {
        init(field);
        if (isFull(field)) {
            throw new RuntimeException("Достигнут максимум обьектов на двумерном пространстве");
        }
        Random randomForHuman1 = new Random(random.nextInt(100000) + 9999);

        InfectionsParams infectionsParams1 = new InfectionsParams(
                infectionStatus,
                getCoughThreshold(),
                getBreathThreshold(),
                getAccelerationDivisor(),
                getInfectionRadius(),
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                randomForHuman1
        );

        int positionX = 0;
        int positionY = 0;


        while (!isCorrectPosition(field, positionX, positionY)) {
            positionX = getPositionX(field[0].length);
            positionY = getPositionY(field.length);
        }

        Position humanPosition = new Position(positionX, positionY);
        Human human = new Human(infectionsParams1, humanPosition, field);

        FieldUtils.setHumanInPosition(human, field);

        return human;
    }

    /**
     * Генерирует четырёх людей с разными статусами и фиксированными позициями по углам поля.
     * Используется для тестирования.
     *
     * @param field игровое поле (для определения размеров)
     * @return список из четырёх объектов Human
     */
    public static List<Human> generateFourHumans(int[][] field) {
        Random randomForHuman1 = new Random(1228);
        Random randomForHuman2 = new Random(1222);
        Random randomForHuman3 = new Random(1223);
        Random randomForHuman4 = new Random(1224);

        InfectionsParams infectionsParams1 = new InfectionsParams(
                InfectionStatus.SUSCEPTIBLE,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                randomForHuman1
        );

        InfectionsParams infectionsParams2 = new InfectionsParams(
                InfectionStatus.INFECTED,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                randomForHuman2
        );

        InfectionsParams infectionsParams3 = new InfectionsParams(
                InfectionStatus.INFECTIOUS,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                randomForHuman3
        );

        InfectionsParams infectionsParams4 = new InfectionsParams(
                InfectionStatus.RECOVERED,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                randomForHuman4
        );

        Position human1Position = new Position(0, 0);
        Position human2Position = new Position(field[0].length - 1, 0);
        Position human3Position = new Position(0, field.length - 1);
        Position human4Position = new Position(field[0].length - 1, field.length - 1);

        Human human1 = new Human(infectionsParams1, human1Position, field);
        Human human2 = new Human(infectionsParams2, human2Position, field);
        Human human3 = new Human(infectionsParams3, human3Position, field);
        Human human4 = new Human(infectionsParams4, human4Position, field);

        List<Human> humanList = new ArrayList<>(List.of(human1, human2, human3, human4));

        // Инициализация положения людей на поле
        for (Human human : humanList) {
            FieldUtils.setHumanInPosition(human, field);
        }

        return humanList;
    }

    /**
     * Проверяет, заполнено ли поле полностью (нет свободных позиций).
     *
     * @param field двумерное пространство (двумерный массив int)
     * @return true, если поле заполнено, иначе false
     */
    private static boolean isFull(int[][] field) {
        return field.length * field[0].length <= counterNotEmptyPoints;
    }

    /**
     * Инициализирует список занятых позиций на поле, основываясь на текущем состоянии поля.
     * Запоминает позиции, которые уже заняты людьми или препятствиями.
     *
     * @param field игровое поле (двумерный массив int)
     */
    private static void init(int[][] field) {
        if (employedPositions.isEmpty()) {
            for (int i = 0; i < field.length; i++) {      // строки
                for (int j = 0; j < field[0].length; j++) {  // столбцы
                    if (field[i][j] != 0) {
                        employedPositions.add(new Position(j, i));
                        counterNotEmptyPoints++;
                    }
                }
            }
        }
    }

    /**
     * Проверяет, является ли позиция свободной и корректной для размещения человека.
     * Если позиция свободна, добавляет её в список занятых и увеличивает счётчик.
     *
     * @param positionX позиция для проверки по X
     * @param positionY позиция для проверки по Y
     * @return true, если позиция свободна и корректна, иначе false
     */
    private static boolean isCorrectPosition(int[][] field, int positionX, int positionY) {
        if (field[positionY][positionX] == 0) {
            employedPositions.add(new Position(positionX, positionY));
            counterNotEmptyPoints++;
            return true;
        }
        return false;
    }

    /**
     * Генерирует случайное значение порога кашля для человека.
     * Значение находится в диапазоне [0.0, 0.9] с шагом 0.1.
     *
     * @return случайное значение порога кашля
     */
    private static double getCoughThreshold() {
        return ((int) (random.nextDouble() * 10)) / 10.0;
    }

    /**
     * Генерирует случайное значение порога дыхания для человека.
     * Значение находится в диапазоне [0.0, 0.9] с шагом 0.1.
     *
     * @return случайное значение порога дыхания
     */
    private static double getBreathThreshold() {
        return ((int) (random.nextDouble() * 10)) / 10.0;
    }

    /**
     * Генерирует случайное значение делителя ускорения для человека.
     * Значение находится в диапазоне [0.0, 0.9] с шагом 0.1.
     *
     * @return случайное значение делителя ускорения
     */
    private static double getAccelerationDivisor() {
        return ((int) (random.nextDouble() * 10)) / 10.0;
    }

    /**
     * Генерирует случайное значение радиуса инфекции для человека.
     * Значение находится в диапазоне от 1 до {@code MAX_INFECTION_RADIUS} (включительно).
     *
     * @return случайное значение радиуса инфекции
     */
    private static int getInfectionRadius() {
        return random.nextInt(Settings.MAX_INFECTION_RADIUS) + 1;
    }

    /**
     * Генерирует случайную координату X (столбец) в пределах поля.
     *
     * @param cols количество столбцов поля
     * @return случайное значение X в диапазоне [0, cols]
     */
    private static int getPositionX(int cols) {
        return random.nextInt(cols);
    }

    /**
     * Генерирует случайную координату Y (строка) в пределах поля.
     *
     * @param rows количество строк поля
     * @return случайное значение Y в диапазоне [0, rows]
     */
    private static int getPositionY(int rows) {
        return random.nextInt(rows);
    }
}
