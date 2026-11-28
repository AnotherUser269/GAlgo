package com.galgo.operators.crossover;
import com.galgo.core.Individual;
import java.util.*;

/** Randomly selects genes from either parent with 50/50 probability. */
public class UniformCrossover<T> implements CrossoverStrategy<T> {
    public List<Individual<T>> crossover(Individual<T> p1, Individual<T> p2) {
        List<T> g1 = new ArrayList<>(), g2 = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < p1.getGenome().size(); i++) {
            if (rand.nextBoolean()) { g1.add(p1.getGenome().get(i)); g2.add(p2.getGenome().get(i)); }
            else { g1.add(p2.getGenome().get(i)); g2.add(p1.getGenome().get(i)); }
        }
        return Arrays.asList(new Individual<>(g1), new Individual<>(g2));
    }
}