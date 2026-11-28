package com.galgo.operators.mutation;

import com.galgo.core.Individual;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MutationStrategyTest {

    @Test
    void testSwapMutationPreservesElements() {
        MutationStrategy<Integer> mutation = new SwapMutation<>();
        List<Integer> originalGenes = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        Individual<Integer> ind = new Individual<>(new ArrayList<>(originalGenes));

        // Force mutation by setting rate to 1.0
        mutation.mutate(ind, 1.0);

        List<Integer> mutatedGenes = ind.getGenome();
        assertEquals(5, mutatedGenes.size());
        assertTrue(mutatedGenes.containsAll(originalGenes), "Swap mutation should not lose or add elements");
    }

    @Test
    void testBitFlipMutationFlipsBooleans() {
        MutationStrategy<Boolean> mutation = new BitFlipMutation<>();
        List<Boolean> genes = new ArrayList<>(Arrays.asList(true, false, true));
        Individual<Boolean> ind = new Individual<>(new ArrayList<>(genes));

        // Force mutation
        mutation.mutate(ind, 1.0);

        List<Boolean> mutated = ind.getGenome();
        assertFalse(mutated.get(0));
        assertTrue(mutated.get(1));
        assertFalse(mutated.get(2));
    }
}