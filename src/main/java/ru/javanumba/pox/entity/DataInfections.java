package ru.javanumba.pox.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Класс для хранения данных по состояниям инфекций.
 */
@AllArgsConstructor
@Builder
@Data
public class DataInfections {
    private int susceptible = 0; // Количество восприимчивых
    private int infected = 0;    // Количество заражённых
    private int infectious = 0;  // Количество заразных
    private int recovered = 0;   // Количество выздоровевших
    private int tick = 0;        // Текущий тик симуляции
}
