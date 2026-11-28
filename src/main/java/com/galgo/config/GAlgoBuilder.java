package com.galgo.config;

import com.galgo.core.GeneticAlgorithm;
import com.galgo.operators.crossover.*;
import com.galgo.operators.fitness.FitnessFunction;
import com.galgo.operators.mutation.*;
import com.galgo.operators.selection.*;
import com.galgo.operators.termination.*;
import java.util.List;
import java.util.function.Supplier;

/**
 * Fluent builder for configuring and instantiating the GeneticAlgorithm.
 */
public class GAlgoBuilder<T> {
    private int populationSize = 50;
    private double mutationRate = 0.05;
    private double crossoverRate = 0.8;
    private CrossoverStrategy<T> crossoverStrategy;
    private MutationStrategy<T> mutationStrategy;
    private SelectionStrategy<T> selectionStrategy;
    private FitnessFunction<T> fitnessFunction;
    private TerminationCondition terminationCondition;
    private Supplier<List<T>> genomeInitializer;

    public GAlgoBuilder<T> populationSize(int size) { this.populationSize = size; return this; }
    public GAlgoBuilder<T> mutationRate(double rate) { this.mutationRate = rate; return this; }
    public GAlgoBuilder<T> crossoverRate(double rate) { this.crossoverRate = rate; return this; }
    public GAlgoBuilder<T> crossover(CrossoverStrategy<T> strategy) { this.crossoverStrategy = strategy; return this; }
    public GAlgoBuilder<T> mutation(MutationStrategy<T> strategy) { this.mutationStrategy = strategy; return this; }
    public GAlgoBuilder<T> selection(SelectionStrategy<T> strategy) { this.selectionStrategy = strategy; return this; }
    public GAlgoBuilder<T> fitnessFunction(FitnessFunction<T> func) { this.fitnessFunction = func; return this; }
    public GAlgoBuilder<T> termination(TerminationCondition condition) { this.terminationCondition = condition; return this; }
    public GAlgoBuilder<T> genomeInitializer(Supplier<List<T>> initializer) { this.genomeInitializer = initializer; return this; }

    /** Builds the algorithm, applying default strategies if none were provided. */
    public GeneticAlgorithm<T> build() {
        if (crossoverStrategy == null) crossoverStrategy = new UniformCrossover<>();
        if (mutationStrategy == null) mutationStrategy = new RandomResetMutation<>();
        if (selectionStrategy == null) selectionStrategy = new TournamentSelection<>();
        if (terminationCondition == null) terminationCondition = new MaxGenerationsCondition(100);

        if (fitnessFunction == null || genomeInitializer == null) {
            throw new IllegalStateException("FitnessFunction and GenomeInitializer are mandatory.");
        }
        return new GeneticAlgorithm<>(populationSize, mutationRate, crossoverRate,
                crossoverStrategy, mutationStrategy, selectionStrategy,
                fitnessFunction, terminationCondition, genomeInitializer);
    }
}