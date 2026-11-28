package com.galgo.operators.selection;
import com.galgo.core.Individual;
import java.util.*;

/**
 * Roulette wheel selection: probability of selection is proportional to fitness.
 */
public class RouletteWheelSelection<T> implements SelectionStrategy<T> {
    public Individual<T> select(List<Individual<T>> pop) {
        double totalFitness = pop.stream().mapToDouble(Individual::getFitness).sum();
        if (totalFitness == 0) return pop.get(new Random().nextInt(pop.size()));

        // We generate a random slice of the total fitness pie and iterate
        // until our cumulative sum exceeds the slice.
        double slice = new Random().nextDouble() * totalFitness;
        double current = 0;
        for (Individual<T> ind : pop) {
            current += ind.getFitness();
            if (current > slice) return ind;
        }
        return pop.get(pop.size() - 1);
    }
}