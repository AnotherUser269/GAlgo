package com.galgo.operators.crossover;
import com.galgo.core.Individual;
import java.util.*;

/** Splits genomes at a single random point and swaps the tails. */
public class SinglePointCrossover<T> implements CrossoverStrategy<T> {
    public List<Individual<T>> crossover(Individual<T> p1, Individual<T> p2) {
        int size = p1.getGenome().size();
        int point = new Random().nextInt(size);
        List<T> g1 = new ArrayList<>(p1.getGenome().subList(0, point));
        g1.addAll(p2.getGenome().subList(point, size));
        List<T> g2 = new ArrayList<>(p2.getGenome().subList(0, point));
        g2.addAll(p1.getGenome().subList(point, size));
        return Arrays.asList(new Individual<>(g1), new Individual<>(g2));
    }
}