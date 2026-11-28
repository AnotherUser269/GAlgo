package com.galgo.operators.mutation;
import com.galgo.core.Individual;
import java.util.*;

/** Swaps two random genes. Ideal for permutation representations. */
public class SwapMutation<T> implements MutationStrategy<T> {
    public void mutate(Individual<T> ind, double rate) {
        Random rand = new Random();
        if (rand.nextDouble() < rate && ind.getGenome().size() > 1) {
            int i = rand.nextInt(ind.getGenome().size());
            int j = rand.nextInt(ind.getGenome().size());
            Collections.swap(ind.getGenome(), i, j);
        }
    }
}