package ru.javanumba.pox;

public class PredictableDataSet {

    private PredictableDataSet() {}

    public static ParametersHuman get() {
        ParametersHuman parametersHuman = new ParametersHuman(
                0.0,
                0.0,
                1,
                1,
                2,
                1
        );
        return parametersHuman;
    }
}
