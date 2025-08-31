package ru.javanumba.pox;

/**
 * Статусы инфекции с описанием и цветовым индексом.
 */
public enum InfectionStatus {
    SUSCEPTIBLE("восприимчивый (подверженный заражению)", 1),
    INFECTED("инфицированный (заражённый)", 2),
    INFECTIOUS("заразный (способный передавать инфекцию)", 3),
    RECOVERED("выздоровевший (переболевший и восстановившийся)", 4);

    private final String description;
    private final int color;

    InfectionStatus(String description, int color) {
        this.description = description;
        this.color = color;
    }

    public String getDescription() {
        return description;
    }

    public int getColor() {
        return color;
    }
}

