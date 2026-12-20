package com.galgo.examples;

import com.galgo.config.GAlgoBuilder;
import com.galgo.core.Individual;
import com.galgo.operators.mutation.MutationStrategy;
import java.util.*;

/** Example 3: Demonstrates injecting a custom domain-specific mutation operator. */
public class Example3_CustomOperator {
    public static class GaussianShiftMutation implements MutationStrategy<Double> {
        private static final double GENE_MIN = -5.0;
        private static final double GENE_MAX = 5.0;
        private final double stdDev;

        public GaussianShiftMutation(double stdDev) { this.stdDev = stdDev; }

        public void mutate(Individual<Double> ind, double rate) {
            Random rand = new Random();
            for (int i = 0; i < ind.getGenome().size(); i++) {
                if (rand.nextDouble() < rate) {
                    double shifted = ind.getGenome().get(i) + rand.nextGaussian() * stdDev;
                    ind.getGenome().set(i, Math.max(GENE_MIN, Math.min(GENE_MAX, shifted)));
                }
            }
        }
    }

    public static void main(String[] args) {
        GAlgoBuilder<Double> builder = new GAlgoBuilder<>();
        builder.populationSize(80).mutationRate(0.1)
                .mutation(new GaussianShiftMutation(0.5)) // Custom operator
                .fitnessFunction(ind -> {
                    double sum = 0; for (double x : ind.getGenome()) sum += Math.pow(x, 2); return 1.0 / (1.0 + sum);
                })
                .genomeInitializer(() -> {
                    List<Double> genes = new ArrayList<>(); Random rand = new Random();
                    for (int i = 0; i < 5; i++) genes.add(rand.nextDouble() * 10 - 5); return genes;
                });

        Individual<Double> best = builder.build().evolve();
        System.out.println("Minimum Sphere Value: " + (1.0 / best.getFitness() - 1.0));
    }
}