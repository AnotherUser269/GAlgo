package com.galgo.core;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class IndividualTest {

    @Test
    void testGettersAndSetters() {
        List<Integer> genome = Arrays.asList(1, 2, 3);
        Individual<Integer> ind = new Individual<>(genome);

        assertEquals(genome, ind.getGenome());
        assertEquals(0.0, ind.getFitness());

        ind.setFitness(10.5);
        assertEquals(10.5, ind.getFitness());
    }

    @Test
    void testCopyCreatesDeepCopy() {
        List<Integer> genome = Arrays.asList(1, 2, 3);
        Individual<Integer> original = new Individual<>(genome);
        Individual<Integer> copy = original.copy();

        // Values should be equal
        assertEquals(original.getGenome(), copy.getGenome());
        // But memory references should be different (deep copy)
        assertNotSame(original.getGenome(), copy.getGenome());
    }
}