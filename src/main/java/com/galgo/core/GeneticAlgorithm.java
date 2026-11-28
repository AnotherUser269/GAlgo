package com.galgo.core;

import com.galgo.operators.crossover.CrossoverStrategy;
import com.galgo.operators.fitness.FitnessFunction;
import com.galgo.operators.mutation.MutationStrategy;
import com.galgo.operators.selection.SelectionStrategy;
import com.galgo.operators.termination.TerminationCondition;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * The core engine that executes the evolutionary loop.
 */
public class GeneticAlgorithm<T> {
    private final int populationSize;
    private final double mutationRate, crossoverRate;
    private final CrossoverStrategy<T> crossover;
    private final MutationStrategy<T> mutation;
    private final SelectionStrategy<T> selection;
    private final FitnessFunction<T> fitnessFunc;
    private final TerminationCondition termination;
    private final Supplier<List<T>> initializer;

    public GeneticAlgorithm(int populationSize, double mutationRate, double crossoverRate,
                            CrossoverStrategy<T> crossover, MutationStrategy<T> mutation,
                            SelectionStrategy<T> selection, FitnessFunction<T> fitnessFunc,
                            TerminationCondition termination, Supplier<List<T>> initializer) {
        this.populationSize = populationSize;
        this.mutationRate = mutationRate;
        this.crossoverRate = crossoverRate;
        this.crossover = crossover;
        this.mutation = mutation;
        this.selection = selection;
        this.fitnessFunc = fitnessFunc;
        this.termination = termination;
        this.initializer = initializer;
    }

    /** Runs the evolutionary process and returns the best individual found. */
    public Individual<T> evolve() {
        List<Individual<T>> population = initializePopulation();
        evaluatePopulation(population);
        int generation = 0;

        while (!termination.shouldTerminate(generation, population)) {
            List<Individual<T>> nextGen = new ArrayList<>();

            // Elitism: preserve the best individual from the current generation
            // to prevent regression in the next generation.
            Individual<T> best = population.stream().max(Comparator.comparingDouble(Individual::getFitness)).get();
            nextGen.add(best.copy());

            while (nextGen.size() < populationSize) {
                Individual<T> p1 = selection.select(population);
                Individual<T> p2 = selection.select(population);

                List<Individual<T>> offspring;
                if (new Random().nextDouble() < crossoverRate) {
                    offspring = crossover.crossover(p1, p2);
                } else {
                    offspring = List.of(p1.copy(), p2.copy());
                }

                for (Individual<T> child : offspring) {
                    mutation.mutate(child, mutationRate);
                    nextGen.add(child);
                    if (nextGen.size() >= populationSize) break;
                }
            }
            population = nextGen;
            evaluatePopulation(population);
            generation++;
        }
        return population.stream().max(Comparator.comparingDouble(Individual::getFitness)).get();
    }

    private List<Individual<T>> initializePopulation() {
        List<Individual<T>> pop = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) pop.add(new Individual<>(initializer.get()));
        return pop;
    }

    private void evaluatePopulation(List<Individual<T>> pop) {
        for (Individual<T> ind : pop) ind.setFitness(fitnessFunc.evaluate(ind));
    }
}