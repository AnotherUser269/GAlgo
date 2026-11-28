package com.galgo.operators.crossover;
import com.galgo.core.Individual;
import java.util.*;

/**
 * Order Crossover (OX) preserves relative order of cities.
 * Specifically designed for permutation problems like TSP.
 */
public class OrderCrossover<T> implements CrossoverStrategy<T> {
    public List<Individual<T>> crossover(Individual<T> p1, Individual<T> p2) {
        int size = p1.getGenome().size();
        Random rand = new Random();
        int start = rand.nextInt(size), end = rand.nextInt(size);
        if (start > end) { int t = start; start = end; end = t; }
        return Arrays.asList(ox(p1, p2, start, end), ox(p2, p1, start, end));
    }

    private Individual<T> ox(Individual<T> p1, Individual<T> p2, int start, int end) {
        List<T> child = new ArrayList<>(Collections.nCopies(p1.getGenome().size(), null));
        Set<T> inChild = new HashSet<>();

        // 1. Copy a random segment from the first parent.
        for (int i = start; i <= end; i++) {
            child.set(i, p1.getGenome().get(i));
            inChild.add(child.get(i));
        }

        // 2. Fill remaining positions with genes from the second parent,
        //    skipping any genes already present in the child.
        int idx = (end + 1) % child.size();
        for (T gene : p2.getGenome()) {
            if (!inChild.contains(gene)) {
                child.set(idx, gene);
                idx = (idx + 1) % child.size();
            }
        }
        return new Individual<>(child);
    }
}