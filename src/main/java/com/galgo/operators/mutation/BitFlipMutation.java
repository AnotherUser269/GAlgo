package com.galgo.operators.mutation;
import com.galgo.core.Individual;
import java.util.*;

/** Flips boolean values. Strictly for binary/genome representations. */
public class BitFlipMutation<T> implements MutationStrategy<T> {
    public void mutate(Individual<T> ind, double rate) {
        Random rand = new Random();
        for (int i = 0; i < ind.getGenome().size(); i++) {
            if (rand.nextDouble() < rate && ind.getGenome().get(i) instanceof Boolean) {
                ind.getGenome().set(i, (T) Boolean.valueOf(!(Boolean) ind.getGenome().get(i)));
            }
        }
    }
}