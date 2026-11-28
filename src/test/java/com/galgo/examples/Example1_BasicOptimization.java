package com.galgo.examples;

import com.galgo.config.GAlgoBuilder;
import com.galgo.config.GAlgoDSL;
import com.galgo.core.Individual;
import com.galgo.operators.mutation.BitFlipMutation;
import java.util.*;

/** Example 1: Maximizes f(x) = x^2 using a binary representation. */
public class Example1_BasicOptimization {
    public static void main(String[] args) {
        GAlgoBuilder<Boolean> builder = GAlgoDSL.parse(
                "IF population THEN 50 IF mutation_rate THEN 0.05 IF crossover THEN UNIFORM IF max_generations THEN 50"
        );
        builder.fitnessFunction(ind -> Math.pow(binaryToInt(ind.getGenome()), 2))
                .genomeInitializer(() -> {
                    List<Boolean> genes = new ArrayList<>();
                    for (int i = 0; i < 5; i++) genes.add(new Random().nextBoolean());
                    return genes;
                })
                .mutation(new BitFlipMutation<>());

        Individual<Boolean> best = builder.build().evolve();
        System.out.println("Max Fitness (X^2): " + best.getFitness());
    }
    private static int binaryToInt(List<Boolean> bits) {
        int val = 0; for (boolean b : bits) val = (val << 1) | (b ? 1 : 0); return val;
    }
}