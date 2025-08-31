package ru.javanumba.pox;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Класс, представляющий человека с параметрами и состоянием.
 */
@Data
public class Human {

    private static long countHumans = 1;
    private final long id;
    @Setter(AccessLevel.NONE)
    private int currentTickAfterInfection = 0;

    @Getter(AccessLevel.NONE)
    private final MovementService movementService;
    private final ParametersHuman parameters;

    public Human(ParametersHuman parametersHuman, int[][] field) {
        this.id = countHumans++;
        this.parameters = parametersHuman;
        this.movementService = new MovementService(this, field);
    }

    /**
     * Выполняет движение человека.
     */
    public void move(){
        movementService.move();
    }

    /**
     * Увеличивает количество тиков с момента инфицирования до полного выздоровления
     */
    public void incrementCurrentTick(){
        if (parameters.getInfectionStatus() == InfectionStatus.INFECTED || parameters.getInfectionStatus() == InfectionStatus.INFECTIOUS){
            currentTickAfterInfection++;
        }
    }

    /**
     * Обновляет статус инфицирования
     */
    public void updateInfectionStatus() {
        if (parameters.getInfectionStatus() == InfectionStatus.INFECTED){
            if (currentTickAfterInfection > parameters.getIncubationTime()){
                parameters.setInfectionStatus(InfectionStatus.INFECTIOUS);
            }
        } else if (parameters.getInfectionStatus() == InfectionStatus.INFECTIOUS){
            if (currentTickAfterInfection > parameters.getRecoveryTime()){
                parameters.setInfectionStatus(InfectionStatus.RECOVERED);
            }
        }
    }
}