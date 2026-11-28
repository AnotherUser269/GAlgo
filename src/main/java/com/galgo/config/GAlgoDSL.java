package com.galgo.config;

import com.galgo.operators.crossover.*;
import com.galgo.operators.mutation.*;
import com.galgo.operators.selection.*;
import com.galgo.operators.termination.*;

/**
 * Parses simple "IF [condition] THEN [action]" strings into a GAlgoBuilder.
 */
public class GAlgoDSL {
    public static <T> GAlgoBuilder<T> parse(String dslString) {
        GAlgoBuilder<T> builder = new GAlgoBuilder<>();
        if (dslString == null || dslString.trim().isEmpty()) return builder;

        // Split by "IF" to isolate each configuration statement.
        // Each statement is expected to be in the format: [KEY] THEN [VALUE]
        String[] statements = dslString.toUpperCase().split("IF\\s+");
        for (String stmt : statements) {
            if (stmt.trim().isEmpty()) continue;
            String[] parts = stmt.split("THEN");
            if (parts.length == 2) {
                ConfigKey key = ConfigKey.parse(parts[0].trim());
                String value = parts[1].trim();
                applyConfig(builder, key, value);
            }
        }
        return builder;
    }

    private static <T> void applyConfig(GAlgoBuilder<T> builder, ConfigKey key, String value) {
        switch (key) {
            case POPULATION: builder.populationSize(Integer.parseInt(value)); break;
            case MUTATION_RATE: builder.mutationRate(Double.parseDouble(value)); break;
            case CROSSOVER_RATE: builder.crossoverRate(Double.parseDouble(value)); break;
            case CROSSOVER: builder.crossover(resolveCrossover(CrossoverType.valueOf(value))); break;
            case SELECTION: builder.selection(resolveSelection(SelectionType.valueOf(value))); break;
            case MAX_GENERATIONS: builder.termination(new MaxGenerationsCondition(Integer.parseInt(value))); break;
            case FITNESS_THRESHOLD: builder.termination(new FitnessThresholdCondition(Double.parseDouble(value))); break;
        }
    }

    private static <T> CrossoverStrategy<T> resolveCrossover(CrossoverType type) {
        switch (type) {
            case SINGLE_POINT: return new SinglePointCrossover<>();
            case TWO_POINT: return new TwoPointCrossover<>();
            case ORDER: return new OrderCrossover<>();
            default: return new UniformCrossover<>();
        }
    }

    private static <T> SelectionStrategy<T> resolveSelection(SelectionType type) {
        return type == SelectionType.ROULETTE ? new RouletteWheelSelection<>() : new TournamentSelection<>();
    }
}