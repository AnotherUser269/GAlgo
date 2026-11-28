package com.galgo.operators.crossover;
import com.galgo.core.Individual;
import java.util.*;

/** Swaps the segment between two random points. */
public class TwoPointCrossover<T> implements CrossoverStrategy<T> {
    public List<Individual<T>> crossover(Individual<T> p1, Individual<T> p2) {
        int size = p1.getGenome().size();
        Random rand = new Random();
        int p1Idx = rand.nextInt(size), p2Idx = rand.nextInt(size);
        int start = Math.min(p1Idx, p2Idx), end = Math.max(p1Idx, p2Idx);
        List<T> g1 = new ArrayList<>(p1.getGenome());
        List<T> g2 = new ArrayList<>(p2.getGenome());
        for (int i = start; i <= end; i++) {
            T temp = g1.get(i); g1.set(i, g2.get(i)); g2.set(i, temp);
        }
        return Arrays.asList(new Individual<>(g1), new Individual<>(g2));
    }
}