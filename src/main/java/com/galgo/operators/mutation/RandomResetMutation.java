package com.galgo.operators.mutation;
import com.galgo.core.Individual;
import java.util.*;
import java.util.function.Supplier;

/** Replaces genes with completely new random values. */
public class RandomResetMutation<T> implements MutationStrategy<T> {
    private boolean warned = false;

    private final Supplier<T> geneSupplier;
    public RandomResetMutation(Supplier<T> geneSupplier) { this.geneSupplier = geneSupplier; }
    public RandomResetMutation() { this.geneSupplier = null; }

    public void mutate(Individual<T> ind, double rate) {
        if (geneSupplier == null) {
            if (!warned) {
                System.err.println("[GAlgo] RandomResetMutation has no gene supplier; "
                        + "mutation is disabled. Pass a Supplier<T> to the constructor "
                        + "or choose another MutationStrategy.");
                warned = true;
            }
            return;
        }
        Random rand = new Random();
        for (int i = 0; i < ind.getGenome().size(); i++) {
            if (rand.nextDouble() < rate) ind.getGenome().set(i, geneSupplier.get());
        }
    }
}