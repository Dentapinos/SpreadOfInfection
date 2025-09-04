package ru.javanumba.pox.enums;

/**
 * Статусы инфекции с описанием и цветовым индексом.
 */
public enum InfectionStatus {
    SUSCEPTIBLE("восприимчивый (подверженный заражению)", 1),
    INFECTED("инфицированный (заражённый)", 2),
    INFECTIOUS("заразный (способный передавать инфекцию)", 3),
    RECOVERED("выздоровевший (переболевший и восстановившийся)", 4);

    private final String description;
    private final int index;

    InfectionStatus(String description, int index) {
        this.description = description;
        this.index = index;
    }

    public String getDescription() {
        return description;
    }

    public int getIndex() {
        return index;
    }
}

