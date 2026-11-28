package com.galgo.core;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a single candidate solution in the genetic algorithm.
 * @param <T> The type of genes in the genome.
 */
public class Individual<T> {
    private List<T> genome;
    private double fitness;

    public Individual(List<T> genome) {
        this.genome = genome;
        this.fitness = 0.0;
    }

    public List<T> getGenome() { return genome; }
    public double getFitness() { return fitness; }
    public void setFitness(double fitness) { this.fitness = fitness; }

    /** Creates a deep copy of the individual's genome. */
    public Individual<T> copy() {
        return new Individual<>(new ArrayList<>(this.genome));
    }
}