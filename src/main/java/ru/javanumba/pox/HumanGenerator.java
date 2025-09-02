package ru.javanumba.pox;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HumanGenerator {

    private static final Random random = new Random(12345);
    private static final List<Position> employedPositions = new ArrayList<>();
    private static int counterNotEmptyPoints = 0;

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

    private static List<Human> getHumansByStatusInfected(int[][] field ,int quantity, InfectionStatus infectionStatus) {
        List<Human> humans = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            humans.add(generate(field, infectionStatus));
        }
        return humans;
    }

    public static Human generate(int[][] field, InfectionStatus infectionStatus) {
        init(field);
        if (isFull(field)){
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
     * Создает 4 человека {@code human1}, {@code human2}, {@code human3}, {@code human4}</br>
     * {@code human1} человек подверженный заражению</br>
     * {@code human2} человек заразившейся, но не заразный</br>
     * {@code human3} человек заразный</br>
     * {@code human4} человек выздоровевший и имеющий иммунитет</br>
     *
     * @param field двумерное пространство
     * @return список людей
     */
    public static List<Human> generateFourHumans(int[][] field){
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
        Position human4Position = new Position(field[0].length -1,field.length - 1);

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

    private static boolean isFull(int[][] field) {
        return field.length * field[0].length <= counterNotEmptyPoints;
    }

    private static void init(int[][] field){
        if (employedPositions.isEmpty()){
            for (int i = 0; i < field[0].length; i++){
                for (int j = 0; j < field.length; j++){
                    if (field[j][i] != 0){
                        employedPositions.add(new Position(i, j));
                        counterNotEmptyPoints++;
                    }
                }
            }
        }
    }

    private static boolean isCorrectPosition(int[][] field, int positionX, int positionY) {
        if (field[positionY][positionX] == 0){
            employedPositions.add(new Position(positionX, positionY));
            return true;
        }
        return false;
    }

    private static InfectionStatus getInfection(){
        return InfectionStatus.values()[random.nextInt(InfectionStatus.values().length)];
    }

    private static double getCoughThreshold(){
        return ((int)(random.nextDouble() * 10)) / 10.0;
    }

    private static double getBreathThreshold(){
        return ((int)(random.nextDouble() * 10)) / 10.0;
    }

    private static double getAccelerationDivisor(){
        return ((int)(random.nextDouble() * 10)) / 10.0;
    }

    private static int getInfectionRadius(){
        return random.nextInt(2) + 1;
    }

    private static int getPositionX(int cols){
        return random.nextInt(cols - 1);
    }

    private static int getPositionY(int rows){
        return random.nextInt(rows - 1);
    }



}
