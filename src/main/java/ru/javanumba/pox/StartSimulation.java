package ru.javanumba.pox;

import java.util.ArrayList;
import java.util.List;

/**
 * Основной класс для запуска симуляции движения людей в двумерном пространстве.
 */
public class StartSimulation {

    private static final int MAX_ROWS = Settings.MAX_ROWS;
    private static final int MAX_COLS = Settings.MAX_COLS;
    private static final long TICK_SIZE = Settings.TICK_SIZE_MILLISECONDS;
    private static final long COUNT_TICKS = Settings.COUNT_TICKS;

    private static final int QUANTITY_SUSCEPTIBLE = Settings.SUSCEPTIBLE;
    private static final int QUANTITY_INFECTED = Settings.INFECTED;
    private static final int QUANTITY_INFECTIOUS = Settings.INFECTIOUS;
    private static final int QUANTITY_RECOVERED = Settings.RECOVERED;

    private static AnimatedHumanInField animatedHumanInField;
    private static final List<DataInfections> INFECTIONS_DATA_FOR_TICKS = new ArrayList<>(Settings.COUNT_TICKS);

    public static void main(String[] args) throws InterruptedException {
        int[][] field = FieldUtils.getField(MAX_ROWS, MAX_COLS);

        Tick tick = new Tick();
        List<Human> humans = HumanGenerator.generateHumans(field, QUANTITY_SUSCEPTIBLE, QUANTITY_INFECTED, QUANTITY_INFECTIOUS, QUANTITY_RECOVERED);
        subscribe(humans, tick);

        animatedHumanInField = new AnimatedHumanInField(field);
        animatedHumanInField.showWindow();
        FieldUtils.printField(field);

        // Основной цикл симуляции
        for (int i = 0; i < COUNT_TICKS; i++) {
            addDataInfections(field, i);
            Thread.sleep(TICK_SIZE);
            moving(tick);
            InfectionService.checkInfected(field, humans);
        }

        FieldUtils.printListDataInfections(INFECTIONS_DATA_FOR_TICKS);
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
     * @throws InterruptedException если поток прерван
     */
    private static void moving(Tick tick) throws InterruptedException {
        tick.move();  //обновление положения людей
        tick.updateTick(); //обновление количества тиков которое прошел человек
        animatedHumanInField.repaintField();  // обновление двумерного пространства
    }

    private static void addDataInfections(int[][] field, int currentTick){
        DataInfections dataInfections = DataInfections.builder()
                .susceptible(FieldUtils.countValue(field, InfectionStatus.SUSCEPTIBLE.getIndex()))
                .infected(FieldUtils.countValue(field, InfectionStatus.INFECTED.getIndex()))
                .infectious(FieldUtils.countValue(field, InfectionStatus.INFECTIOUS.getIndex()))
                .recovered(FieldUtils.countValue(field, InfectionStatus.RECOVERED.getIndex()))
                .tick(currentTick)
                .build();

        INFECTIONS_DATA_FOR_TICKS.add(dataInfections);
    }
}

