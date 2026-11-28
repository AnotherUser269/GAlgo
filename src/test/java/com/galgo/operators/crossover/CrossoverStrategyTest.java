package com.galgo.operators.crossover;

import com.galgo.core.Individual;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CrossoverStrategyTest {

    @Test
    void testSinglePointCrossoverPreservesLength() {
        CrossoverStrategy<Integer> crossover = new SinglePointCrossover<>();
        Individual<Integer> p1 = new Individual<>(Arrays.asList(1, 2, 3, 4, 5));
        Individual<Integer> p2 = new Individual<>(Arrays.asList(6, 7, 8, 9, 10));

        List<Individual<Integer>> offspring = crossover.crossover(p1, p2);

        assertEquals(2, offspring.size());
        assertEquals(5, offspring.get(0).getGenome().size());
        assertEquals(5, offspring.get(1).getGenome().size());
    }

    @Test
    void testOrderCrossoverProducesValidPermutations() {
        CrossoverStrategy<Integer> crossover = new OrderCrossover<>();
        Individual<Integer> p1 = new Individual<>(Arrays.asList(1, 2, 3, 4, 5));
        Individual<Integer> p2 = new Individual<>(Arrays.asList(5, 4, 3, 2, 1));

        List<Individual<Integer>> offspring = crossover.crossover(p1, p2);

        for (Individual<Integer> child : offspring) {
            List<Integer> genome = child.getGenome();
            assertEquals(5, genome.size());

            // Crucial for TSP: Check that no cities are duplicated or lost
            long distinctCount = genome.stream().distinct().count();
            assertEquals(5, distinctCount, "Order crossover should not produce duplicates");
        }
    }
}