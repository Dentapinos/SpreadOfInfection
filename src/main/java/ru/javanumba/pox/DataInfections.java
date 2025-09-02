package ru.javanumba.pox;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Builder
@Data
public class DataInfections {
    private int susceptible = 0;
    private int infected = 0;
    private int infectious = 0;
    private int recovered = 0;
    private int tick = 0;
}
