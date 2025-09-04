package ru.javanumba.pox.service;

import lombok.extern.slf4j.Slf4j;
import ru.javanumba.pox.entity.Human;
import ru.javanumba.pox.enums.InfectionStatus;

import java.util.List;

@Slf4j
public class InfectionService {

    /**
     * Проверяет заражение людей в квадрате вокруг инфицированного человека.
     * Фильтрует людей со статусом INFECTIOUS, рассчитывает квадрат заражения,
     * исключает угловые клетки и пытается заразить восприимчивых людей в допустимых клетках.
     * @param humans список всех людей в симуляции
     * @param field двумерный массив, представляющий поле с состояниями клеток
     */
    public static void checkInfected(int[][] field, List<Human> humans) {

        int susceptible = InfectionStatus.SUSCEPTIBLE.getIndex();

        List<Human> infectedHumans = humans.stream().filter(human -> human.getInfectionsParams().getInfectionStatus() == InfectionStatus.INFECTIOUS).toList();

        for (Human infectedHuman : infectedHumans) {
            int cellsInfected = infectedHuman.getInfectionsParams().getInfectionRadius();

            int leftTopX = Math.max(infectedHuman.getPosition().getPositionX() - cellsInfected, 0);
            int leftTopY = Math.max(infectedHuman.getPosition().getPositionY() - cellsInfected, 0);
            int rightBottomX = Math.min(infectedHuman.getPosition().getPositionX() + cellsInfected, field[0].length - 1);
            int rightBottomY = Math.min(infectedHuman.getPosition().getPositionY() + cellsInfected, field.length - 1);

            for (int i = leftTopY; i <= rightBottomY; i++) {
                for (int j = leftTopX; j <= rightBottomX; j++) {
                    //вычитаем из радиуса угловые точки
                    if (isCornerPoint(leftTopX, leftTopY, rightBottomX, rightBottomY, j, i)) {
                        continue;
                    }

                    if (field[i][j] == susceptible) {
                        tryToInfect(humans, infectedHuman, j, i);
                    }
                }
            }
        }
    }

    /**
     * Проверяет, является ли точка угловой в квадрате заражения.
     * @param leftTopX левая верхняя X-координата квадрата
     * @param leftTopY левая верхняя Y-координата квадрата
     * @param rightBottomX правая нижняя X-координата квадрата
     * @param rightBottomY правая нижняя Y-координата квадрата
     * @param currentPointX X-координата проверяемой точки
     * @param currentPointY Y-координата проверяемой точки
     * @return true, если точка угловая
     */
    private static boolean isCornerPoint(int leftTopX, int leftTopY, int rightBottomX, int rightBottomY, int currentPointX, int currentPointY) {
        return currentPointX == leftTopX && currentPointY == leftTopY ||
                currentPointX == rightBottomX && currentPointY == rightBottomY ||
                currentPointX == rightBottomX && currentPointY == leftTopY ||
                currentPointX == leftTopX && currentPointY == rightBottomY;
    }

    /**
     * Пытается заразить человека в указанной позиции.
     * Проверяет, кашляет ли заражающий, ищет восприимчивого человека на позиции и заражает его, если он дышит.
     * @param humans список всех людей
     * @param infectedHuman заражающий человек
     * @param positionX X-координата целевой позиции
     * @param positionY Y-координата целевой позиции
     */
    private static void tryToInfect(List<Human> humans, Human  infectedHuman, int positionX, int positionY) {
        // если не кашляет то другого проверяем
        log.info("InfectingHuman id={}", infectedHuman.getId());
        if (!infectedHuman.getInfectionsParams().isCough()) {
            log.info("Не кашляет, не может заражать");
            return;
        } else {
            log.info("Кашляет, может заразить");
        }
        //перебираем всех подверженных людей
        for (Human currentSuceptibleHuman : humans){
            if (isFitPosition(currentSuceptibleHuman, positionX, positionY) && humanIsSusceptible(currentSuceptibleHuman)) {
                log.info("Позиция подверженного: x={} y={}", positionX, positionY);
                log.info("Позиция заражающего: x={} y={}", infectedHuman.getPosition().getPositionX(), infectedHuman.getPosition().getPositionY());
                if (currentSuceptibleHuman.getInfectionsParams().isBreath()) {
                    currentSuceptibleHuman.getInfectionsParams().setInfectionStatus(InfectionStatus.INFECTED);
                    log.info("Human id={} **Заразился** ", currentSuceptibleHuman.getId());
                } else {
                    log.info("Human id={} ++Hе заразился, так как не дышал++", currentSuceptibleHuman.getId());
                }
                return;
            }
        }
    }

    /**
     * Проверяет, совпадают ли координаты человека с заданными координатами позиции.
     * Используется для определения, находится ли человек в конкретной точке поля.
     * @param human объект человека
     * @param positionX X-координата проверяемой позиции
     * @param positionY Y-координата проверяемой позиции
     * @return true, если позиция человека совпадает с заданной
     */
    private static boolean isFitPosition (Human human, int positionX, int positionY) {
        return human.getPosition().getPositionX() == positionX && human.getPosition().getPositionY() == positionY;
    }

    /**
     * Проверяет, является ли человек восприимчивым к инфекции.
     * Определяется по текущему статусу инфекции человека.
     * @param human объект человека
     * @return true, если статус инфекции человека равен SUSCEPTIBLE
     */
    private static boolean humanIsSusceptible(Human human){
        return human.getInfectionsParams().getInfectionStatus() == InfectionStatus.SUSCEPTIBLE;
    }
}
