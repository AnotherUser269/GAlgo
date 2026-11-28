package com.galgo.operators.selection;
import com.galgo.core.Individual;
import java.util.*;

/** Picks the best individual out of a random subset (tournament). */
public class TournamentSelection<T> implements SelectionStrategy<T> {
    private final int tournamentSize = 3;
    public Individual<T> select(List<Individual<T>> pop) {
        Random rand = new Random();
        Individual<T> best = null;
        for (int i = 0; i < tournamentSize; i++) {
            Individual<T> contender = pop.get(rand.nextInt(pop.size()));
            if (best == null || contender.getFitness() > best.getFitness()) best = contender;
        }
        return best;
    }
}