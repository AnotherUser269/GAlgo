package com.galgo.core;

import com.galgo.config.GAlgoBuilder;
import com.galgo.operators.crossover.UniformCrossover;
import com.galgo.operators.mutation.RandomResetMutation;
import com.galgo.operators.selection.TournamentSelection;
import com.galgo.operators.termination.MaxGenerationsCondition;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class GeneticAlgorithmIntegrationTest {

    @Test
    void testEvolveRunsAndReturnsBestIndividual() {
        // Goal: Maximize the sum of integers in the genome
        GAlgoBuilder<Integer> builder = new GAlgoBuilder<>();

        GeneticAlgorithm<Integer> ga = builder
                .populationSize(20)
                .mutationRate(0.1)
                .crossoverRate(0.8)
                .crossover(new UniformCrossover<>())
                .mutation(new RandomResetMutation<>(() -> new Random().nextInt(100)))
                .selection(new TournamentSelection<>())
                .termination(new MaxGenerationsCondition(50))
                .fitnessFunction(ind -> ind.getGenome().stream().mapToInt(Integer::intValue).sum())
                .genomeInitializer(() -> {
                    List<Integer> genes = new ArrayList<>();
                    Random rand = new Random();
                    for(int i = 0; i < 5; i++) genes.add(rand.nextInt(100));
                    return genes;
                })
                .build();

        Individual<Integer> best = ga.evolve();

        assertNotNull(best);
        assertNotNull(best.getGenome());
        assertTrue(best.getFitness() > 0, "Fitness should be evaluated and greater than 0");
    }
}