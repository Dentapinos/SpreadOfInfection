package ru.javanumba.pox;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Основной класс для запуска симуляции движения людей в двумерном пространстве.
 */
public class Main {

    private static final int MAX_ROWS = Settings.MAX_ROWS;
    private static final int MAX_COLS = Settings.MAX_COLS;
    private static final long TICK_SIZE = Settings.TICK_SIZE;
    private static final long COUNT_TICKS = 1000;

    private static AnimatedHumanInField animatedHumanInField;

    public static void main(String[] args) throws InterruptedException {
        int[][] field = FieldUtils.getField(MAX_ROWS, MAX_COLS);

        Tick tick = new Tick();
        List<Human> humans = getHumans(field);
        subscribe(humans, tick);

        // Инициализация положения людей на поле
        for (Human human : humans) {
            FieldUtils.setHumanInPosition(human, field);
        }

        animatedHumanInField = new AnimatedHumanInField(field);
        animatedHumanInField.showWindow();
        FieldUtils.printField(field);

        // Основной цикл движения
        for (int i = 0; i < COUNT_TICKS; i++) {
            Thread.sleep(TICK_SIZE);
            moving(tick, field);
            InfectionService.checkInfected(field, humans);
        }
    }

    /**
     * Создаёт список людей с начальными параметрами и положениями.
     *
     * @param field двумерное пространство
     * @return список людей
     */
    private static List<Human> getHumans(int[][] field) {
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
        Position human2Position = new Position(MAX_COLS -1, 0);
        Position human3Position = new Position(0, MAX_ROWS - 1);
        Position human4Position = new Position(MAX_COLS -1,MAX_ROWS - 1);

        Human human1 = new Human(infectionsParams1, human1Position, field);
        Human human2 = new Human(infectionsParams2, human2Position, field);
        Human human3 = new Human(infectionsParams3, human3Position, field);
        Human human4 = new Human(infectionsParams4, human4Position, field);

        return new ArrayList<>(List.of(human1, human2, human3, human4));
    }

    /**
     * Подписывает людей на тик для обновления их движения.
     * @param humans список людей
     * @param tick   объект тика
     */
    private static void subscribe(List<Human> humans, Tick tick) {
        for (Human human : humans) {
            tick.subscribe(human);
        }
    }

    /**
     * Выполняет один тик отображения: движение людей, обновление поля и перерисовка.
     *
     * @param tick   объект тика
     * @param field  двумерное пространство
     * @throws InterruptedException если поток прерван
     */
    private static void moving(Tick tick, int[][] field) throws InterruptedException {
        tick.move();  //обновление положения людей
        tick.updateTick(); //обновление количества тиков которое прошел человек
        animatedHumanInField.repaintField();  // обновление двумерного пространства
//        FieldUtils.printField(field);
    }
}

