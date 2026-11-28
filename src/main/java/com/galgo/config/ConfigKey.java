package com.galgo.config;

/** Keys for configuring the algorithm via DSL or Builder. */
public enum ConfigKey {
    POPULATION, MUTATION_RATE, CROSSOVER_RATE, CROSSOVER, SELECTION, MAX_GENERATIONS, FITNESS_THRESHOLD;
    public static ConfigKey parse(String s) { return valueOf(s.toUpperCase().replace(" ", "_")); }
}