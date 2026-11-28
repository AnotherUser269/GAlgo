package com.galgo.operators.selection;

import com.galgo.core.Individual;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SelectionStrategyTest {

    @Test
    void testTournamentSelectionReturnsFromPopulation() {
        SelectionStrategy<Integer> selection = new TournamentSelection<>();
        List<Individual<Integer>> pop = createMockPopulation();

        Individual<Integer> selected = selection.select(pop);
        assertTrue(pop.contains(selected), "Selected individual must exist in the population");
    }

    @Test
    void testRouletteWheelHandlesZeroFitness() {
        SelectionStrategy<Integer> selection = new RouletteWheelSelection<>();
        List<Individual<Integer>> pop = new ArrayList<>();

        // Edge case: all individuals have 0 fitness
        for(int i = 0; i < 5; i++) {
            Individual<Integer> ind = new Individual<>(List.of(i));
            ind.setFitness(0.0);
            pop.add(ind);
        }

        Individual<Integer> selected = selection.select(pop);
        assertNotNull(selected);
        assertTrue(pop.contains(selected));
    }

    private List<Individual<Integer>> createMockPopulation() {
        List<Individual<Integer>> pop = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Individual<Integer> ind = new Individual<>(List.of(i));
            ind.setFitness(i * 10.0);
            pop.add(ind);
        }
        return pop;
    }
}