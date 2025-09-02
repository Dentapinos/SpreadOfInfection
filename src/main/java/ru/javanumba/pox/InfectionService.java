package ru.javanumba.pox;

import java.util.List;

public class InfectionService {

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
                        break;
                    }

                    if (field[i][j] == susceptible) {
                        tryToInfect(humans, infectedHuman, j, i);
                    }
                }
            }
        }
    }

    //угловая ли точка
    private static boolean isCornerPoint(int leftTopX, int leftTopY, int rightBottomX, int rightBottomY, int currentPointX, int currentPointY) {
        return currentPointX == leftTopX && currentPointY == leftTopY ||
                currentPointX == rightBottomX && currentPointY == rightBottomY ||
                currentPointX == rightBottomX && currentPointY == leftTopY ||
                currentPointX == leftTopX && currentPointY == rightBottomY;
    }

    private static void tryToInfect(List<Human> humans, Human  infectingHuman, int positionX, int positionY) {
        // если не кашляет то другого проверяем
        System.out.println("InfectingHuman id=" + infectingHuman.getId());
        if (!infectingHuman.getInfectionsParams().isCough()) {
            System.out.println("Не кашляет, не может заражать");
            return;
        } else {
            System.out.println("Кашляет, может заразить");
        }
        //перебираем всех подверженных людей
        for (Human currentSuceptibleHuman : humans){
            if (isFitPosition(currentSuceptibleHuman, positionX, positionY) && humanIsSusceptible(currentSuceptibleHuman)) {
                System.out.println("Позиция подверженного: x=" + positionX + " y=" + positionY);
                System.out.println("Позиция заражающего: x=" + infectingHuman.getPosition().getPositionX() + " y=" + infectingHuman.getPosition().getPositionY());
                if (currentSuceptibleHuman.getInfectionsParams().isBreath()) {
                    currentSuceptibleHuman.getInfectionsParams().setInfectionStatus(InfectionStatus.INFECTED);
                    System.out.println("Human id=" + currentSuceptibleHuman.getId() + " **Заразился** ");

                } else {
                    System.out.println("Human id="  + currentSuceptibleHuman.getId() + " ++Hе заразился, так как не дышал++");
                }
                System.out.println("<<========================>>");
                return;
            }
        }
        System.out.println("<<========================>>");
    }

    private static boolean isFitPosition (Human human, int positionX, int positionY) {
        return human.getPosition().getPositionX() == positionX && human.getPosition().getPositionY() == positionY;
    }

    private static boolean humanIsSusceptible(Human human){
        return human.getInfectionsParams().getInfectionStatus() == InfectionStatus.SUSCEPTIBLE;
    }
}
