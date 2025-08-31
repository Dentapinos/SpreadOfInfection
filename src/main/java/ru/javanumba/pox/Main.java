package ru.javanumba.pox;

import java.util.ArrayList;
import java.util.List;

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
            InfectionService.updateTheStatusOfInfection(humans);
        }
    }

    /**
     * Создаёт список людей с начальными параметрами и положениями.
     *
     * @param field двумерное пространство
     * @return список людей
     */
    private static List<Human> getHumans(int[][] field) {
        ParametersHuman parametersHuman1 = new ParametersHuman(
                InfectionStatus.SUSCEPTIBLE,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                0,
                0,
                1221
        );

        ParametersHuman parametersHuman2 = new ParametersHuman(
                InfectionStatus.INFECTED,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                MAX_COLS -1,
                0,
                1222
        );

        ParametersHuman parametersHuman3 = new ParametersHuman(
                InfectionStatus.INFECTIOUS,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                0,
                MAX_ROWS - 1,
                1223
        );

        ParametersHuman parametersHuman4 = new ParametersHuman(
                InfectionStatus.RECOVERED,
                0.3,
                0.8,
                0.4,
                2,
                Settings.RECOVERY_TIME,
                Settings.INCUBATION_TIME,
                MAX_COLS -1,
                MAX_ROWS - 1,
                1222
        );

        Human human1 = new Human(parametersHuman1, field);
        Human human2 = new Human(parametersHuman2, field);
        Human human3 = new Human(parametersHuman3, field);
        Human human4 = new Human(parametersHuman4, field);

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

