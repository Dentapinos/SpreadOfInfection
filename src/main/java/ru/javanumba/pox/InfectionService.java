package ru.javanumba.pox;

import java.util.List;

public class InfectionService {

    public static void checkInfected(int[][] field, List<Human> humans) {

        int susceptible = InfectionStatus.SUSCEPTIBLE.getColor();

        List<Human> infectedHumans = humans.stream().filter(human -> human.getParameters().getInfectionStatus() == InfectionStatus.INFECTIOUS).toList();

        for (Human human : infectedHumans) {
            int cellsInfected = human.getParameters().getInfectionRadius();

            int leftTopX = Math.max(human.getParameters().getPositionX() - cellsInfected, 0);
            int leftTopY = Math.max(human.getParameters().getPositionY() - cellsInfected, 0);
            int rightBottomX = Math.min(human.getParameters().getPositionX() + cellsInfected, field[0].length - 1);
            int rightBottomY = Math.min(human.getParameters().getPositionY() + cellsInfected, field.length - 1);

            for (int i = leftTopY; i <= rightBottomY; i++) {
                for (int j = leftTopX; j <= rightBottomX; j++) {
                    if (field[i][j] == susceptible) {

                        if (i==leftTopY && j==leftTopX || i==rightBottomY && j==rightBottomX ||
                                i==leftTopY && j==rightBottomX || i==rightBottomY && j==leftTopX) {
                            System.out.println("BadRadius");
                            break;
                        }

                        // если не кашляет то другого проверяем
                        System.out.println("Есть разносчик");
                        if (!human.getParameters().isCough()) {
                            System.out.println("Не кашляет сейчас");
                            break;
                        } else {
                            System.out.println("Кашляет");
                        }

                        //заражаем
                        for (Human currentSuceptibleHuman : humans){
                            if (currentSuceptibleHuman.getParameters().getInfectionStatus() == InfectionStatus.SUSCEPTIBLE) {
                                if (currentSuceptibleHuman.getParameters().getPositionX() == j && currentSuceptibleHuman.getParameters().getPositionY() == i) {
                                    if (currentSuceptibleHuman.getParameters().isBreath()){
                                        currentSuceptibleHuman.getParameters().setInfectionStatus(InfectionStatus.INFECTED);
                                        System.out.println("====================================================заразили");
                                        System.out.println("Позиция Подверженного: x=" + j + " y=" + i );
                                        System.out.println("Позиция заражающего: x=" + human.getParameters().getPositionX() + " y=" + human.getParameters().getPositionY());
                                    } else {
                                        System.out.println("==================================================== мог бы заразится но не дышал и не заразился");
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void updateTheStatusOfInfection(List<Human> humans) {
        for (Human human : humans) {
            switch (human.getParameters().getInfectionStatus()){
                case INFECTED: {
                    if (human.getParameters().getIncubationTime() < human.getCurrentTickAfterInfection()){
                        human.getParameters().setInfectionStatus(InfectionStatus.INFECTIOUS);
                    }
                }
                case INFECTIOUS: {
                    if (human.getParameters().getRecoveryTime() < human.getCurrentTickAfterInfection()){
                        human.getParameters().setInfectionStatus(InfectionStatus.RECOVERED);
                    }
                }
            }
        }
    }
}
