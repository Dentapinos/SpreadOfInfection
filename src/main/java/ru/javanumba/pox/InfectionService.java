package ru.javanumba.pox;

import java.util.List;

public class InfectionService {

    public static void checkInfected(int[][] field, List<Human> humans) {

        int susceptible = InfectionStatus.SUSCEPTIBLE.getColor();

        List<Human> infectedHumans = humans.stream().filter(human -> human.getInfectionStatus() == InfectionStatus.INFECTIOUS).toList();

        for (Human human : infectedHumans) {
            int cellsInfected = human.getParametersHuman().getInfectionRadius();

            int leftTopX = Math.max(human.getPositionX() - cellsInfected, 0);
            int leftTopY = Math.max(human.getPositionY() - cellsInfected, 0);
            int rightBottomX = Math.min(human.getPositionX() + cellsInfected, field[0].length - 1);
            int rightBottomY = Math.min(human.getPositionY() + cellsInfected, field.length - 1);

            for (int i = leftTopY; i <= rightBottomY; i++) {
                for (int j = leftTopX; j <= rightBottomX; j++) {
                    if (field[i][j] == susceptible) {
                        human.getParametersHuman().setCough();
                        // если не кашляет то другого проверяем
                        System.out.println("Есть разносчик");
                        if (!human.getParametersHuman().getCoughThreshold()) {
                            System.out.println("Не кашляет сейчас");
                            break;
                        } else {
                            System.out.println("Кашляет");
                        }

                        //заражаем
                        for (Human currentSuceptibleHuman : humans){
                            if (currentSuceptibleHuman.getInfectionStatus() == InfectionStatus.SUSCEPTIBLE) {
                                if (currentSuceptibleHuman.getPositionX() == j && currentSuceptibleHuman.getPositionY() == i) {
                                    currentSuceptibleHuman.getParametersHuman().setBreath();
                                    if (currentSuceptibleHuman.getParametersHuman().getBreathThreshold()){
                                        currentSuceptibleHuman.setInfectionStatus(InfectionStatus.INFECTED);
                                        System.out.println("====================================================заразили");
                                        System.out.println("Позиция Подверженного: x=" + j + " y=" + i );
                                        System.out.println("Позиция заражающего: x=" + human.getPositionX() + " y=" + human.getPositionY());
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

    public static void main(String[] args) {

        int[][] staticField = getStaticField();
        Human human1 = new Human(PredictableDataSet.get(), InfectionStatus.SUSCEPTIBLE, 0, 0, staticField);
        Human human11 = new Human(PredictableDataSet.get(), InfectionStatus.SUSCEPTIBLE, 0, 2, staticField);
        Human human2 = new Human(PredictableDataSet.get(), InfectionStatus.INFECTIOUS, 2, 2, staticField);


        checkInfected(staticField, List.of(human1, human11, human2));
    }

    public static int[][] getStaticField() {
        int[][] field = new int[][]{
                {1, 0, 0},
                {0, 0, 0},
                {1, 0, 3}
        };
        return field;
    }
}
