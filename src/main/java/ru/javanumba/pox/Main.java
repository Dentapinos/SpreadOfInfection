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
        for (int i = 0; i < 100; i++) {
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
        Human human1 = new Human(PredictableDataSet.get(), InfectionStatus.SUSCEPTIBLE, 0, 0, field);
        Human human2 = new Human(PredictableDataSet.get(), InfectionStatus.INFECTED, MAX_COLS - 1, 0, field);
        Human human3 = new Human(PredictableDataSet.get(), InfectionStatus.INFECTIOUS, 0, MAX_ROWS - 1, field);
        Human human4 = new Human(PredictableDataSet.get(), InfectionStatus.RECOVERED, MAX_COLS - 1, MAX_ROWS - 1, field);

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

        animatedHumanInField.repaintField();  // обновление двумерного пространства
//        FieldUtils.printField(field);
    }
}

