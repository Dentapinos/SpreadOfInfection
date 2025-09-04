package ru.javanumba.pox;

import ru.javanumba.pox.entity.DataInfections;
import ru.javanumba.pox.entity.Human;
import ru.javanumba.pox.enums.InfectionStatus;
import ru.javanumba.pox.service.InfectionService;
import ru.javanumba.pox.utils.FieldUtils;
import ru.javanumba.pox.utils.HumanGenerator;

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
        //Добавляем припятствие
        FieldUtils.installAnObstacle(3, 1, 7, 2, field, -1);

        Tick tick = new Tick();
        List<Human> humans = HumanGenerator.generateHumans(field, QUANTITY_SUSCEPTIBLE, QUANTITY_INFECTED, QUANTITY_INFECTIOUS, QUANTITY_RECOVERED);
        subscribe(humans, tick);

        animatedHumanInField = new AnimatedHumanInField(field);
        animatedHumanInField.showWindow();
        FieldUtils.printField(field);

        addDataInfections(field, -1);
        // Основной цикл симуляции
        for (int i = 0; i < COUNT_TICKS; i++) {
            Thread.sleep(TICK_SIZE);
            moving(tick);
            InfectionService.checkInfected(field, humans);
            addDataInfections(field, i);
        }

        FieldUtils.printListDataInfections(INFECTIONS_DATA_FOR_TICKS);
    }

    /**
     * Подписывает людей на тик для обновления их движения.
     * @param humans список людей
     * @param tick   объект тика
     */
    private static void subscribe(List<Human> humans, Tick tick) {
        humans.forEach(tick::subscribe);
    }

    /**
     * Выполняет один тик отображения: движение людей, обновление поля и перерисовка.
     *
     * @param tick   объект тика
     */
    private static void moving(Tick tick) {
        tick.move();  //обновление положения людей
        tick.updateStates(); //обновление количества тиков которое прошел человек
        animatedHumanInField.repaintField();  // обновление двумерного пространства
    }

    /**
     * Добавляет данные о местонахождении всех людей в массив данных местонахождения
     */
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

